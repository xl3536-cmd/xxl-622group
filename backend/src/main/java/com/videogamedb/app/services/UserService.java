package com.videogamedb.app.services;

import com.videogamedb.app.dto.UserDTO;
import com.videogamedb.app.exceptions.ResourceNotFoundException;
import com.videogamedb.app.exceptions.UnauthorizedAccessException;
import com.videogamedb.app.models.User;
import com.videogamedb.app.repositories.UserRepository;
import com.videogamedb.app.security.SecurityUtils;
import com.videogamedb.app.util.UserMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserService(UserRepository userRepository, UserMapper userMapper) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
    }

    @PreAuthorize("hasRole('ADMIN')")
    public Page<UserDTO> getAllUsers(Pageable pageable) {
        Page<User> users = userRepository.findAll(pageable);
        return users.map(userMapper::toDTO);
    }

    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    public UserDTO getUserById(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toDTO(user);
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<UserDTO> getUsersByRole(String role) {
        List<User> users = userRepository.findByRole(role);
        return users.stream().map(userMapper::toDTO).collect(Collectors.toList());
    }

    @PreAuthorize("hasRole('ADMIN')")
    public List<UserDTO> getUsersCreatedAfter(LocalDateTime date) {
        List<User> users = userRepository.findByCreationDateAfter(date);
        return users.stream().map(userMapper::toDTO).collect(Collectors.toList());
    }

    @Transactional
    public UserDTO createUser(User user) {
        String currentUserRole = SecurityUtils.getCurrentUserRole();
        if ("ADMIN".equals(user.getRole()) && !"ADMIN".equals(currentUserRole)) {
            throw new UnauthorizedAccessException("Only admins can create admin users");
        }
        // All encryption handled in UserMapper/EncryptionUtil
        User savedUser = userRepository.save(user);
        return userMapper.toDTO(savedUser);
    }

    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @Transactional
    public UserDTO updateUser(String id, User userDetails) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        String currentUserRole = SecurityUtils.getCurrentUserRole();
        if (!"ADMIN".equals(currentUserRole) && !user.getRole().equals(userDetails.getRole())) {
            throw new UnauthorizedAccessException("Only admins can change user roles");
        }
        user.setEmailMasked(userDetails.getEmailMasked());
        user.setRole(userDetails.getRole());
        user.setPlatforms(userDetails.getPlatforms());

        User updatedUser = userRepository.save(user);
        return userMapper.toDTO(updatedUser);
    }

    @PreAuthorize("hasRole('ADMIN') or #id == authentication.principal.id")
    @Transactional
    public void deleteUser(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        userRepository.delete(user);
    }
}
