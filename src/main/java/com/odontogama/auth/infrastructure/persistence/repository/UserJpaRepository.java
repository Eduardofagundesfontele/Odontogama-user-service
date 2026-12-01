package com.odontogama.auth.infrastructure.persistence.repository;

import com.odontogama.auth.domain.model.UserRole;
import com.odontogama.auth.infrastructure.persistence.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface UserJpaRepository extends JpaRepository<UserEntity,Long> {
    Optional<UserEntity> findByEmail(String email);

    boolean existsByEmail(String email);

    boolean existsByCro(String cro);

    List<UserEntity> findByRoleAndActiveTrue(UserRole role);
}
