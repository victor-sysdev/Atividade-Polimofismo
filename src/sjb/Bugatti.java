package sjb;
import sjb.Carroo;

public class Bugatti extends Carroo {
	
	public void freiar() {
		
		System.out.println("ele não freia");
		
	}
	
	public void correr() {
		
		System.out.println("Muito rapido");
		
		
	}
	
	@Override
	public void dinheiro() {
		
		System.out.println("Voce não pode ter esse carro");
		
	}
	
	public void marca() {
		
		System.out.println("Bugatti");
		
	}
	
}
