package ar.com.unpaz.repository;

import java.util.List;

import ar.com.unpaz.model.*;

public interface GestionPeliculasRepo {
	
	void agregarPelicula(List<PeliculaEstreno> peli,PeliculaEstreno pelicula);



	boolean eliminarPelicula(List<PeliculaEstreno> peli, String codigo);

	List<PeliculaEstreno> listarPeliculas();
	
	void alquilar(List<PeliculaEstreno> peli, String codigo, int monto);

	void buscarPelicula(List<PeliculaEstreno> peli, String codigo);

}
