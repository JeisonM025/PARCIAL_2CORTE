package com.parcial.parcial.Controller;

import com.parcial.parcial.Model.Cliente;
import com.parcial.parcial.Service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@Tag(name = "Clientes", description = "Gestión de clientes y búsqueda de mascotas por documento")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Operation(summary = "Crear un nuevo cliente")
    @PostMapping
    public ResponseEntity<Cliente> crearCliente(@RequestBody Cliente cliente) {
        try {
            Cliente nuevoCliente = clienteService.saveCliente(cliente);
            return new ResponseEntity<>(nuevoCliente, HttpStatus.CREATED);
        } catch (IllegalArgumentException e) {
            return new ResponseEntity(e.getMessage(), HttpStatus.BAD_REQUEST);
        }
    }


    @Operation(summary = "Obtener todos los clientes")
    @GetMapping
    public List<Cliente> getAllClientes() {
        return clienteService.getAllClientes();
    }

    @Operation(summary = "Obtener cliente por ID")
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> getClienteById(@PathVariable Integer id) {
        return clienteService.getClienteById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Actualizar un cliente existente por ID")
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> actualizarCliente(@PathVariable Integer id, @RequestBody Cliente clienteDetails) {
        return clienteService.getClienteById(id)
                .map(clienteExistente -> {

                    clienteExistente.setNombre(clienteDetails.getNombre());
                    clienteExistente.setTelefono(clienteDetails.getTelefono());
                    clienteExistente.setCorreo(clienteDetails.getCorreo());
                    clienteExistente.setDireccion(clienteDetails.getDireccion());
                    Cliente actualizado = clienteService.saveCliente(clienteExistente);
                    return new ResponseEntity<>(actualizado, HttpStatus.OK);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(summary = "Eliminar un cliente por ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarCliente(@PathVariable Integer id) {
        if (clienteService.getClienteById(id).isPresent()) {
            clienteService.deleteCliente(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @Operation(summary = "Consulta Nativa: Buscar mascotas por número de documento del cliente")
    @GetMapping("/documento/{documento}/mascotas")
    public List<Object[]> findMascotasByClienteDocumento(@PathVariable String documento) {
        return clienteService.findMascotasByClienteDocumento(documento);
    }
}