package es.dsrroma.school.springboot.integracionbase.services;

import java.util.List;

import es.dsrroma.school.springboot.integracionbase.dtos.ActaDTO;
import es.dsrroma.school.springboot.integracionbase.exceptions.EntityNotFoundException;

public interface ActaService {
	ActaDTO findActaById(Long requestId);
	
	List<ActaDTO> findAllActas();
	
	ActaDTO createActa(ActaDTO newActaRequest);
	
	ActaDTO updateActa(Long requestId, ActaDTO updatedActa);
	
	void deleteActa(Long id);

}
