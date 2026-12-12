package ch.m223.auktionshaus.controller;

import ch.m223.auktionshaus.dto.AppUserDTO;
import ch.m223.auktionshaus.dto.RegisterRequest;
import ch.m223.auktionshaus.service.AppUserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AppUserService appUserService;

    public AuthController(AppUserService appUserService) {
        this.appUserService = appUserService;
    }

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public AppUserDTO register(@Valid @RequestBody RegisterRequest request) {
        return appUserService.register(request);
    }

}
