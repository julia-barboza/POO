package POO2;

public class AtividadeCarro {

	public static void main(String[] args) {

		Carro carro1 = new Carro();
		Carro carro2 = new Carro();
		Carro carro3 = new Carro();
		Carro carro4 = new Carro();

		carro1.setMarca("Mitsubishi");
		carro1.setModelo("Lancer Evolution X");
		carro1.setAno(2015);
		carro1.setCor("Amarelo");

		carro2.setMarca("Chevrolet");
		carro2.setModelo("Impala");
		carro2.setAno(1967);
		carro2.setCor("Preto");

		carro3.setMarca("Ford");
		carro3.setModelo("Mustang Fastback");
		carro3.setAno(1969);
		carro3.setCor("Branco");

		carro4.setMarca("Ford");
		carro4.setModelo("Super De Luxe");
		carro4.setAno(1947);
		carro4.setCor("Amarelo");

		System.out.print(carro1.getMarca());
		System.out.print(carro1.getModelo());
		System.out.print(carro1.getAno());
		System.out.print(carro1.getCor());

		System.out.print(carro2.getMarca());
		System.out.print(carro2.getModelo());
		System.out.print(carro2.getAno());
		System.out.print(carro2.getCor());

		System.out.print(carro3.getMarca());
		System.out.print(carro3.getModelo());
		System.out.print(carro3.getAno());
		System.out.print(carro3.getCor());

		System.out.print(carro4.getMarca());
		System.out.print(carro4.getModelo());
		System.out.print(carro4.getAno());
		System.out.print(carro4.getCor());

	}
}
