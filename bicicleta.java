package lojasFefe;

public class bicicleta extends Veiculo {
		
	public bicicleta(String modelo, Double distancia, int velocidade) {
		super(modelo, distancia, velocidade);
	}

	
	
	@Override
	public void calcularTempo(double distancia) {
     ;
     vMedia = (distancia / velocidade);
     System.out.println(vMedia);
	}
	
	
}
