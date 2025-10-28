package com.parcial.parcial.Service;

import com.parcial.parcial.Model.Cliente;
import com.parcial.parcial.Repository.ClienteRepository;
import com.parcial.parcial.Repository.MascotaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private MascotaRepository mascotaRepository;

    // --- CRUD BÁSICO ---

    public Cliente saveCliente(Cliente cliente) {

        if (clienteRepository.findByDocumento(cliente.getDocumento()).isPresent()) {
            throw new IllegalArgumentException("Ya existe un cliente con ese número de documento: " + cliente.getDocumento());
        }
        return clienteRepository.save(cliente);
    }
    public void deleteCliente(Integer id) {
        clienteRepository.deleteById(id);
    }
    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> getClienteById(Integer id) {

        return clienteRepository.findById(id);
    }

    public List<Object[]> findMascotasByClienteDocumento(String documento) {

        return mascotaRepository.findMascotasByClienteDocumentoNative(documento);
    }
}