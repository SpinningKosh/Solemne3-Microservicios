package com.example.demo.interfaces;

import java.util.List;

import org.springframework.http.ResponseEntity;

import com.example.demo.dto.CategoriaDTO;

public interface ICategoriaService {
	ResponseEntity<List<CategoriaDTO>> findAll() throws Exception;
	ResponseEntity<CategoriaDTO> findById(Long id) throws Exception;
	ResponseEntity<CategoriaDTO> create(CategoriaDTO categoria) throws Exception;
	ResponseEntity<CategoriaDTO> update(Long id, CategoriaDTO categoria) throws Exception;
	ResponseEntity<CategoriaDTO> deleteById(long id) throws Exception;
}
