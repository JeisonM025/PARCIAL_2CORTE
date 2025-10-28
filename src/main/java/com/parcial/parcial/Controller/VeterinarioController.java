package com.parcial.parcial.Controller;

import com.parcial.parcial.Model.Veterinario;
import com.parcial.parcial.Service.VeterinarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/veterinarios")
@Tag(name = "Veterinarios", description = "Gestión de veterinarios y estadísticas de citas")
public class VeterinarioController {

    @Autowired
    private VeterinarioService veterinarioService;


    @Operation(summary = "Crear un nuevo veterinario")
    @PostMapping
    public ResponseEntity<Veterinario> crearVeterinario(@RequestBody Veterinario veterinario) {
        try {
            Veterinario nuevoVeterinario = veterinarioService.saveVeterinario(veterinario);
            return new ResponseEntity<>(nuevoVeterinario, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }


    @Operation(summary = "Obtener todos los veterinarios")
    @GetMapping
    public List<Veterinario> getAllVeterinarios() {
        return veterinarioService.getAllVeterinarios();
    }

    @Operation(summary = "Obtener veterinario por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Veterinario> getVeterinarioById(@PathVariable Integer id) {
        return veterinarioService.getVeterinarioById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @Operation(summary = "Actualizar un veterinario existente por ID")
    @PutMapping("/{id}")
    public ResponseEntity<Veterinario> actualizarVeterinario(@PathVariable Integer id, @RequestBody Veterinario veterinarioDetails) {
        return veterinarioService.getVeterinarioById(id)
                .map(veterinarioExistente -> {
                    try {

                        veterinarioExistente.setNombre(veterinarioDetails.getNombre());
                        veterinarioExistente.setEspecialidad(veterinarioDetails.getEspecialidad());
                        veterinarioExistente.setRegistroProfesional(veterinarioDetails.getRegistroProfesional());
                        veterinarioExistente.setIdVeterinario(id);

                        Veterinario actualizado = veterinarioService.saveVeterinario(veterinarioExistente);
                        return new ResponseEntity<>(actualizado, HttpStatus.OK);
                    } catch (IllegalArgumentException e) {
                        return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
                    }
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un veterinario por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarVeterinario(@PathVariable Integer id) {
        if (veterinarioService.getVeterinarioById(id).isPresent()) {
            veterinarioService.deleteVeterinario(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }


    @Operation(summary = "Consulta Nativa: Citas pendientes de un veterinario (a partir de la hora actual)")
    @GetMapping("/{idVeterinario}/citas/pendientes")
    public List<Object[]> findCitasPendientes(@PathVariable Integer idVeterinario) {
        return veterinarioService.findCitasPendientes(idVeterinario);
    }

    @Operation(summary = "Consulta Nativa: Top veterinarios con más citas atendidas")
    @GetMapping("/top-atendidas")
    public List<Object[]> findVeterinariosConMasCitasAtendidas() {
        return veterinarioService.findVeterinariosConMasCitasAtendidas();
    }
}