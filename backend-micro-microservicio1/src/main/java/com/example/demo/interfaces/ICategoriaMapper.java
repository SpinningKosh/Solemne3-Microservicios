package com.example.demo.interfaces;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.demo.dto.CategoriaDTO;
import com.example.demo.entity.CategoriaEntity;

@Mapper(componentModel = "spring")
public interface ICategoriaMapper {
	CategoriaDTO entity2DTO(CategoriaEntity categoriaEntity);

	CategoriaEntity dTO2Entity(CategoriaDTO categoriaDTO);

	List<CategoriaDTO> toListDTO(Iterable<CategoriaEntity> iterable);
}
