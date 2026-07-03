package com.example.demo.interfaces;

import java.util.List;

import org.mapstruct.Mapper;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.entity.ProductoEntity;

@Mapper(componentModel = "spring")
public interface IProductoMapper {
	ProductoDTO entity2DTO(ProductoEntity productoEntity);
	
	ProductoEntity dTO2Entity(ProductoDTO productoDTO);
	
	List<ProductoDTO> toListDTO(Iterable<ProductoEntity> iterable);
}
