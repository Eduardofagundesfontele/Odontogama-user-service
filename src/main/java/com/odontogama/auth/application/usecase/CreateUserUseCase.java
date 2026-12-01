package com.odontogama.auth.application.usecase;

import com.odontogama.auth.domain.exception.UserErrorCode;
import com.odontogama.auth.domain.exception.UserException;
import com.odontogama.auth.domain.model.User;
import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User execute(String email,String name, String cro,String password,UserRole userRole){

        if (userRepository.existsByEmail(email)){
            throw new UserException(UserErrorCode.EMAIL_ALREADY_EXISTS);
        }
        if (cro != null && userRepository.existsByCro(cro)){
            throw new UserException(UserErrorCode.CRO_ALREADY_EXISTS);
        }


        String encodedPassword = passwordEncoder.encode(password);

        User user = User.create(
                email,
                name,
                cro,
                encodedPassword,
                userRole);

        return userRepository.save(user);
    }
}
