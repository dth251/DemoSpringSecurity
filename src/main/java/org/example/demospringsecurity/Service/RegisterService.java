package org.example.demospringsecurity.Service;

import lombok.RequiredArgsConstructor;
import org.example.demospringsecurity.dto.Reponse.RegisterResponse;
import org.example.demospringsecurity.dto.request.RegisterRequest;
import org.example.demospringsecurity.entity.ERole;
import org.example.demospringsecurity.entity.Role;
import org.example.demospringsecurity.entity.User;
import org.example.demospringsecurity.repository.RoleRepository;
import org.example.demospringsecurity.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RegisterService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final RoleRepository roleRepository;

    public RegisterResponse register(RegisterRequest dto) {

        if (userRepository.existsByUsername(dto.getUsername()))
            throw new RuntimeException("Username đã tồn tại");

        if (userRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email đã được sử dụng");


        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setFullName(dto.getFullName());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));

        // Gán role mặc định ROLE_USER
        Role userRole = roleRepository
                .findByName(ERole.ROLE_USER)
                .orElseThrow(() ->
                        new RuntimeException("Error: Role is not found.")
                );
        // đẩy vào db
        user.getRoles().add(userRole);

        User saved = userRepository.save(user);


        //  trả response
        return new RegisterResponse(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                "Đăng ký thành công"
        );
    }
}
