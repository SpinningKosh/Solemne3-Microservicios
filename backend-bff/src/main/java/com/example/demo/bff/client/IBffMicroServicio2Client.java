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

import com.example.demo.bff.dto.ProductoDTO;

@FeignClient(name = "microservicio2")
public interface IBffMicroServicio2Client {

	String PATH = "/api/microservicio2/Producto";

	@GetMapping(PATH + "/findAll")
	public ResponseEntity<List<ProductoDTO>> findAll();

	@GetMapping(PATH + "/findById/{id}")
	public ResponseEntity<ProductoDTO> findById(@PathVariable("id") long id);

	@PostMapping(PATH + "/create")
	public ResponseEntity<ProductoDTO> create(@RequestBody ProductoDTO productoDTO);

	@PutMapping(PATH + "/update/{id}")
	public ResponseEntity<ProductoDTO> update(@PathVariable("id") long id, @RequestBody ProductoDTO productoDTO);

	@DeleteMapping(PATH + "/delete/{id}")
	public ResponseEntity<ProductoDTO> deleteById(@PathVariable("id") Long id);
}
