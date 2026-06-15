package ar.com.unpaz.repositoryImpl;


import ar.com.unpaz.model.*;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;



public class LeerArchivo {
	public List<Pelicula> lectura(){
		List<Pelicula> lista = new ArrayList<Pelicula>();
		File sFile = new File("pelicula.txt");
		FileReader sFileReader;
		try {
			sFileReader = new FileReader(sFile);
			BufferedReader sBuffer = new BufferedReader(sFileReader);
			String linea;
			while((linea = sBuffer.readLine()) != null){
				String array[] = linea.split(";");
				Pelicula p = new PeliculaEstreno();
				p.setCodigo(array[0]);
				p.setTitulo(array[1]);
				p.setAutor(array[2]);
				p.setStock(Integer.parseInt(array[3]));
				p.setCodigo(array[4]);
				lista.add(p);
			}
			
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		return lista;
		
	}

}
