package com.example.demo.bff.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.bff.dto.CategoriaDTO;
import com.example.demo.bff.interfaces.IBffCategoriaService;

@RestController
@RequestMapping("/api/bff/microservicio1/Categoria")
public class BffM1CategoriaController {

	private Logger logger = LoggerFactory.getLogger(BffM1CategoriaController.class);

	@Autowired
	private IBffCategoriaService categoriaService;

	@GetMapping("/findAll")
	public ResponseEntity<List<CategoriaDTO>> findAll() {
		logger.info("BffM1CategoriaController /api/bff/microservicio1/Categoria/findAll");
		ResponseEntity<List<CategoriaDTO>> categoriaDTOListResponse = null;
		try {
			categoriaDTOListResponse = categoriaService.findAll();
			if (categoriaDTOListResponse.getStatusCode() == HttpStatus.OK) {
				return categoriaDTOListResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTOListResponse.getStatusCode() + " " + "categoriaService.findAll";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable long id) {
		logger.info("BffM1CategoriaController /api/bff/microservicio1/Categoria/findById/{id}");
		ResponseEntity<CategoriaDTO> response = null;
		try {
			response = categoriaService.findById(id);
			if (response.getStatusCode() == HttpStatus.OK || response.getStatusCode() == HttpStatus.NO_CONTENT) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "categoriaService.findById id=" + id;
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody CategoriaDTO categoriaDTO) {
		logger.info("BffM1CategoriaController /api/bff/microservicio1/Categoria/create");
		ResponseEntity<CategoriaDTO> response = null;
		try {
			response = categoriaService.create(categoriaDTO);
			if (response.getStatusCode() == HttpStatus.CREATED) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "categoriaService.create";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> update(@PathVariable long id, @RequestBody CategoriaDTO categoriaDTO) {
		logger.info("BffM1CategoriaController /api/bff/microservicio1/Categoria/update/{id}");
		ResponseEntity<CategoriaDTO> response = null;
		try {
			response = categoriaService.update(id, categoriaDTO);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "categoriaService.update id=" + id;
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id) {
		logger.info("BffM1CategoriaController /api/bff/microservicio1/Categoria/delete/{id}");
		ResponseEntity<CategoriaDTO> response = null;
		try {
			response = categoriaService.deleteById(id);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "categoriaService.deleteById id=" + id;
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}
