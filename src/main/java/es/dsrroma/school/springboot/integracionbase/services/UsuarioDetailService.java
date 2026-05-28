package es.dsrroma.school.springboot.integracionbase.services;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

public interface UsuarioDetailService {
	
	UserDetails loadUserByUsername(String username) throws UsernameNotFoundException;

}
