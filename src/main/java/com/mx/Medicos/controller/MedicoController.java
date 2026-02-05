package com.mx.Medicos.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Medicos.dto.PacienteModel;
import com.mx.Medicos.dto.Respuesta;
import com.mx.Medicos.entidad.Medico;
import com.mx.Medicos.service.MedicoService;

@RestController
@RequestMapping("medicos")
@CrossOrigin
public class MedicoController {
    
	@Autowired
	MedicoService service;
	
	@GetMapping("listar")
	public ResponseEntity<List<Medico>> mostrar(){
		return service.mostrar();
	}
	
	@PostMapping("guardar")
	public Respuesta guardar(@RequestBody Medico medico) {
		return service.guardar(medico);
	}
	
	@PostMapping("editar")
	public Respuesta editar(@RequestBody Medico medico) {
		return service.editar(medico);
	}
	
	@PostMapping("eliminar")
	public Respuesta eliminar(Medico medico) {
		return service.eliminar(medico);
	}
	
	@GetMapping("buscar/{numero}")
	public ResponseEntity<Medico> buscar(@PathVariable("numero")int numero){
		return service.buscar(numero);
	}
	
	@GetMapping("buscarClinica/{numero}")
	public ResponseEntity<List<Medico>> buscarPorClinica(@PathVariable("numero") long numero){
		return service.buscarPorClinica(numero);
	}
	
	@GetMapping("buscarPaciente/{id}")
	public ResponseEntity<List<PacienteModel>> buscarPaciente(@PathVariable("id") int id){
		return service.buscarPacientes(id);
	}
}
