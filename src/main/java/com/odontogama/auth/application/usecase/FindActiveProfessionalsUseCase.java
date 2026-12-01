package com.odontogama.auth.application.usecase;

import com.odontogama.auth.domain.model.User;
import com.odontogama.auth.domain.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FindActiveProfessionalsUseCase {

    private final UserRepository userRepository;

    public List<User> execute(){

        return userRepository.findActiveProfessionals();

    }
}
