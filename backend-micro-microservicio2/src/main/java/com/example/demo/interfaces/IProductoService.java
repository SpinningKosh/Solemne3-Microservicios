package com.example.demo.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.ProductoDTO;

public interface IProductoService {

	ResponseEntity<List<ProductoDTO>> findAll() throws Exception;
	ResponseEntity<ProductoDTO> findById(Long id) throws Exception;
	ResponseEntity<ProductoDTO> create(ProductoDTO producto) throws Exception;
	ResponseEntity<ProductoDTO> update(Long id, ProductoDTO producto) throws Exception;
	ResponseEntity<ProductoDTO> deleteById(long id) throws Exception;
}
