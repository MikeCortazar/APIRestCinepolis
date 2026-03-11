package com.mx.APIRestCinepolis.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.mx.APIRestCinepolis.dao.PeliculasDao;
import com.mx.APIRestCinepolis.model.Peliculas;
@Service
public class PeliculasServImp implements PeliculasServicio {
	
	@Autowired
	PeliculasDao peliculasDao;
	
	@Transactional(readOnly =true)
	@Override
	public List<Peliculas> mostrar() {
		// TODO Auto-generated method stub
		List<Peliculas> obtenerRegistros = peliculasDao.findAll();
		System.out.println("Hola mundo");
		return obtenerRegistros;
	}
	
	@Transactional
	@Override
	public boolean guardar(Peliculas pelicula) {
		boolean flag = false;
		for(Peliculas p : mostrar()) {
			if(p.getNombre().equalsIgnoreCase(pelicula.getNombre())) {
				flag = true;
				break;
			}
			
		}
		//Agregar registros a la tabla
		if(!flag)
			peliculasDao.save(pelicula);
		return flag;
		
	}

	@Transactional(readOnly = true)
	@Override
	public Peliculas buscar(Integer idPelicula) {
		Peliculas peliculaEnc = peliculasDao.findById(idPelicula).orElse(null);
		return peliculaEnc;
	}
	@Transactional
	@Override
	public boolean editar(Peliculas pelicula) {
		// TODO Auto-generated method stub
		if(buscar(pelicula.getIdPelicula())!=null) {
			peliculasDao.save(pelicula);
			return true;
		}else
		return false;
	
	}
	@Transactional
	@Override
	public boolean eliminar(Integer idPelicula) {
		if(buscar(idPelicula)!=null) {
			peliculasDao.deleteById(idPelicula);
			return true;
		}else
		return false;
	}
	
	

}
