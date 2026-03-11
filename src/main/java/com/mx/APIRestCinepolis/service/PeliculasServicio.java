package com.mx.APIRestCinepolis.service;

import java.util.List;

import com.mx.APIRestCinepolis.model.Peliculas;

public interface PeliculasServicio {
	
	public List<Peliculas>mostrar();

	public boolean guardar (Peliculas pelicula);
	
	public Peliculas buscar (Integer idPelicula);
	
	public boolean editar(Peliculas pelicula);
	
	public boolean eliminar(Integer idPelicula);
}
