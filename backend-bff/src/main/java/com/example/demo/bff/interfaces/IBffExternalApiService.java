package com.example.demo.bff.interfaces;

import org.springframework.http.ResponseEntity;

public interface IBffExternalApiService {
	ResponseEntity<String> getPersonajes() throws Exception;
	ResponseEntity<String> getPersonaje(String id) throws Exception;
	ResponseEntity<String> getEpisodio(String id) throws Exception;
}
