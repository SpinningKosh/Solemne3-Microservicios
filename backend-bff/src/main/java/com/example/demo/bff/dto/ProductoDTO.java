package com.example.demo.bff.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductoDTO {
	private Long id;
	
	private String nombre;
	
	private String descripcion;
	
	private Double precio;
	
	private Integer stock;
	
	private Integer idCategoria;
}
