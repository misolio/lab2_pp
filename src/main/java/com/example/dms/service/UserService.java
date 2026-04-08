package com.example.dms.service;

import com.example.dms.exception.NotFoundException;
import com.example.dms.model.User;
import com.example.dms.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    public User getById(long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public User create(User user) {
        return userRepository.save(user);
    }

    public User update(User user) {
        return userRepository.save(user);
    }

    public void delete (User user) {
        userRepository.delete(user);
    }

    public List<User> filterUsers(List<User> users, String name, String fullName) {
        if (name != null && !name.isBlank()) {
            users = users.stream()
                    .filter(u -> u.getName().toLowerCase().contains(name.toLowerCase()))
                    .collect(Collectors.toList());
        }

        if (fullName != null && !fullName.isBlank()) {
            users = users.stream()
                    .filter(u -> u.getFullName().toLowerCase().contains(fullName.toLowerCase()))
                    .collect(Collectors.toList());
        }

        return users;
    }

    public List<User> sortUsers(List<User> users, String sortBy, String order) {
        Comparator<User> comparator;
        switch (sortBy.toLowerCase()) {
            case "name" -> comparator = Comparator.comparing(User::getName, String.CASE_INSENSITIVE_ORDER);
            case "fullname" -> comparator = Comparator.comparing(User::getFullName, String.CASE_INSENSITIVE_ORDER);
            default -> comparator = Comparator.comparingLong(User::getId);
        }
        if ("desc".equalsIgnoreCase(order)) {
            comparator = comparator.reversed();
        }
        users.sort(comparator);
        return users;
    }

    public List<User> paginateUsers(List<User> users, Integer page, Integer size) {
        if (page != null && size != null) {
            int fromIndex = Math.min(page * size, users.size());
            int toIndex = Math.min(fromIndex + size, users.size());
            users = users.subList(fromIndex, toIndex);
        }
        return users;
    }

    public List<User> queryUsers(String name, String fullName, String sortBy, String order, Integer page, Integer size) {
        List<User> users = userRepository.findAll();
        users = filterUsers(users, name, fullName);
        users = sortUsers(users, sortBy, order);
        users = paginateUsers(users, page, size);
        return users;
    }
}