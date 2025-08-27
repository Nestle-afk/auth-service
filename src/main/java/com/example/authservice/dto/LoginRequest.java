// для получения данных при входе в аккаунт
package com.example.authservice.dto;

import lombok.Data;
import lombok.Getter;

@Getter
@Data
public class LoginRequest {
    private String username;
    private String password;

}
