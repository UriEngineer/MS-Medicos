package com.mx.Medicos.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.mx.Medicos.dao.MedicoDao;
import com.mx.Medicos.dto.PacienteModel;
import com.mx.Medicos.dto.Respuesta;
import com.mx.Medicos.entidad.Medico;

@Service
public class MedicoService {
    private MedicoDao medicoDao;
    private RestTemplate restTemplate;
    
    public MedicoService(MedicoDao medicoDao, RestTemplate restTemplate) {
    	this.medicoDao = medicoDao;
    	this.restTemplate = restTemplate;
    }
    
    public ResponseEntity<List<Medico>> mostrar(){
    	if (medicoDao.findAll().isEmpty()) {
			return ResponseEntity.noContent().build();
		}
    	return ResponseEntity.ok(medicoDao.findAll());   
    }
    
    public Respuesta guardar(Medico medico) {
    	Respuesta rs = new Respuesta();
    	if (medicoDao.existsById(medico.getIdMedico())) {
			rs.setMensaje("El ID del medico ya existe");
			rs.setSuccess(false);
			rs.setObj(medico.getIdMedico());
			return rs;
		}
    	medicoDao.save(medico);
    	rs.setMensaje("El medico ha sido guardado");
    	rs.setSuccess(true);
    	rs.setObj(medico);
    	return rs;
    }
    
    public Respuesta editar(Medico medico) {
    	Respuesta rs = new Respuesta();
    	if (medicoDao.existsById(medico.getIdMedico())) {
			rs.setMensaje("El medico ha sido editado");
			rs.setSuccess(true);
			rs.setObj(medico);
			medicoDao.save(medico);
			return rs;
		}
    	rs.setMensaje("El medico que tratas de editar no existe");
    	rs.setSuccess(false);
    	rs.setObj(medico.getIdMedico());
    	return rs;
    }
    
    public Respuesta eliminar(Medico medico) {
    	Respuesta rs = new Respuesta();
    	if (medicoDao.existsById(medico.getIdMedico())) {
			List<PacienteModel> pacientes = restTemplate.getForObject(// Este es la forma de hacer una peticion a un microservicio cuando se requiera la informacion
			                                "http://localhost:9001/pacientes/buscarPorMedico/"+medico.getIdMedico(), List.class);
			if (pacientes != null) {
				rs.setMensaje("El no se puede eliminar por que tiene pacientes");
				rs.setSuccess(false);
				rs.setObj(pacientes);
				return rs;
			}
			rs.setObj(medicoDao.findById(medico.getIdMedico()));
			rs.setSuccess(true);
			medicoDao.delete(medico);
			rs.setMensaje("El medico ha sido eliminado");
		}
    	rs.setMensaje("El medico que tratas de eliminar no existe");
    	rs.setSuccess(false);
    	rs.setObj(medico.getIdMedico());
    	return rs;
    }
    
    public ResponseEntity<Medico> buscar(int numero){
    	Medico medico = medicoDao.findById(numero).orElse(null);
    	if (medico == null) {
			return ResponseEntity.noContent().build();
		}
    	return ResponseEntity.ok(medico);
    }
    
     public ResponseEntity<List<Medico>> buscarPorClinica(long numero){
    	 List<Medico> medicos = medicoDao.findByNumeroClinica(numero);
    	 if (medicos.isEmpty()) {
			return ResponseEntity.noContent().build();
		}
    	return ResponseEntity.ok(medicos);
     }
     
     public ResponseEntity<List<PacienteModel>> buscarPacientes(int id){
    	 List<PacienteModel> pacientes = restTemplate.getForObject(
    			                         "http://localhost:9001/pacientes/buscarPorMedico/"+id, List.class);
    	 if (pacientes == null) {
			return ResponseEntity.noContent().build();
		}
    	return ResponseEntity.ok(pacientes);
     }
}
