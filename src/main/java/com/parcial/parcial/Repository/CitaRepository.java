package com.parcial.parcial.Repository;

import com.parcial.parcial.Model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository

public interface CitaRepository extends JpaRepository<Cita, Integer> {

    @Query(
            value = "SELECT c.fecha_hora, c.motivo, m.nombre AS mascota_nombre " +
                    "FROM cita c JOIN mascota m ON c.id_mascota = m.id_mascota " +
                    "WHERE " +
                    "c.id_veterinario = :idVeterinario " +
                    "AND c.estado = 'Programada' " +
                    "AND c.fecha_hora >= NOW() " +
                    "ORDER BY c.fecha_hora ASC",
            nativeQuery = true
    )
    List<Object[]> findCitasPendientesByVeterinarioNative(@Param("idVeterinario") Integer idVeterinario);



    @Query(
            value = "SELECT c.fecha_hora, c.motivo, c.estado, v.nombre AS nombre_veterinario " +
                    "FROM cita c JOIN veterinario v ON c.id_veterinario = v.id_veterinario " +
                    "WHERE " +
                    "c.id_mascota = :idMascota " +
                    "ORDER BY c.fecha_hora DESC",
            nativeQuery = true
    )
    List<Object[]> findHistorialCitasByMascotaNative(@Param("idMascota") Integer idMascota);


    @Query(value = "SELECT v.nombre, COUNT(c.id_cita) AS total_citas " +
            "FROM veterinario v JOIN cita c ON v.id_veterinario = c.id_veterinario " +
            "WHERE c.estado = 'Atendida' " +
            "GROUP BY v.id_veterinario " +
            "ORDER BY total_citas DESC", nativeQuery = true)
    List<Object[]> findVeterinariosConMasCitasAtendidasNative();
}