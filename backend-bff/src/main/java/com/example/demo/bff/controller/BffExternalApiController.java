package com.example.demo.bff.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.bff.interfaces.IBffExternalApiService;

@RestController
@RequestMapping("/api/bff/external/rickandmorty")
public class BffExternalApiController {

	private Logger logger = LoggerFactory.getLogger(BffExternalApiController.class);

	@Autowired
	private IBffExternalApiService externalApiService;

	@GetMapping("/findAll")
	public ResponseEntity<?> getPersonajes() {
		logger.info("BffExternalApiController /api/bff/external/rickandmorty/findAll");
		try {
			ResponseEntity<String> response = externalApiService.getPersonajes();
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "externalApiService.getPersonajes";
				logger.error(error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> getPersonaje(@PathVariable("id") String id) {
		logger.info("BffExternalApiController /api/bff/external/rickandmorty/findById/" + id);
		try {
			ResponseEntity<String> response = externalApiService.getPersonaje(id);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "externalApiService.getPersonaje";
				logger.error(error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/findByEpisodio/{id}")
	public ResponseEntity<?> getEpisodio(@PathVariable("id") String id) {
		logger.info("BffExternalApiController /api/bff/external/rickandmorty/findByEpisodio/" + id);
		try {
			ResponseEntity<String> response = externalApiService.getEpisodio(id);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "externalApiService.getEpisodio";
				logger.error(error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}
