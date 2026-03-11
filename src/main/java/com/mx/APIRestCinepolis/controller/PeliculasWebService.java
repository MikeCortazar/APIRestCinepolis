package com.mx.APIRestCinepolis.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.APIRestCinepolis.model.Peliculas;
import com.mx.APIRestCinepolis.service.PeliculasServImp;



@RestController
@RequestMapping(path="cinepolis/cartelerav1")
@CrossOrigin
public class PeliculasWebService {
	
	@Autowired
	PeliculasServImp peliculasServImp;
	
	//http://localhost:9000/cinepolis/cartelerav1/mostrar
	@GetMapping(path= "mostrar")
	public List<Peliculas> mostrarRegis(){
		System.out.println("Hola mundo");
		return peliculasServImp.mostrar();
	}
	
	//http://localhost:9000/cinepolis/cartelerav1/guardar
	@PostMapping(path ="guardar")
	public ResponseEntity<?> guardar(@RequestBody Peliculas pelicula){
		 try {
			boolean response = peliculasServImp.guardar(pelicula);
			if(response ==true)
				return new ResponseEntity<String>("No se guardo, ya existe esa pelicula",HttpStatus.OK);
			else
				return new ResponseEntity<Peliculas>(pelicula, HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al guardar "+e.getMessage(),HttpStatus.OK);
		}	
		}
	
	@PostMapping(path = "buscar")
	public ResponseEntity<?>  buscar(@RequestBody Peliculas pelicula){
		Peliculas peliculaEncontrada = peliculasServImp.buscar(pelicula.getIdPelicula());
		if(peliculaEncontrada==null)
			return new ResponseEntity<String>("No existe esa pelicula",HttpStatus.OK);
		else 
			return new ResponseEntity<Peliculas>(peliculaEncontrada,HttpStatus.OK);
	}
	
	@PutMapping(path ="editar")
	public ResponseEntity<?> editar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculasServImp.editar(pelicula);
			if(response==false)
			return new ResponseEntity<String>("No se edito no existe esa pelicula",HttpStatus.OK);
			else
			return new ResponseEntity<Peliculas>(pelicula,HttpStatus.CREATED);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al editar "+e.getMessage(),HttpStatus.OK);
		}
		
		
	}
	
	
	@PostMapping(path ="eliminar")
	public ResponseEntity<String>eliminar(@RequestBody Peliculas pelicula){
		try {
			boolean response = peliculasServImp.eliminar(pelicula.getIdPelicula());
			if(response==false)
				return new ResponseEntity<String>("No se elimino, no existe esa pelicula",HttpStatus.OK);
			else
				return new ResponseEntity<String>("Eliminado correctamente",HttpStatus.OK);
		} catch (Exception e) {
			// TODO: handle exception
			return new ResponseEntity<String>("Error al eliminar "+e.getMessage(),HttpStatus.OK);
			}
	}
}
