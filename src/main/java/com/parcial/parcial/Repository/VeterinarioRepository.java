package com.parcial.parcial.Repository;

import com.parcial.parcial.Model.Veterinario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository

public interface VeterinarioRepository extends JpaRepository<Veterinario, Integer> {


    Optional<Veterinario> findByRegistroProfesional(String registroProfesional);


}