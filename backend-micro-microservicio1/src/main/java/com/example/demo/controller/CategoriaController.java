package com.example.demo.controller;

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

import com.example.demo.dto.CategoriaDTO;
import com.example.demo.interfaces.ICategoriaService;

@RestController
@RequestMapping("/api/microservicio1/Categoria")
public class CategoriaController {

	private Logger logger = LoggerFactory.getLogger(CategoriaController.class);

	@Autowired
	private ICategoriaService categoriaService;

	@GetMapping("/findAll")
	public ResponseEntity<?> findAll() {
		logger.info("Micro1 CategoriaController /api/microservicio1/Categoria/findAll");
		ResponseEntity<List<CategoriaDTO>> categoriaDTOListResponse;
		try {
			categoriaDTOListResponse = categoriaService.findAll();
			if (categoriaDTOListResponse.getStatusCode() == HttpStatus.OK) {
				return categoriaDTOListResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTOListResponse.getStatusCode() + " " + "categoriaService.findAll";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@GetMapping("/findById/{id}")
	public ResponseEntity<?> findById(@PathVariable long id) {
		logger.info("Micro1 CategoriaController /api/microservicio1/Categoria/findById/{id}");
		ResponseEntity<CategoriaDTO> categoriaDTOResponse;
		try {
			categoriaDTOResponse = categoriaService.findById(id);
			if (categoriaDTOResponse.getStatusCode() == HttpStatus.OK || categoriaDTOResponse.getStatusCode() == HttpStatus.NO_CONTENT) {
				return categoriaDTOResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTOResponse.getStatusCode() + " " + "categoriaService.findById id=" + id;
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PostMapping("/create")
	public ResponseEntity<?> create(@RequestBody CategoriaDTO categoriaDTO) {
		logger.info("Micro1 CategoriaController /api/microservicio1/Categoria/create");
		ResponseEntity<CategoriaDTO> categoriaDTOsavedResponse;
		try {
			categoriaDTOsavedResponse = categoriaService.create(categoriaDTO);
			if (categoriaDTOsavedResponse.getStatusCode() == HttpStatus.CREATED) {
				return categoriaDTOsavedResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTOsavedResponse.getStatusCode() + " " + "categoriaService.create";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@PutMapping("/update/{id}")
	public ResponseEntity<?> update(@PathVariable long id, @RequestBody CategoriaDTO categoriaDTO) {
		logger.info("Micro1 CategoriaController /api/microservicio1/Categoria/update/{id}");
		ResponseEntity<CategoriaDTO> categoriaDTOupdatedResponse;
		try {
			categoriaDTOupdatedResponse = categoriaService.update(id, categoriaDTO);
			if (categoriaDTOupdatedResponse.getStatusCode() == HttpStatus.OK) {
				return categoriaDTOupdatedResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTOupdatedResponse.getStatusCode() + " " + "categoriaService.update id=" + id;
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}

	@DeleteMapping("/delete/{id}")
	public ResponseEntity<?> deleteById(@PathVariable Long id) {
		logger.info("Micro1 CategoriaController /api/microservicio1/Categoria/delete/{id}");
		ResponseEntity<CategoriaDTO> categoriaDTODeletedResponse;
		try {
			categoriaDTODeletedResponse = categoriaService.deleteById(id);
			if (categoriaDTODeletedResponse.getStatusCode() == HttpStatus.OK) {
				return categoriaDTODeletedResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTODeletedResponse.getStatusCode() + " " + "categoriaService.deleteById id=" + id;
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
}
