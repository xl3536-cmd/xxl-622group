package com.videogamedb.app.controllers;

import com.videogamedb.app.dto.UserDTO;
import com.videogamedb.app.models.User;
import com.videogamedb.app.services.UserService;
import com.videogamedb.app.util.EncryptionUtil;
import com.videogamedb.app.util.UserMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockedStatic;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private UserMapper userMapper;

    @Mock
    private EncryptionUtil encryptionUtil;

    @InjectMocks
    private UserController userController;

    private User testUser;
    private UserDTO testUserDTO;

    @BeforeEach
    void setUp() {
        testUser = new User();
        testUser.setId("1");
        testUser.setUsernameEnc("encryptedUsername");
        testUser.setEmailEnc("encryptedEmail");
        testUser.setEmailMasked("u***@example.com");
        testUser.setFirstNameEnc("encryptedFirstName");
        testUser.setLastNameEnc("encryptedLastName");
        testUser.setPasswordHash("passwordHash");
        testUser.setPasswordSalt("passwordSalt");
        testUser.setCreationDate(LocalDateTime.now());
        testUser.setRole("USER");
        testUser.setPlatforms(Arrays.asList("Steam", "PS5"));

        testUserDTO = new UserDTO();
        testUserDTO.setUsername("testuser");
        testUserDTO.setEmail("test@example.com");
        testUserDTO.setEmailMasked("t***@example.com");
        testUserDTO.setFirstName("Test");
        testUserDTO.setLastName("User");
        testUserDTO.setRole("USER");
        testUserDTO.setPlatforms(Arrays.asList("Steam", "PS5"));
    }

    @Test
    void getAllUsers_AdminRole_ReturnsUsers() {
        Page<UserDTO> userPage = new PageImpl<>(List.of(testUserDTO));
        when(userService.getAllUsers(any(Pageable.class))).thenReturn(userPage);
        when(encryptionUtil.decryptUserDTO(any())).thenReturn(testUserDTO);

        ResponseEntity<Page<UserDTO>> response = userController.getAllUsers(Pageable.unpaged());

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals(1, response.getBody().getTotalElements());

        verify(userService, times(1)).getAllUsers(any(Pageable.class));
        verify(encryptionUtil, times(1)).decryptUserDTO(any());
    }

    @Test
    void getUserById_ValidId_ReturnsUser() {
        when(userService.getUserById("1")).thenReturn(testUserDTO);
        when(encryptionUtil.decryptUserDTO(any())).thenReturn(testUserDTO);

        ResponseEntity<UserDTO> response = userController.getUserById("1");

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("testuser", response.getBody().getUsername());

        verify(userService, times(1)).getUserById("1");
        verify(encryptionUtil, times(1)).decryptUserDTO(any());
    }

    @Test
    void createUser_ValidUser_ReturnsCreatedUser() {
        when(userService.createUser(any())).thenReturn(testUserDTO);

        ResponseEntity<UserDTO> response = userController.createUser(testUser);

        assertNotNull(response);
        assertEquals(201, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("testuser", response.getBody().getUsername());

        verify(userService, times(1)).createUser(any());
    }

    @Test
    void updateUser_ValidUser_ReturnsUpdatedUser() {
        when(userService.updateUser(eq("1"), any())).thenReturn(testUserDTO);

        ResponseEntity<UserDTO> response = userController.updateUser("1", testUser);

        assertNotNull(response);
        assertEquals(200, response.getStatusCodeValue());
        assertNotNull(response.getBody());
        assertEquals("testuser", response.getBody().getUsername());

        verify(userService, times(1)).updateUser(eq("1"), any());
    }

    @Test
    void deleteUser_ValidId_ReturnsNoContent() {
        doNothing().when(userService).deleteUser("1");

        ResponseEntity<Void> response = userController.deleteUser("1");

        assertNotNull(response);
        assertEquals(204, response.getStatusCodeValue());

        verify(userService, times(1)).deleteUser("1");
    }
}