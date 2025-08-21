package lojasFefe;

public class Onibus extends Veiculo {

	protected int num_paradas;

	public Onibus(String modelo, Double distancia, int velocidade, int num_paradas) {
		super(modelo, distancia, velocidade);
		this.num_paradas = num_paradas;
	}

	
	@Override
	public void calcularTempo(double distancia) {
		num_paradas = 4;
		vMedia = (num_paradas * 0.25 ) + (distancia / velocidade);
		System.out.println("o tempo em hrs é: " + vMedia);
	}

}
