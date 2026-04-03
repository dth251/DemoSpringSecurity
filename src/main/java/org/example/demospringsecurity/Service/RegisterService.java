package org.example.demospringsecurity.Service;

import lombok.RequiredArgsConstructor;
import org.example.demospringsecurity.dto.Reponse.RegisterResponse;
import org.example.demospringsecurity.dto.request.RegisterRequest;
import org.example.demospringsecurity.entity.User;
import org.example.demospringsecurity.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public RegisterResponse register(RegisterRequest dto) {

        // ── Bước 1: validate username ──────────────────────
        if (userRepository.existsByUsername(dto.getUsername()))
            throw new RuntimeException("Username đã tồn tại");

        // ── Bước 2: validate email ─────────────────────────
        if (userRepository.existsByEmail(dto.getEmail()))
            throw new RuntimeException("Email đã được sử dụng");

        // ── Bước 3: map DTO → entity ───────────────────────
        User user = new User();
        user.setUsername(dto.getUsername());
        user.setEmail(dto.getEmail());
        user.setFullName(dto.getFullName());

        // ── Bước 4: hash password trước khi lưu ───────────
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        // "123456" → "$2a$10$xK9mL2pQrT8v..."

        // ── Bước 5: lưu DB ────────────────────────────────
        User saved = userRepository.save(user);

        // ── Bước 6: trả response (không có password) ──────
        return new RegisterResponse(
                saved.getId(),
                saved.getUsername(),
                saved.getEmail(),
                "Đăng ký thành công"
        );
    }
}
