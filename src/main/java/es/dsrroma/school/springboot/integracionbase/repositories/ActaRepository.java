package es.dsrroma.school.springboot.integracionbase.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import es.dsrroma.school.springboot.integracionbase.models.Acta;

public interface ActaRepository extends JpaRepository<Acta, Long> {
	
	@Query("select r.acta from Reunion r where r.id = :personaId")
	List<Acta> findActasPorParticipante(@Param("personaId") Long personaId);

}
