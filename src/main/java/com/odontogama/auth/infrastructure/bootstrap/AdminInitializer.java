package com.odontogama.auth.infrastructure.bootstrap;

import com.odontogama.auth.application.usecase.CreateUserUseCase;
import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.domain.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements ApplicationRunner {

    private final CreateUserUseCase createUserUseCase;
    private final UserRepository userRepository;
    private final String adminEmail;
    private final String adminName;
    private final String adminPassword;

    public AdminInitializer(
            CreateUserUseCase createUserUseCase,
            UserRepository userRepository,
            @Value("${admin.email}") String adminEmail,
            @Value("${admin.name:Administrador}") String adminName,
            @Value("${admin.password}") String adminPassword) {

        this.createUserUseCase = createUserUseCase;
        this.userRepository = userRepository;
        this.adminEmail = adminEmail;
        this.adminName = adminName;
        this.adminPassword = adminPassword;
    }
    @Override
    public void run(ApplicationArguments args) throws Exception {
         if (!userRepository.existsByEmail(adminEmail)){
            createUserUseCase.execute(adminEmail,adminName,null,adminPassword, UserRole.ADMIN);
        }

    }
}
