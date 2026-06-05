package com.example.demo.Repository;

import com.example.demo.Entity.ProfileEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProfileRepository extends JpaRepository<ProfileEntity,Long> {

    //CRUD operations  are automatically performed
    Optional<ProfileEntity> findByEmail(String email);
}
