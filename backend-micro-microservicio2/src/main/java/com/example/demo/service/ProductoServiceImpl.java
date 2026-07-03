package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.ProductoDTO;
import com.example.demo.dto.CategoriaDTO;
import com.example.demo.entity.ProductoEntity;
import com.example.demo.interfaces.IProductoMapper;
import com.example.demo.interfaces.IProductoService;
import com.example.demo.repository.IProductoRepository;
import com.example.demo.client.ICategoriaClient;

@Service
public class ProductoServiceImpl implements IProductoService {

	private Logger logger = LoggerFactory.getLogger(ProductoServiceImpl.class);

	@Autowired
	private IProductoRepository productoRepository;

	@Autowired
	private IProductoMapper productoMapper;

	@Autowired
	private ICategoriaClient categoriaClient;

	@Override
	public ResponseEntity<List<ProductoDTO>> findAll() throws Exception {
		logger.info("Micro2 ProductoServiceImpl findAll");
		List<ProductoEntity> productoEntityList;
		List<ProductoDTO> productoDTOList = null;
		try {
			productoEntityList = productoRepository.findAll();
			productoDTOList = productoMapper.toListDTO(productoEntityList);
			return ResponseEntity.status(HttpStatus.OK).body(productoDTOList);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> findById(Long id) throws Exception {
		logger.info("Micro2 ProductoServiceImpl findById");
		Optional<ProductoEntity> optionalProductoEntity;
		ProductoEntity productoEntity;
		ProductoDTO productoDTO = null;
		try {
			optionalProductoEntity = productoRepository.findById(id);
			productoEntity = optionalProductoEntity.orElse(null);
			if (productoEntity != null) {
				productoDTO = productoMapper.entity2DTO(productoEntity);
				return ResponseEntity.status(HttpStatus.OK).body(productoDTO);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> create(ProductoDTO producto) throws Exception {
		logger.info("Micro2 ProductoServiceImpl create");
		ProductoEntity productoEntity2Save;
		ProductoEntity productoEntitySaved;
		ProductoDTO productoDTOSaved = null;
		try {
			if (producto.getIdCategoria() == null) {
				throw new Exception("El código de categoría es obligatorio.");
			}

			ResponseEntity<CategoriaDTO> categoryResponse = null;
			try {
				categoryResponse = categoriaClient.findById(Long.valueOf(producto.getIdCategoria()));
			} catch (Exception feignEx) {
				logger.error("Error al invocar microservicio1 Feign Client: " + feignEx.getMessage());
				throw new Exception("Error al conectar con el microservicio de categorías: " + feignEx.getMessage());
			}

			if (categoryResponse == null || categoryResponse.getStatusCode() != HttpStatus.OK || categoryResponse.getBody() == null) {
				String error = "No se puede crear el producto: la categoría " + producto.getIdCategoria() + " no existe.";
				logger.error(error);
				throw new Exception(error);
			}

			productoEntity2Save = productoMapper.dTO2Entity(producto);
			productoEntitySaved = productoRepository.save(productoEntity2Save);
			productoDTOSaved = productoMapper.entity2DTO(productoEntitySaved);
			return ResponseEntity.status(HttpStatus.CREATED).body(productoDTOSaved);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> update(Long id, ProductoDTO producto) throws Exception {
		logger.info("Micro2 ProductoServiceImpl update");
		Optional<ProductoEntity> optionalProductoEntity;
		ProductoEntity productoEntity;
		ProductoEntity productoEntity2Save;
		ProductoEntity productoEntitySaved;
		ProductoDTO productoDTOSaved;
		try {
			optionalProductoEntity = productoRepository.findById(id);
			productoEntity = optionalProductoEntity.orElse(null);
			if (productoEntity != null) {
				productoEntity2Save = productoMapper.dTO2Entity(producto);
				productoEntity2Save.setId(id);
				productoEntitySaved = productoRepository.save(productoEntity2Save);
				productoDTOSaved = productoMapper.entity2DTO(productoEntitySaved);
				return ResponseEntity.status(HttpStatus.OK).body(productoDTOSaved);
			} else {
				String error = "productoRepository.findById id=" + id + " no encontrado";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> deleteById(long id) throws Exception {
		logger.info("Micro2 ProductoServiceImpl deleteById");
		Optional<ProductoEntity> optionalProductoEntity;
		ProductoEntity productoEntity;
		ProductoDTO productoDeleted;
		try {
			optionalProductoEntity = productoRepository.findById(id);
			productoEntity = optionalProductoEntity.orElse(null);
			if (productoEntity != null) {
				productoRepository.deleteById(id);
				productoDeleted = productoMapper.entity2DTO(productoEntity);
				return ResponseEntity.status(HttpStatus.OK).body(productoDeleted);
			} else {
				String error = "productoRepository.findById id=" + id + " no encontrado";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}
}
