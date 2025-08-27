//при обновлении пользователя
package com.example.authservice.dto;

import com.example.authservice.entity.Role;
import lombok.Data;
@Data
public class UserRequest {

    private String username;
    private String email;
    private String firstName;
    private String lastName;
    private Role role;
    private String password;

}
