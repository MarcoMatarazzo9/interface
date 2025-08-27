package Interface;

public class Gamer implements Computador{

	public static void main(String[] args) {
	
	}
	@Override
	public void ligar() {
		System.out.println("ligando");
	}
	@Override
	public void reiniciar() {
		System.out.println("reiniciando");
	}
	@Override
	public void desligar() {
		System.out.println("desligando");
	}
	@Override
	public void carregandosite() {
		System.out.println("carregandosistema");
		}

}
