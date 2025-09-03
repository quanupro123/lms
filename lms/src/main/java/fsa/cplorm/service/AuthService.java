package fsa.cplorm.service;

import fsa.cplorm.dto.LoginRequest;
import fsa.cplorm.dto.RegisterRequest;
import fsa.cplorm.model.User;
import fsa.cplorm.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    public String register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.getEmail())) {
            return "Email đã tồn tại!";
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setHashPassword(passwordEncoder.encode(request.getPassword()));
        user.setFullName(request.getFullName());
        user.setPhone(request.getPhone());
        user.setStatus("ACTIVE");

        if ("student".equalsIgnoreCase(request.getRole())) {
            user.setRoleId(2);
        } else if ("teacher".equalsIgnoreCase(request.getRole())) {
            user.setRoleId(3);
        } else {
            return "Role không hợp lệ!";
        }

        userRepository.save(user);
        return "Đăng ký thành công!";
    }

    public Authentication login(LoginRequest request) {
        return authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getEmail(), request.getPassword())
        );
    }
}
