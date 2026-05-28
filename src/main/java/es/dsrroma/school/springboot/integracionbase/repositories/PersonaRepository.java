package es.dsrroma.school.springboot.integracionbase.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.dsrroma.school.springboot.integracionbase.models.Persona;

public interface PersonaRepository extends JpaRepository<Persona, Long> {
	@Query("select p from Reunion r join r.participantes p where r.acta.contenido like %:palabra%")
	List<Persona> encontrarPasticipantesDeReunionesConPalabraEnActa(@Param("palabra") String palabra);

}
