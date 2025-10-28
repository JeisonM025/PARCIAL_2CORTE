package com.parcial.parcial.Service;

import com.parcial.parcial.Model.Mascota;
import com.parcial.parcial.Repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;


    public Mascota saveMascota(Mascota mascota) {

        return mascotaRepository.save(mascota);
    }

    public List<Mascota> getAllMascotas() {
        return mascotaRepository.findAll();
    }

    public Optional<Mascota> getMascotaById(Integer id) {
        return mascotaRepository.findById(id);
    }

    public void deleteMascota(Integer id) {
        mascotaRepository.deleteById(id);
    }


    public List<Object[]> findMascotasAgrupadasPorEspecie() {
        return mascotaRepository.countMascotasByEspecieNative();
    }
}