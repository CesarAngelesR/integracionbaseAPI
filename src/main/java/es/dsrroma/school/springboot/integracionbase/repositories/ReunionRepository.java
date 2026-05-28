package es.dsrroma.school.springboot.integracionbase.repositories;

import java.time.Instant;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.dsrroma.school.springboot.integracionbase.models.Reunion;

public interface ReunionRepository extends JpaRepository<Reunion, Long> {
	
	@Query("select r from Reunion r where size(r.participantes) = :n")
	List<Reunion> encontrarReunionesConNParticipantes(@Param("n") int n);
	
	
	@Query("select r from Reunion r where r.sala.capacidad > :capacidad")
	List<Reunion>  encontrarReunionesConSalaCapacidadMayorQue(@Param("capacidad") int capacidad);
	
	@Query("select r from Reunion r join r.participantes p where p.apellidos = :apellidos")
	List<Reunion>  encontrarReunionesPorParticipanteApellido(@Param("apellidos") String apellidos);
	
	List<Reunion> findByFechaBeforeAndActaIsNull(Instant fecha);


}