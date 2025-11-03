package com.persona.controller;

import static org.mockito.ArgumentMatchers.any;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.Arrays;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.persona.modelo.Persona;
import com.persona.service.IPersonaService;

@WebMvcTest(PersonaController.class)
public class PersonaControllerPruebaUnitariaTest {

	/*
	 * es un marco de pruebas de Spring para probar aplicaciones Spring MVC de forma aislada, simulando peticiones y respuestas HTTP sin necesidad de un servidor en ejecución
	 * 
	 */
	@Autowired
	private MockMvc mockMvc;
	
	@Autowired
	private ObjectMapper objectMapper;

	@Autowired
	private IPersonaService service;
	
	
	@TestConfiguration
	static class TestConfig {
		@Bean
		IPersonaService personaService() {
			return Mockito.mock(IPersonaService.class);// permite crear objetos simulados 
		}
	}
	
	/*        REGLAS PRUEBAS UNITARIAS
	 * 1.- DEBE EXISTIR EL METODO Test ó TestConfig
	 * 2.- TODOS LOS METODOS DEBEN LLEVAR LA ANOTACIÓN @Test
	 * 3.- EL NOMBRE DE TODOS LOS METODOS DEBEN COMENZAR CON LA PALABRA test
	 */

	/*  JUNIT
	 * framework de pruebas unitarias de código abierto para aplicaciones Java
	 */
	@Test
	void testListPersonas() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("KARLA");
		p1.setTelefono("222-2222222");
		
		Persona p2 = new Persona();
		p2.setId(3);
		p2.setNombre("HUGO");
		p2.setTelefono("3333-2222222");
		
		Mockito.when(service.listPersonas())
		.thenReturn(Arrays.asList(p1,p2));
		
		mockMvc.perform(get("/personas/listar"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$[0].nombre").value("KARLA"))
		.andExpect(jsonPath("$[0].telefono").value("222-2222222"))
		.andExpect(jsonPath("$[1].nombre").value("HUGO"))
		.andExpect(jsonPath("$[1].telefono").value("3333-2222222"));
	}
	
	@Test
	void testAgregarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("KARLA");
		p1.setTelefono("222-2222222");
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(post("/personas")
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(p1)))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.nombre").value("KARLA"))
		.andExpect(jsonPath("$.telefono").value("222-2222222"));
	}
	
	@Test
	void testGetPersonaById() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("KARLA");
		p1.setTelefono("222-2222222");
		
		Mockito.when(service.getPersonasById(2)).thenReturn(Optional.of(p1));

		mockMvc.perform(get("/personas/2"))
		.andExpect(status().isOk())
		.andExpect(jsonPath("$.nombre").value("KARLA"))
		.andExpect(jsonPath("$.telefono").value("222-2222222"));
	}
	
	@Test
	void testGetPersonaByIdNotFound() throws Exception{
		Mockito.when(service.getPersonasById(22)).thenReturn(Optional.empty());
		
		mockMvc.perform(get("/personas/22"))
		.andExpect(status().isNotFound());
	}
	
	@Test
	void testModificarPersona() throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("KARLA 2");
		p1.setTelefono("333-2222222");
		
		Mockito.when(service.savePersona(any(Persona.class))).thenReturn(p1);
		
		mockMvc.perform(put("/personas/2")
			.contentType(MediaType.APPLICATION_JSON)
			.content(objectMapper.writeValueAsString(p1)))
		.andExpect(status().isCreated())
		.andExpect(jsonPath("$.nombre").value("KARLA 2"))
		.andExpect(jsonPath("$.telefono").value("333-2222222"));
	}
	
	
	
	
	@Test
	void testEliminarPersona()throws Exception{
		Persona p1 = new Persona();
		p1.setId(2);
		p1.setNombre("KARLA 2");
		p1.setTelefono("333-2222222");
		
		Mockito.when(service.getPersonasById(2)).thenReturn(Optional.of(p1));
		
		mockMvc.perform(delete("/personas/2"))
		.andExpect(status().isOk());
	}
	
	@Test
	void testEliminarPersonaNotFound() throws Exception{
		Mockito.when(service.getPersonasById(2)).thenReturn(Optional.empty());

		mockMvc.perform(delete("/personas/2"))
		.andExpect(status().isNotFound());
	}
	
}
















