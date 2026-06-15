package ar.com.unpaz.model;

public class PeliculaEstreno extends Pelicula{
	
	double recargoExtra;

	public PeliculaEstreno(String codigo, String titulo, String autor, int stock, double recargoExtra) {
		super(codigo, titulo, autor, stock);
		 this.recargoExtra = recargoExtra;

	}

	public PeliculaEstreno() {
		super();
	
	}

	public double getRecargoExtra() {
		return recargoExtra;
	}

	public void setRecargoExtra(double recargoExtra) {
		this.recargoExtra = recargoExtra;
	}
	
	
	public String toString() {
		return "Codigo: " + codigo + "Titulo: " + titulo + "Autor: " + autor + "Stock: " + stock + "Recargo por estreno: " + recargoExtra;
	}
	

}
