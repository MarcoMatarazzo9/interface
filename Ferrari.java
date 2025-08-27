package Interface;

public class Ferrari implements Veiculo {

	public static void main(String[] args) {

	}

	@Override
	public void ligar(){
		System.out.println("esta ligado");
	}

	@Override
	public void desligar(){
		System.out.println("esta desligando");
	}

	@Override
	public void manobra(){
		System.out.println("esta manobrando");
	}

	@Override
	public void engatar(){
		System.out.println("esta engatada");
	}

	@Override
	public void acelerar(){
		System.out.println("esta acelerando");
	}

	@Override
	public void freiar(){
		System.out.println("esta freiando");
	}
}