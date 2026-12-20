
package com.company.service;

import com.company.dto.UserRequest;
import com.company.dto.UserResponse;
import org.springframework.data.domain.Page;

public interface UserService {

    // Create User
    UserResponse createUser(UserRequest request);

    // Get All Users (Paginated)
    Page<UserResponse> getAllUsers(int page, int size);

    // Get User By ID
    UserResponse getUserById(Long id);

    // Update User
    UserResponse updateUser(Long id, UserRequest request);

    // Delete User
    void deleteUser(Long id);

    // Check Email Availability (false if already exists, true otherwise)
    boolean isEmailAvailable(String email);
}
