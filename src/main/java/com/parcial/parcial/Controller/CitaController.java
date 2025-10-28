package com.parcial.parcial.Controller;

import com.parcial.parcial.Model.Cita;
import com.parcial.parcial.Service.CitaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/citas")
@Tag(name = "Citas", description = "Gestión de citas y historial de mascotas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @Operation(summary = "Crear una nueva cita")
    @PostMapping
    public ResponseEntity<Cita> crearCita(@RequestBody Cita cita) {
        Cita nuevaCita = citaService.saveCita(cita);
        return new ResponseEntity<>(nuevaCita, HttpStatus.CREATED);
    }

    @Operation(summary = "Obtener todas las citas")
    @GetMapping
    public List<Cita> getAllCitas() {
        return citaService.getAllCitas();
    }

    @Operation(summary = "Obtener cita por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Cita> getCitaById(@PathVariable Integer id) {
        return citaService.getCitaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar una cita existente por ID (incluye fecha, motivo, estado)")
    @PutMapping("/{id}")
    public ResponseEntity<Cita> actualizarCita(@PathVariable Integer id, @RequestBody Cita citaDetails) {
        return citaService.getCitaById(id)
                .map(citaExistente -> {

                    citaExistente.setFechaHora(citaDetails.getFechaHora());
                    citaExistente.setMotivo(citaDetails.getMotivo());
                    citaExistente.setEstado(citaDetails.getEstado());
                    citaExistente.setIdCita(id);

                    Cita actualizado = citaService.saveCita(citaExistente);
                    return new ResponseEntity<>(actualizado, HttpStatus.OK);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar una cita por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCita(@PathVariable Integer id) {
        if (citaService.getCitaById(id).isPresent()) {
            citaService.deleteCita(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Consulta Nativa: Historial de citas de una mascota",
            description = "Muestra fecha, motivo, estado y el veterinario que la atendió, buscando por ID de la mascota.")
    @GetMapping("/mascota/{idMascota}/historial")
    public List<Object[]> findHistorialCitasByMascota(@PathVariable Integer idMascota) {
        return citaService.findHistorialCitasByMascota(idMascota);
    }
}