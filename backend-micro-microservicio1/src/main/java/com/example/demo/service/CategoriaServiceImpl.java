package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.demo.dto.CategoriaDTO;
import com.example.demo.entity.CategoriaEntity;
import com.example.demo.interfaces.ICategoriaMapper;
import com.example.demo.interfaces.ICategoriaService;
import com.example.demo.repository.ICategoriaRepository;

@Service
public class CategoriaServiceImpl implements ICategoriaService {

	private Logger logger = LoggerFactory.getLogger(CategoriaServiceImpl.class);

	@Autowired
	private ICategoriaRepository categoriaRepository;

	@Autowired
	private ICategoriaMapper categoriaMapper;

	@Override
	public ResponseEntity<List<CategoriaDTO>> findAll() throws Exception {
		logger.info("Micro1 CategoriaServiceImpl findAll");
		List<CategoriaEntity> categoriaEntityList;
		List<CategoriaDTO> categoriaDTOList = null;
		try {
			categoriaEntityList = categoriaRepository.findAll();
			categoriaDTOList = categoriaMapper.toListDTO(categoriaEntityList);
			return ResponseEntity.status(HttpStatus.OK).body(categoriaDTOList);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> findById(Long id) throws Exception {
		logger.info("Micro1 CategoriaServiceImpl findById");
		Optional<CategoriaEntity> optionalCategoriaEntity;
		CategoriaEntity categoriaEntity;
		CategoriaDTO categoriaDTO = null;
		try {
			optionalCategoriaEntity = categoriaRepository.findById(id);
			categoriaEntity = optionalCategoriaEntity.orElse(null);
			if (categoriaEntity != null) {
				categoriaDTO = categoriaMapper.entity2DTO(categoriaEntity);
				return ResponseEntity.status(HttpStatus.OK).body(categoriaDTO);
			} else {
				return ResponseEntity.status(HttpStatus.NO_CONTENT).body(null);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> create(CategoriaDTO categoria) throws Exception {
		logger.info("Micro1 CategoriaServiceImpl create");
		CategoriaEntity categoriaEntity2Save;
		CategoriaEntity categoriaEntitySaved;
		CategoriaDTO categoriaDTOSaved = null;
		try {
			categoriaEntity2Save = categoriaMapper.dTO2Entity(categoria);
			categoriaEntitySaved = categoriaRepository.save(categoriaEntity2Save);
			categoriaDTOSaved = categoriaMapper.entity2DTO(categoriaEntitySaved);
			return ResponseEntity.status(HttpStatus.CREATED).body(categoriaDTOSaved);
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> update(Long id, CategoriaDTO categoria) throws Exception {
		logger.info("Micro1 CategoriaServiceImpl update");
		Optional<CategoriaEntity> optionalCategoriaEntity;
		CategoriaEntity categoriaEntity;
		CategoriaEntity categoriaEntity2Save;
		CategoriaEntity categoriaEntitySaved;
		CategoriaDTO categoriaDTOSaved;
		try {
			optionalCategoriaEntity = categoriaRepository.findById(id);
			categoriaEntity = optionalCategoriaEntity.orElse(null);
			if (categoriaEntity != null) {
				categoriaEntity2Save = categoriaMapper.dTO2Entity(categoria);
				categoriaEntity2Save.setId(id);
				categoriaEntitySaved = categoriaRepository.save(categoriaEntity2Save);
				categoriaDTOSaved = categoriaMapper.entity2DTO(categoriaEntitySaved);
				return ResponseEntity.status(HttpStatus.OK).body(categoriaDTOSaved);
			} else {
				String error = "categoriaRepository.findById id=" + id + " no encontrado";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> deleteById(long id) throws Exception {
		logger.info("Micro1 CategoriaServiceImpl deleteById");
		Optional<CategoriaEntity> optionalCategoriaEntity;
		CategoriaEntity categoriaEntity;
		CategoriaDTO categoriaDeleted;
		try {
			optionalCategoriaEntity = categoriaRepository.findById(id);
			categoriaEntity = optionalCategoriaEntity.orElse(null);
			if (categoriaEntity != null) {
				categoriaRepository.deleteById(id);
				categoriaDeleted = categoriaMapper.entity2DTO(categoriaEntity);
				return ResponseEntity.status(HttpStatus.OK).body(categoriaDeleted);
			} else {
				String error = "categoriaRepository.findById id=" + id + " no encontrado";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}
}
