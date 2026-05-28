package es.dsrroma.school.springboot.integracionbase.seguridad;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class GeneradorBCrypt {
	
	public static void main(String[] args) {
		String password = "1234";
		String hash = new BCryptPasswordEncoder().encode(password);
		System.out.println("Password encriptado: " + hash);
	}

}
