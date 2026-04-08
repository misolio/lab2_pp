package com.example.dms.service;

import com.example.dms.dto.status.StatusCreateDTO;
import com.example.dms.dto.status.StatusUpdateDTO;
import com.example.dms.exception.NotFoundException;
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


    public List<Status> getAll() {
        return statusRepository.findAll();
    }

    public Status getById(long id) {
        return statusRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Status not found"));
    }

    public Status create(StatusCreateDTO dto) {
        Status status = new Status();
        status.setName(dto.getName());
        return statusRepository.save(status);
    }

    public Status update(long id, StatusUpdateDTO dto) {
        Status status = getById(id);

        if (dto.getName() != null) {
            status.setName(dto.getName());
        }

        return statusRepository.save(status);
    }

    public void delete(Status status) {
        statusRepository.delete(status);
    }
    public List<Status> filterStatuses(List<Status> statuses, String namePart) {
        if (namePart != null && !namePart.isBlank()) {
            statuses = statuses.stream()
                    .filter(s -> s.getName() != null && s.getName().toLowerCase().contains(namePart.toLowerCase()))
                    .toList();
        }
        return statuses;
    }

    public List<Status> sortStatuses(List<Status> statuses, String sortBy, String order) {
        Comparator<Status> comparator;
        switch (sortBy) {
            case "name" -> comparator = Comparator.comparing(Status::getName, String.CASE_INSENSITIVE_ORDER);
            default -> comparator = Comparator.comparing(Status::getId);
        }
        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();
        return statuses.stream().sorted(comparator).toList();
    }

    public List<Status> paginateStatuses(List<Status> statuses, Integer page, Integer size) {
        if (page != null && size != null) {
            int start = page * size;
            int end = Math.min(start + size, statuses.size());
            if (start >= statuses.size()) return List.of();
            return statuses.subList(start, end);
        }
        return statuses;
    }

        public List<Status> queryStatuses(String namePart, String sortBy, String order, Integer page, Integer size) {
        List<Status> statuses = statusRepository.findAll();
        statuses = filterStatuses(statuses, namePart);
        statuses = sortStatuses(statuses, sortBy, order);
        statuses = paginateStatuses(statuses, page, size);
        return statuses;
    }
}
