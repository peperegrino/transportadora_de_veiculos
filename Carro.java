package lojasFefe

public class Carro extends Veiculo {

		
	public Carro(String modelo, Double distancia, int velocidade) {
		super(modelo, distancia, velocidade);
	}



	}



	@Override
	public void calcularTempo(double distancia) 
	resto = (int) (tempo%60);
	vMedia = (int) tempo/60;
	vMedia = (distancia / velocidade);
		System.out.println("o tempo em horas é" + vMedia + "horas e " +restos+ "minutos");
	}

}
