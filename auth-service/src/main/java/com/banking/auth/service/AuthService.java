
package com.banking.auth.service;
import com.banking.auth.entity.User;
import com.banking.auth.repo.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Optional;
@Service
public class AuthService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    public AuthService(UserRepository repo){ this.repo = repo; }
    public User register(User u){
        u.setPassword(encoder.encode(u.getPassword()));
        u.setRole(u.getRole()==null?"USER":u.getRole());
        return repo.save(u);
    }
    public Optional<User> login(String username, String rawPass){
        return repo.findByUsername(username).filter(u -> encoder.matches(rawPass, u.getPassword()));
    }
}
