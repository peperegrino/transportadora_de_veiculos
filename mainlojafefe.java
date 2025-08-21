package lojasFefe;

import java.util.Scanner;

public class mainlojafefe {

	public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
		Carro cr = new Carro("honda", 100.00, 80);
		Onibus ob = new Onibus("mercedes", 100.00, 60, 4);
		bicicleta bk = new bicicleta("caloi", 100.00, 20);
		
    cr.calcularTempo(100);
	ob.calcularTempo(100);
	bk.calcularTempo(100);
	}

}
