package com.persona.controller;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;

import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import com.persona.modelo.Persona;

@SpringBootTest
@AutoConfigureMockMvc
public class PersonaControllerPruebasIntegracionTest {

	@Autowired
	private MockMvc mockMvc;
	
	@BeforeEach
	public void setup() {
		/*
		 * CARGAR BD, LIMPIAR BD, CREAR UNA BD DE PRUEBA, 
		 * CONFIURACIÓN INICIAL ANTES DE CADA PRUEBA.
		 */
	}
	
	@Test
	public void testListarPersonas() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/listar"))
		//ENVÍA ESTAADO 200 OK
		.andExpect(status().isOk())
		//ASEGURAR QUE LA RESPUESTA SEA UN ARREGLO DE PERSONAS
		.andExpect(MockMvcResultMatchers.jsonPath("$").isArray())
		//ASEGURAR QUE LA RESPUESTA NO ESTE VACÍA.
		.andExpect(MockMvcResultMatchers.jsonPath("$").isNotEmpty());		
	}
	
	@Test
	public void testAgregarPersona() throws Exception{
		Persona persona = new Persona();
		persona.setNombre("KARLA");
		persona.setTelefono("222-2222222");
				
		mockMvc.perform(MockMvcRequestBuilders.post("/personas")
			.contentType("application/json")
			.content("{\"nombre\":\"KARLA\",\"telefono\":\"222-2222222\"}"))
		.andExpect(status().isCreated())
		.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("KARLA"))
.andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("222-2222222"));
	}
	
	@Test
	public void testGetPersonaById() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.get("/personas/2"))
		.andExpect(status().isOk())
		.andExpect(MockMvcResultMatchers.jsonPath("$.id").value(2));
	}
	
	@Test
	public void testModificarPersona() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders
				.put("/personas/2")
				.contentType("application/json")
	.content("{\"nombre\":\"KARLA\",\"telefono\":\"333-2222222\"}"))
	.andExpect(status().isCreated())
	.andExpect(MockMvcResultMatchers.jsonPath("$.nombre").value("KARLA"))
    .andExpect(MockMvcResultMatchers.jsonPath("$.telefono").value("333-2222222"));
	}
	
	@Test
	public void testEliminarPersona() throws Exception{
		mockMvc.perform(MockMvcRequestBuilders.delete("/personas/2"))
		.andExpect(status().isOk());
	}
	
}












