
package com.company.service;

import com.company.dto.UserRequest;
import com.company.dto.UserResponse;

import java.util.List;

public interface UserService {

    // Create User
    UserResponse createUser(UserRequest request);

    // Get All Users
    List<UserResponse> getAllUsers();

    // Get User By ID
    UserResponse getUserById(Long id);

    // Update User
    UserResponse updateUser(Long id, UserRequest request);

    // Delete User
    void deleteUser(Long id);
}
