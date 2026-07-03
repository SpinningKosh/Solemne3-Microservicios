package com.example.demo.bff.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

import com.example.demo.bff.dto.ProductoDTO;

public interface IBffProductoService {

	ResponseEntity<List<ProductoDTO>> findAll() throws Exception;
	ResponseEntity<ProductoDTO> findById(long id) throws Exception;
	ResponseEntity<ProductoDTO> create(@RequestBody ProductoDTO productoDTO) throws Exception;
	ResponseEntity<ProductoDTO> update(long id, ProductoDTO productoDTO) throws Exception;
	ResponseEntity<ProductoDTO> deleteById(long id) throws Exception;
}
