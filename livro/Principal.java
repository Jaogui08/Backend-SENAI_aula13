package backend.aula13.livro;

public class Principal {

	public static void main(String[] args) {
		Livro livro = new Livro("Percy Jackson", "Rick Riordan");
		
		System.out.println("Livro: " + livro.getTitulo() + "\nAutor: " + livro.getAutor());

	}

}
