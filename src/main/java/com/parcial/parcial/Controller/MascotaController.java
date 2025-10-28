package com.parcial.parcial.Controller;

import com.parcial.parcial.Model.Mascota;
import com.parcial.parcial.Service.MascotaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/mascotas")
@Tag(name = "Mascotas", description = "Gestión de mascotas y agrupación por especie")
public class MascotaController {

    @Autowired
    private MascotaService mascotaService;


    @Operation(summary = "Crear una nueva mascota")
    @PostMapping
    public ResponseEntity<Mascota> crearMascota(@RequestBody Mascota mascota) {
        Mascota nuevaMascota = mascotaService.saveMascota(mascota);
        return new ResponseEntity<>(nuevaMascota, HttpStatus.CREATED);
    }

    @Operation(summary = "Obtener todas las mascotas")
    @GetMapping
    public List<Mascota> getAllMascotas() {
        return mascotaService.getAllMascotas();
    }

    @Operation(summary = "Obtener mascota por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Mascota> getMascotaById(@PathVariable Integer id) {
        return mascotaService.getMascotaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar una mascota existente por ID")
    @PutMapping("/{id}")
    public ResponseEntity<Mascota> actualizarMascota(@PathVariable Integer id, @RequestBody Mascota mascotaDetails) {
        return mascotaService.getMascotaById(id)
                .map(mascotaExistente -> {
                    mascotaExistente.setNombre(mascotaDetails.getNombre());
                    mascotaExistente.setEspecie(mascotaDetails.getEspecie());
                    mascotaExistente.setRaza(mascotaDetails.getRaza());
                    mascotaExistente.setSexo(mascotaDetails.getSexo());
                    mascotaExistente.setFechaNac(mascotaDetails.getFechaNac());
                    mascotaExistente.setIdMascota(id);

                    Mascota actualizado = mascotaService.saveMascota(mascotaExistente);
                    return new ResponseEntity<>(actualizado, HttpStatus.OK);
                })
                .orElse(ResponseEntity.notFound().build());
    }


    @Operation(summary = "Eliminar una mascota por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarMascota(@PathVariable Integer id) {
        if (mascotaService.getMascotaById(id).isPresent()) {
            mascotaService.deleteMascota(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Consulta Nativa: Total de mascotas agrupadas por especie")
    @GetMapping("/especies/conteo")
    public List<Object[]> countMascotasByEspecie() {
        return mascotaService.findMascotasAgrupadasPorEspecie();
    }
}