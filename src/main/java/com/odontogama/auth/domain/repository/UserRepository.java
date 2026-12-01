package com.odontogama.auth.domain.repository;

import com.odontogama.auth.domain.model.User;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface UserRepository {
    User save(User user);

    Optional<User> findById(Long id);

    List<User> findActiveProfessionals();

    Page<User> findAll(Pageable pageable);

    Optional<User> findByEmail(String email);

    boolean existsByCro(String cro);

    boolean existsByEmail(String email);

    void deleteById(Long id);
}
