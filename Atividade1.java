package POO2;

public class Atividade1 {

	public static void main(String[] args) {

		Atividade pessoa1 = new Atividade();
		Atividade pessoa2 = new Atividade();

		pessoa1.setNome("Robert Pattinson - ");
		pessoa1.setIdade(39);
		pessoa1.setEndereco(" - California, EUA");
		pessoa1.setProfissao(" - Ator");
		pessoa1.setCPF(" - 111.222.333-44. // ");

		pessoa2.setNome("Harry Styles - ");
		pessoa2.setIdade(31);
		pessoa2.setEndereco(" - Londres, Inglaterra");
		pessoa2.setProfissao(" - Cantor");
		pessoa2.setCPF(" - 555.666.777-88.");

		System.out.print(pessoa1.getNome());
		System.out.print(pessoa1.getIdade());
		System.out.print(pessoa1.getEndereco());
		System.out.print(pessoa1.getProfissao());

		System.out.print(pessoa2.getNome());
		System.out.print(pessoa2.getIdade());
		System.out.print(pessoa2.getEndereco());
		System.out.print(pessoa2.getProfissao());

	}

}
