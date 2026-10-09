package foodflow.infrastructure.security.Controlles;

import foodflow.infrastructure.security.jwt.AuthResponse;
import foodflow.infrastructure.security.jwt.LoginRequest;
import foodflow.infrastructure.security.jwt.RegisterRequest;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Data
@Builder
@Service
public class AuthService {
    public AuthResponse login(LoginRequest request) {
        return null;
    }

    public AuthResponse register(RegisterRequest request) {
        return null;
    }
}
