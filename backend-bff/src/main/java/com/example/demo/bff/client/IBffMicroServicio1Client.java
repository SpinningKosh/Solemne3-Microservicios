package com.example.demo.bff.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.bff.dto.CategoriaDTO;

@FeignClient(name = "microservicio1")
public interface IBffMicroServicio1Client {

	String PATH = "/api/microservicio1/Categoria";

	@GetMapping(PATH + "/findAll")
	ResponseEntity<List<CategoriaDTO>> findAll();

	@GetMapping(PATH + "/findById/{id}")
	ResponseEntity<CategoriaDTO> findById(@PathVariable long id);

	@PostMapping(PATH + "/create")
	ResponseEntity<CategoriaDTO> create(@RequestBody CategoriaDTO categoriaDTO);

	@PutMapping(PATH + "/update/{id}")
	ResponseEntity<CategoriaDTO> update(@PathVariable long id, @RequestBody CategoriaDTO categoriaDTO);

	@DeleteMapping(PATH + "/delete/{id}")
	ResponseEntity<CategoriaDTO> deleteById(@PathVariable Long id);
}
