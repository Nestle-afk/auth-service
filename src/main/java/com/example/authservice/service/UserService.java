package com.example.authservice.service;

import com.example.authservice.dto.UserRequest;
import com.example.authservice.entity.Role;
import com.example.authservice.entity.User;
import com.example.authservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

@RequiredArgsConstructor
@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Ищем пользователя в базе данных по username
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found: " + username));

        // Преобразуем нашу сущность User в UserDetails, который понимает Spring Security
        return org.springframework.security.core.userdetails.User
                .withUsername(user.getUsername())
                .password(user.getPassword())
                .roles(user.getRole().name()) // Преобразуем Role.USER в "ROLE_USER"
                .accountExpired(false) // Аккаунт не просрочен
                .accountLocked(false) // Аккаунт не заблокирован
                .credentialsExpired(false) // Учетные данные не просрочены
                .disabled(false) // Аккаунт включен
                .build();
    }

    public User createUser(UserRequest userRequest) {
        // Проверка уникальности username и email
        if (userRepository.existsByUsername(userRequest.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        if (userRepository.existsByEmail(userRequest.getEmail())) {
            throw new RuntimeException("Email already exists");
        }

        User user = new User();
        user.setUsername(userRequest.getUsername());
        user.setPassword(passwordEncoder.encode(userRequest.getPassword()));
        user.setEmail(userRequest.getEmail());
        user.setFirstName(userRequest.getFirstName());
        user.setLastName(userRequest.getLastName());
        user.setRole(Role.USER); // По умолчанию роль USER

//        // Отправка уведомления ADMINам о создании пользователя
//        notificationUtil.notifyAdminsAboutUserCreation(savedUser);
        return userRepository.save(user);
    }

    public User updateUser (){

    }

}