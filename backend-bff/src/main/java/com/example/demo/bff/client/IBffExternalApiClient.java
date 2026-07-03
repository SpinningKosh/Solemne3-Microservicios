package com.example.demo.bff.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "rickandmorty-client", url = "https://rickandmortyapi.com")
public interface IBffExternalApiClient {

	@GetMapping("/api/character")
	String getPersonajes();

	@GetMapping("/api/character/{id}")
	String getPersonaje(@PathVariable("id") String id);

	@GetMapping("/api/episode/{id}")
	String getEpisodio(@PathVariable("id") String id);
}
