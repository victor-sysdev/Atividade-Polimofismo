package sjb;
import sjb.Carroo;
import sjb.Bugatti;
import 
public class Principal {

	public static void main(String[] args) {
		
		Carroo carro = new Carroo();
		carro.acelerar();
		carro.freiar();
		carro.dinheiro();
		carro.getmodelo();
		
		Bugatti carroBu = new Bugatti();
		carroBu.acelerar();
		carroBu.correr();
		carroBu.dinheiro();
		carroBu.freiar();
		
		
	}
	
}
