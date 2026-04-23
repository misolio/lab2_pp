package com.example.dms.service;

import com.example.dms.dto.user.UserCreateDTO;
import com.example.dms.dto.user.UserUpdateDTO;
import com.example.dms.dto.user.UserResponseDTO;
import com.example.dms.model.User;
import com.example.dms.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    private UserResponseDTO mapToResponse(User user) {
        List<String> roleNames = user.getRoles() != null
                ? user.getRoles().stream().map(role -> role.getName()).toList()
                : List.of();

        return new UserResponseDTO(
                user.getId(),
                user.getName(),
                user.getFullName(),
                roleNames
        );
    }
    public User findByIdEntity(long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public List<UserResponseDTO> getAll() {
        return userRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    public UserResponseDTO getById(long id) {
        return mapToResponse(findByIdEntity(id));
    }

    // ВИКОРИСТОВУЄМО UserCreateDTO
    public UserResponseDTO create(UserCreateDTO dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setFullName(dto.getFullName());
        return mapToResponse(userRepository.save(user));
    }

    public UserResponseDTO update(long id, UserUpdateDTO dto) {
        User user = findByIdEntity(id);

        if (dto.getName() != null && !dto.getName().isBlank()) {
            user.setName(dto.getName());
        }
        if (dto.getFullName() != null && !dto.getFullName().isBlank()) {
            user.setFullName(dto.getFullName());
        }

        return mapToResponse(userRepository.save(user));
    }

    public void delete(long id) {
        User user = findByIdEntity(id);
        userRepository.delete(user);
    }

    public List<UserResponseDTO> queryUsers(String name, String fullName, String sortBy, String order, Integer page, Integer size) {
        List<User> users = userRepository.findAll();

        if (name != null && !name.isBlank()) {
            users = users.stream()
                    .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()))
                    .toList();
        }
        if (fullName != null && !fullName.isBlank()) {
            users = users.stream()
                    .filter(u -> u.getFullName().toLowerCase().contains(fullName.toLowerCase()))
                    .toList();
        }

        Comparator<User> comparator = switch (sortBy != null ? sortBy.toLowerCase() : "id") {
            case "name" -> Comparator.comparing(User::getName, String.CASE_INSENSITIVE_ORDER);
            case "fullname" -> Comparator.comparing(User::getFullName, String.CASE_INSENSITIVE_ORDER);
            default -> Comparator.comparingLong(User::getId);
        };

        if ("desc".equalsIgnoreCase(order)) comparator = comparator.reversed();

        List<User> sortedUsers = users.stream().sorted(comparator).collect(Collectors.toList());

        if (page != null && size != null) {
            int fromIndex = Math.min(page * size, sortedUsers.size());
            int toIndex = Math.min(fromIndex + size, sortedUsers.size());
            sortedUsers = sortedUsers.subList(fromIndex, toIndex);
        }

        return sortedUsers.stream().map(this::mapToResponse).toList();
    }
}