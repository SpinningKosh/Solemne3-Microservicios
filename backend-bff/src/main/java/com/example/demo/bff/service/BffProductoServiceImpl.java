package com.example.demo.bff.service;

import com.example.demo.bff.client.IBffMicroServicio2Client;
import com.example.demo.bff.dto.ProductoDTO;
import com.example.demo.bff.interfaces.IBffProductoService;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class BffProductoServiceImpl implements IBffProductoService {

	private Logger logger = LoggerFactory.getLogger(BffProductoServiceImpl.class);

	@Autowired
	private IBffMicroServicio2Client microServicio2Client;

	@Override
	public ResponseEntity<List<ProductoDTO>> findAll() throws Exception {
		logger.info("BFF ProductoServiceImpl findAll()");
		try {
			ResponseEntity<List<ProductoDTO>> productoDTOListResponse = microServicio2Client.findAll();
			if (productoDTOListResponse.getStatusCode() == HttpStatus.OK) {
				return productoDTOListResponse;
			} else {
				String error = "HttpStatus=" + productoDTOListResponse.getStatusCode() + " " + "microServicio2Client.findAll";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> create(@RequestBody ProductoDTO productoDTO) throws Exception {
		logger.info("BFF ProductoServiceImpl create");
		ResponseEntity<ProductoDTO> productoDTOSavedResponse;
		try {
			productoDTOSavedResponse = microServicio2Client.create(productoDTO);
			if (productoDTOSavedResponse.getStatusCode() == HttpStatus.CREATED) {
				return productoDTOSavedResponse;
			} else {
				String error = "HttpStatus=" + productoDTOSavedResponse.getStatusCode() + " " + "microServicio2Client.create";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> findById(long id) throws Exception {
		logger.info("BFF ProductoServiceImpl findById()");
		try {
			ResponseEntity<ProductoDTO> response = microServicio2Client.findById(id);
			if (response.getStatusCode() == HttpStatus.OK || response.getStatusCode() == HttpStatus.NO_CONTENT) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio2Client.findById";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}

	@Override
	public ResponseEntity<ProductoDTO> update(long id, ProductoDTO productoDTO) throws Exception {
		logger.info("BFF ProductoServiceImpl update()");
		try {
			ResponseEntity<ProductoDTO> response = microServicio2Client.update(id, productoDTO);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio2Client.update";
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
		logger.info("BFF ProductoServiceImpl deleteById()");
		try {
			ResponseEntity<ProductoDTO> response = microServicio2Client.deleteById(id);
			if (response.getStatusCode() == HttpStatus.OK) {
				return response;
			} else {
				String error = "HttpStatus=" + response.getStatusCode() + " " + "microServicio2Client.deleteById";
				logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + error);
				throw new Exception(error);
			}
		} catch (Exception e) {
			logger.error(new Object() {}.getClass().getEnclosingMethod().getName() + " " + e.getMessage());
			throw new Exception(e.getMessage());
		}
	}
}
