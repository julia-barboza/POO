package POO2;

public class AtividadeDiagrama {

	public static void main(String[] args) {

		Diagrama pessoa1 = new Diagrama();
		Diagrama pessoa2 = new Diagrama();
		Diagrama pessoa3 = new Diagrama();
		Diagrama pessoa4 = new Diagrama();

		pessoa1.setId(555);
		pessoa1.setCpf(" 111.222.333-44 ");
		pessoa1.setNome("Jensen Ackles ");
		pessoa1.setTelefone(" (01)555-1234 ");
		pessoa1.setRg("12.345.678-9 // ");

		pessoa2.setId(556);
		pessoa2.setCpf(" 222.333.444-55 ");
		pessoa2.setNome("Misha Collins ");
		pessoa2.setTelefone(" (01)555-5678 ");
		pessoa2.setRg("23.456.789-0 // ");

		pessoa3.setId(557);
		pessoa3.setCpf(" 333.444.555-66 ");
		pessoa3.setNome("Jared Padalecki ");
		pessoa3.setTelefone(" (01)555-9012 ");
		pessoa3.setRg("34.567.890-1 ");

		pessoa4.setId(558);
		pessoa4.setCpf(" 444.555.666-77 ");
		pessoa4.setNome("Alexander Calvert ");
		pessoa4.setTelefone(" (01)555-3456 ");
		pessoa4.setRg("45.678.901-2 // ");

		System.out.print(pessoa1.getNome());
		System.out.print(pessoa1.getCpf());
		System.out.print(pessoa1.getId());
		System.out.print(pessoa1.getTelefone());
		System.out.print(pessoa1.getRg());
		
		System.out.print(pessoa2.getNome());
		System.out.print(pessoa2.getCpf());
		System.out.print(pessoa2.getId());
		System.out.print(pessoa2.getTelefone());
		System.out.print(pessoa2.getRg());

		System.out.print(pessoa3.getNome());
		System.out.print(pessoa3.getCpf());
		System.out.print(pessoa3.getId());
		System.out.print(pessoa3.getTelefone());
		System.out.print(pessoa3.getRg());

		System.out.print(pessoa4.getNome());
		System.out.print(pessoa4.getCpf());
		System.out.print(pessoa4.getId());
		System.out.print(pessoa4.getTelefone());
		System.out.print(pessoa4.getRg());
	}
}
