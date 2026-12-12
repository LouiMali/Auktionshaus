package ch.m223.auktionshaus.service;

import ch.m223.auktionshaus.dto.AppUserDTO;
import ch.m223.auktionshaus.dto.RegisterRequest;
import ch.m223.auktionshaus.exception.UsernameTakenException;
import ch.m223.auktionshaus.model.AppUser;
import ch.m223.auktionshaus.model.Role;
import ch.m223.auktionshaus.repository.AppUserRepository;
import jakarta.transaction.Transactional;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

@Service
public class AppUserService {

    private static final int START_GOLD = 1000;

    private final AppUserRepository appUserRepository;
    private final PasswordEncoder passwordEncoder;

    public AppUserService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
        this.appUserRepository = appUserRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public AppUserDTO register(RegisterRequest request) {
        String username = this.normalize(request.username());
        if(appUserRepository.existsByUsername(username)){
            throw new UsernameTakenException(username);
        }
        String hash = passwordEncoder.encode(request.password());
        AppUser user = new AppUser(username, hash, START_GOLD, Role.PLAYER);
        try {
            AppUser saved = appUserRepository.save(user);
            return toDTO(saved);
        }catch (DataIntegrityViolationException exception) {
            throw new UsernameTakenException(username);
        }
    }

    private AppUserDTO toDTO(AppUser user) {
        return new AppUserDTO(user.getId(), user.getUsername(), user.getGold(), user.getRole().name());
    }

    private String normalize(String username) {
        return username.trim().toLowerCase(Locale.ROOT); // "Lea " und "lea" sind dieselbe Person
    }
}
