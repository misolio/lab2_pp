package com.example.dms.service;

import com.example.dms.dto.status.StatusCreateDTO;
import com.example.dms.dto.status.StatusResponseDTO;
import com.example.dms.dto.status.StatusUpdateDTO;
import com.example.dms.model.Status;
import com.example.dms.repository.StatusRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class StatusService {
    private final StatusRepository statusRepository;

    public StatusService(StatusRepository statusRepository) {
        this.statusRepository = statusRepository;
    }

    private StatusResponseDTO mapToResponse(Status status) {
        return new StatusResponseDTO(status.getId(), status.getName());
    }

    public List<StatusResponseDTO> getAll() {
        return statusRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }

    public StatusResponseDTO getById(long id) {
        Status status = statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Status not found"));
        return mapToResponse(status);
    }

    public StatusResponseDTO create(StatusCreateDTO dto) {
        Status status = new Status();
        status.setName(dto.getName());
        return mapToResponse(statusRepository.save(status));
    }

    public StatusResponseDTO update(long id, StatusUpdateDTO dto) {
        Status status = statusRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Status not found"));

        if (dto.getName() != null) {
            status.setName(dto.getName());
        }

        return mapToResponse(statusRepository.save(status));
    }

    public void delete(long id) {
        if (!statusRepository.existsById(id)) {
            throw new RuntimeException("Status not found");
        }
        statusRepository.deleteById(id);
    }

    public List<StatusResponseDTO> queryStatuses(String namePart, String sortBy, String order, Integer page, Integer size) {
        List<Status> statuses = statusRepository.findAll();

        statuses = filterStatuses(statuses, namePart);
        statuses = sortStatuses(statuses, sortBy, order);
        statuses = paginateStatuses(statuses, page, size);

        return statuses.stream().map(this::mapToResponse).toList();
    }

    private List<Status> filterStatuses(List<Status> statuses, String namePart) {
        if (namePart != null && !namePart.isBlank()) {
            return statuses.stream()
                    .filter(s -> s.getName() != null && s.getName().toLowerCase().contains(namePart.toLowerCase()))
                    .toList();
        }
        return statuses;
    }

    private List<Status> sortStatuses(List<Status> statuses, String sortBy, String order) {
        Comparator<Status> comparator = switch (sortBy) {
            case "name" -> Comparator.comparing(Status::getName, String.CASE_INSENSITIVE_ORDER);
            default -> Comparator.comparing(Status::getId);
        };
        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();
        return statuses.stream().sorted(comparator).toList();
    }

    private List<Status> paginateStatuses(List<Status> statuses, Integer page, Integer size) {
        if (page != null && size != null) {
            int start = page * size;
            if (start >= statuses.size()) return List.of();
            int end = Math.min(start + size, statuses.size());
            return statuses.subList(start, end);
        }
        return statuses;
    }
}