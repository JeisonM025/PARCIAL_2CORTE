package com.parcial.parcial.Repository;

import com.parcial.parcial.Model.Mascota;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface MascotaRepository extends JpaRepository<Mascota, Integer> {


    @Query(
            value = "SELECT m.nombre, m.especie, m.raza, c.nombre AS dueno " +
                    "FROM mascota m JOIN cliente c ON m.id_cliente = c.id_cliente " +
                    "WHERE c.documento = :documentoCliente",
            nativeQuery = true
    )

    List<Object[]> findMascotasByClienteDocumentoNative(@Param("documentoCliente") String documentoCliente);


    @Query(
            value = "SELECT especie, COUNT(id_mascota) AS total FROM mascota GROUP BY especie ORDER BY total DESC",
            nativeQuery = true
    )
    List<Object[]> countMascotasByEspecieNative();
}