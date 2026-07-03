package com.example.demo.bff.service;

import com.example.demo.bff.client.IBffMicroServicio1Client;
import com.example.demo.bff.dto.CategoriaDTO;
import com.example.demo.bff.interfaces.IBffCategoriaService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BffCategoriaServiceImpl implements IBffCategoriaService {

	private Logger logger = LoggerFactory.getLogger(BffCategoriaServiceImpl.class);

	@Autowired
	private IBffMicroServicio1Client microServicio1Client;

	@Override
	public ResponseEntity<List<CategoriaDTO>> findAll() throws Exception {
		logger.info("BFF CategoriaServiceImpl findAll()");
		try {
			ResponseEntity<List<CategoriaDTO>> categoriaDTOListResponse = microServicio1Client.findAll();
			if (categoriaDTOListResponse.getStatusCode() == HttpStatus.OK) {
				return categoriaDTOListResponse;
			} else {
				String error = "HttpStatus=" + categoriaDTOListResponse.getStatusCode() + " " + "microServicio1Client.findAll";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> findById(long id) throws Exception {
		logger.info("BFF CategoriaServiceImpl findById()");
		try {
			ResponseEntity<CategoriaDTO> response = microServicio1Client.findById(id);
			if (response.getStatusCode() == HttpStatus.OK || response.getStatusCode() == HttpStatus.NO_CONTENT) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio1Client.findById";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> create(CategoriaDTO categoriaDTO) throws Exception {
		logger.info("BFF CategoriaServiceImpl create()");
		try {
			ResponseEntity<CategoriaDTO> response = microServicio1Client.create(categoriaDTO);
			if (response.getStatusCode() == HttpStatus.CREATED) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio1Client.create";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<CategoriaDTO> update(long id, CategoriaDTO categoriaDTO) throws Exception {
		logger.info("BFF CategoriaServiceImpl update()");
		try {
			ResponseEntity<CategoriaDTO> response = microServicio1Client.update(id, categoriaDTO);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio1Client.update";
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
		logger.info("BFF CategoriaServiceImpl deleteById()");
		try {
			ResponseEntity<CategoriaDTO> response = microServicio1Client.deleteById(id);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio1Client.deleteById";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}
}
