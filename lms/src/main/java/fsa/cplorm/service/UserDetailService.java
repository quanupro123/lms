package fsa.cplorm.service;

import fsa.cplorm.model.User;
import fsa.cplorm.repository.UserRepository;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;

@Service
public class UserDetailService implements UserDetailsService {

    private final UserRepository userRepository;

    public UserDetailService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        // Mapping role từ roleId → authority
        String roleName = "ROLE_USER";
        if (user.getRoleId() != null) {
            switch (user.getRoleId()) {
                case 1 -> roleName = "ROLE_ADMIN";
                case 2 -> roleName = "ROLE_TEACHER";
                default -> roleName = "ROLE_STUDENT";
            }
        }

        List<GrantedAuthority> authorities = Collections.singletonList(
                new SimpleGrantedAuthority(roleName)
        );

        boolean isActive = "ACTIVE".equalsIgnoreCase(user.getStatus());

        return new org.springframework.security.core.userdetails.User(
                user.getEmail(),
                user.getHashPassword(),
                isActive,
                true,
                true,
                true,
                authorities
        );
    }
}
