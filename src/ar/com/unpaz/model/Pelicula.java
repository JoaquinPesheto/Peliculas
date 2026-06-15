package ar.com.unpaz.model;

public abstract class Pelicula {
	
	String codigo;
	String titulo;
	String autor;
	int stock;
	
	public Pelicula(String codigo, String titulo, String autor, int stock) {
		super();
		this.codigo = codigo;
		this.titulo = titulo;
		this.autor = autor;
		this.stock = stock;
	}
	
	
	public Pelicula() {

	}


	public void alquilar(int monto) {
		if(monto > 0 && stock >= monto) {
			stock -= monto;
		}
		
		
	}
	
	public void devolver(int monto) {
		if(monto > 0 ) {
			stock += monto;
	
		}
		
	}


	public String getCodigo() {
		return codigo;
	}


	public void setCodigo(String codigo) {
		this.codigo = codigo;
	}


	public String getTitulo() {
		return titulo;
	}


	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}


	public String getAutor() {
		return autor;
	}


	public void setAutor(String autor) {
		this.autor = autor;
	}


	public int getStock() {
		return stock;
	}


	public void setStock(int stock) {
		this.stock = stock;
	}
	
	

	
	

}
