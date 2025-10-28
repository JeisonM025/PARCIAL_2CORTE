package com.parcial.parcial.Service;

import com.parcial.parcial.Model.Cita;
import com.parcial.parcial.Repository.CitaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;



    public Cita saveCita(Cita cita) {

        if (cita.getIdCita() == null && (cita.getEstado() == null || cita.getEstado().isEmpty())) {
            cita.setEstado("Programada");
        }

        return citaRepository.save(cita);
    }



    public List<Cita> getAllCitas() {
        return citaRepository.findAll();
    }

    public Optional<Cita> getCitaById(Integer id) {
        return citaRepository.findById(id);
    }

    public void deleteCita(Integer id) {
        citaRepository.deleteById(id);
    }



    public List<Object[]> findCitasPendientes(Integer idVeterinario) {
        return citaRepository.findCitasPendientesByVeterinarioNative(idVeterinario);
    }

    public List<Object[]> findHistorialCitasByMascota(Integer idMascota) {
        return citaRepository.findHistorialCitasByMascotaNative(idMascota);
    }

    public List<Object[]> findVeterinariosConMasCitasAtendidas() {
        return citaRepository.findVeterinariosConMasCitasAtendidasNative();
    }
}