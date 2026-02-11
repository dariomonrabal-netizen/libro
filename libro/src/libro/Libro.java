package libro;

public class Libro {

	public enum Genero {
		ACCION, COMEDIA, DRAMA, TERROR, CIENCIA_FICCION
	}

	String titulo;
	String autor;
	int año;
	int paginas;
	Genero genero;

	public Libro(String titulo, String autor, int año, int paginas, Genero genero) {
		this.titulo = titulo;
		this.autor = autor;
		this.año = año;
		this.paginas = paginas;
		this.genero = genero;
	}
	public Libro() {
		
	}

	// Getters
	public String getTitulo() {
		return titulo;
	}

	public String getAutor() {
		return autor;
	}

	public int getAño() {
		return año;
	}

	public int getPaginas() {
		return paginas;
	}

	public Genero getGenero() {
		return genero;
	}
}
