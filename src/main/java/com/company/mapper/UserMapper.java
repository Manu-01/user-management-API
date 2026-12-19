
package com.company.mapper;

import com.company.dto.UserRequest;
import com.company.dto.UserResponse;
import com.company.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    // Convert Request DTO to Entity
    public User toEntity(UserRequest request) {

        User user = new User();

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setAge(request.getAge());

        return user;
    }

    // Convert Entity to Response DTO
    public UserResponse toResponse(User user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setFirstName(user.getFirstName());
        response.setLastName(user.getLastName());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setAge(user.getAge());
        response.setCreatedAt(user.getCreatedAt());

        return response;
    }
}
