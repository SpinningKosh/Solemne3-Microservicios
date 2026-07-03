package com.example.demo.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.example.demo.dto.CategoriaDTO;

@FeignClient(name = "microservicio1")
public interface ICategoriaClient {

	@GetMapping("/api/microservicio1/Categoria/findById/{id}")
	ResponseEntity<CategoriaDTO> findById(@PathVariable("id") long id);
}
