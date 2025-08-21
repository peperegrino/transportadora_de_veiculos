package lojasFefe;

public class Veiculo {
	private String modelo;
	Double distancia;
    int velocidade;
	Double vMedia;
    int resto; 
    
	public Veiculo(String modelo, Double distancia, int velocidade) {
		this.modelo = modelo;
		this.distancia = distancia;
		this.velocidade = velocidade;
	}
	
	public void calcularTempo(double distancia) {
		vMedia = (distancia / velocidade);
	}
}
