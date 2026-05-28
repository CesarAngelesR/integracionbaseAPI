package es.dsrroma.school.springboot.integracionbase.dtos;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class ActaDTO {
	private Long id;
	
	@NotBlank(message = "El contenido del acta no puede estar vacío")
	@Size(min = 30, max = 1023, message = "El contenido del acta debe tener entre 10 y 1023 caracteres")
	private String contenido;
}
