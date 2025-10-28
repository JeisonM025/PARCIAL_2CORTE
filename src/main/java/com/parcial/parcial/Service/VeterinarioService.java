package com.parcial.parcial.Service;

import com.parcial.parcial.Model.Veterinario;
import com.parcial.parcial.Repository.CitaRepository;
import com.parcial.parcial.Repository.VeterinarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VeterinarioService {

    @Autowired
    private VeterinarioRepository veterinarioRepository;

    @Autowired
    private CitaRepository citaRepository; // Necesario para las consultas nativas

    // --- C/U: CREATE / UPDATE ---
    public Veterinario saveVeterinario(Veterinario veterinario) {

        if (veterinario.getIdVeterinario() == null || (veterinario.getIdVeterinario() != null && veterinarioRepository.findByRegistroProfesional(veterinario.getRegistroProfesional()).isPresent() && !veterinarioRepository.findById(veterinario.getIdVeterinario()).get().getRegistroProfesional().equals(veterinario.getRegistroProfesional()))) {
            if (veterinarioRepository.findByRegistroProfesional(veterinario.getRegistroProfesional()).isPresent() && (veterinario.getIdVeterinario() == null || !veterinarioRepository.findById(veterinario.getIdVeterinario()).get().getRegistroProfesional().equals(veterinario.getRegistroProfesional()))) {
                throw new IllegalArgumentException("Ya existe un veterinario con ese registro profesional: " + veterinario.getRegistroProfesional());
            }
        }
        return veterinarioRepository.save(veterinario);
    }

    // --- R: READ ---
    public List<Veterinario> getAllVeterinarios() {
        return veterinarioRepository.findAll();
    }

    public Optional<Veterinario> getVeterinarioById(Integer id) {
        return veterinarioRepository.findById(id);
    }


    public void deleteVeterinario(Integer id) {
        veterinarioRepository.deleteById(id);
    }


    public List<Object[]> findCitasPendientes(Integer idVeterinario) {
        return citaRepository.findCitasPendientesByVeterinarioNative(idVeterinario);
    }


    public List<Object[]> findVeterinariosConMasCitasAtendidas() {
        return citaRepository.findVeterinariosConMasCitasAtendidasNative();
    }
}