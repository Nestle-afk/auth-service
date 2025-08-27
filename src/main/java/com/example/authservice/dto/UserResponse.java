//при возврате данных пользователя
package com.example.authservice.dto;

import com.example.authservice.entity.Role;
import lombok.Data;

@Data
public class UserResponse {
    private Long id;
    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;

    public UserResponse(Long id, String username, String email, String firstName, String lastName, Role role) {
    }
}
