/*
 * Exercicio de Recursividade, somatória de frações com fatorial
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package view;
import controller.SomatoriaController;
import javax.swing.JOptionPane;

public class Principal {

	public static void main(String[] args) {
		SomatoriaController ctrl = new SomatoriaController();
		
		int n;
		
		// Garantindo que N seja pelo menos 1
		do {
			n = Integer.parseInt(JOptionPane.showInputDialog("Digite o número de termos (N) para a somatória: "));
		} while (n < 1);

		// Chamando o método recursivo (lembrando de guardar em um double)
		double resultado = ctrl.calcularSomatoria(n);
		
		// Exibindo o resultado final
		JOptionPane.showMessageDialog(null, "O resultado da somatória para N = " + n + " é: " + resultado);
	}
}