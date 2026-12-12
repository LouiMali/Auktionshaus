package ch.m223.auktionshaus.service;

import ch.m223.auktionshaus.dto.AppUserDTO;
import ch.m223.auktionshaus.dto.RegisterRequest;
import ch.m223.auktionshaus.model.AppUser;
import ch.m223.auktionshaus.model.Role;
import ch.m223.auktionshaus.repository.AppUserRepository;
import org.springframework.stereotype.Service;

@Service
public class AppUserService {

    private static final int START_GOLD = 1000;

    private final AppUserRepository appUserRepository;

    public AppUserService(AppUserRepository appUserRepository) {
        this.appUserRepository = appUserRepository;
    }

    public AppUserDTO register(RegisterRequest request) {
        AppUser user = new AppUser(request.username(), request.password(), START_GOLD, Role.PLAYER);
        AppUser saved = appUserRepository.save(user);
        return toDTO(saved);
    }

    private AppUserDTO toDTO(AppUser user) {
        return new AppUserDTO(user.getId(), user.getUsername(), user.getGold(), user.getRole().name());
    }
}
