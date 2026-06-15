package ar.com.unpaz.repositoryImpl;

import java.util.List;

import ar.com.unpaz.model.PeliculaEstreno;
import ar.com.unpaz.repository.GestionPeliculasRepo;

public class GestionPeliculasRepoImpl implements GestionPeliculasRepo{

	@Override
	public void agregarPelicula(List<PeliculaEstreno> peli, PeliculaEstreno pelicula) {
		peli.add(pelicula);
		System.out.println("Pelicula Agregada");
		
	}

	@Override
	public void buscarPelicula(List<PeliculaEstreno> peli, String codigo) {
		boolean encontrado = false;
		for(PeliculaEstreno p : peli) {
			if(p.getCodigo().equals(codigo)) {
				System.out.println(p);
				encontrado = true;
				break;
			}
			
		}
		if(!encontrado) {
			System.out.println("Noy hay peliculas disponibles");
		}  
		
	}

	@Override
	public boolean eliminarPelicula(List<PeliculaEstreno> peli, String codigo) {
		// TODO Auto-generated method stub
		return false;
	}

	@Override
	public List<PeliculaEstreno> listarPeliculas() {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void alquilar(List<PeliculaEstreno> peli, String codigo, int monto) {
		// TODO Auto-generated method stub
		
	}



}
