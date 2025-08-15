package POO2;

public class AtividadeAviao {

	public static void main(String[] args) {
		
		Aviao aviao1 = new Aviao();
		Aviao aviao2 = new Aviao();
		Aviao aviao3 = new Aviao();
		Aviao aviao4 = new Aviao();
		
		
		aviao1.setVelocidadeMaxima("3.540 km/h - ");
		aviao1.setAlcance("5.400 km - ");
		aviao1.setTipo("Reconhecimento estratégico - ");
		aviao1.setTempoVoo("25.900 m // ");
		
		aviao2.setVelocidadeMaxima("7.273 km/h - ");
		aviao2.setAlcance("450 km - ");
		aviao2.setTipo("Avião experimental / hipersônico - ");
		aviao2.setTempoVoo("107.960 m // ");
		
		aviao3.setVelocidadeMaxima("3.430 km/h - ");
		aviao3.setAlcance("1.860 km - ");
		aviao3.setTipo("Caça-interceptador - ");
		aviao3.setTempoVoo("25.000 m // ");
		
		aviao4.setVelocidadeMaxima("3.370 km/h - ");
		aviao4.setAlcance("290 km - ");
		aviao4.setTipo(" Avião experimental / pesquisa - ");
		aviao4.setTempoVoo("24.400 m.");
		
		

		System.out.print(aviao1.getVelocidadeMaxima());
		System.out.print(aviao1.getAlcance());
		System.out.print(aviao1.getTipo());
		System.out.print(aviao1.getTempoVoo());
		
		System.out.print(aviao2.getVelocidadeMaxima());
		System.out.print(aviao2.getAlcance());
		System.out.print(aviao2.getTipo());
		System.out.print(aviao2.getTempoVoo());
		
		System.out.print(aviao3.getVelocidadeMaxima());
		System.out.print(aviao3.getAlcance());
		System.out.print(aviao3.getTipo());
		System.out.print(aviao3.getTempoVoo());
		
		System.out.print(aviao4.getVelocidadeMaxima());
		System.out.print(aviao4.getAlcance());
		System.out.print(aviao4.getTipo());
		System.out.print(aviao4.getTempoVoo());
		
		

		
		
		
		
	}
}
