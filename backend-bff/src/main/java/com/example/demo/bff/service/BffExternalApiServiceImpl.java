package com.example.demo.bff.service;

import com.example.demo.bff.client.IBffExternalApiClient;
import com.example.demo.bff.interfaces.IBffExternalApiService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class BffExternalApiServiceImpl implements IBffExternalApiService {

	private Logger logger = LoggerFactory.getLogger(BffExternalApiServiceImpl.class);

	@Autowired
	private IBffExternalApiClient externalApiClient;

	@Override
	public ResponseEntity<String> getPersonajes() throws Exception {
		logger.info("BFF BffExternalApiServiceImpl getPersonajes()");
		try {
			String response = externalApiClient.getPersonajes();
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception("Error al consultar API externa (Rick and Morty): " + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<String> getPersonaje(String id) throws Exception {
		logger.info("BFF BffExternalApiServiceImpl getPersonaje() id=" + id);
		try {
			String response = externalApiClient.getPersonaje(id);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception("Error al consultar personaje específico: " + e.getMessage());
		}
	}

	@Override
	public ResponseEntity<String> getEpisodio(String id) throws Exception {
		logger.info("BFF BffExternalApiServiceImpl getEpisodio() id=" + id);
		try {
			String response = externalApiClient.getEpisodio(id);
			return ResponseEntity.status(HttpStatus.OK).body(response);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception("Error al consultar episodio: " + e.getMessage());
		}
	}
}
