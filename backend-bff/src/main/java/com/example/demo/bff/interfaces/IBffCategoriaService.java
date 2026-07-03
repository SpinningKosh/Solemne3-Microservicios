package com.example.demo.bff.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.bff.dto.CategoriaDTO;

public interface IBffCategoriaService {
	ResponseEntity<List<CategoriaDTO>> findAll() throws Exception;
	ResponseEntity<CategoriaDTO> findById(long id) throws Exception;
	ResponseEntity<CategoriaDTO> create(CategoriaDTO categoriaDTO) throws Exception;
	ResponseEntity<CategoriaDTO> update(long id, CategoriaDTO categoriaDTO) throws Exception;
	ResponseEntity<CategoriaDTO> deleteById(long id) throws Exception;
}
