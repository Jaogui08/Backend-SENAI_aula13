package backend.aula13.empresa;

public class Principal {

	public static void main(String[] args) {
		Departamento departamento = new Departamento("Dispositivos Móveis");
		
		Empresa empresa = new Empresa("Samsung", departamento);
		
		System.out.println("Empresa: " + empresa.getNome() + "\nDepartamento: " + departamento.getNome());

	}

}
