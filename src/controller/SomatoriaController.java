/*
 * Exercicio de Recursividade, somatória de frações com fatorial
 * versao 1.0
 * 28/02/2026
 * Por Henrique Foganholi de Oliveira
 */

package controller;

public class SomatoriaController {

	public SomatoriaController() {
		super();
	}

	// Método principal que a View vai chamar
	public double calcularSomatoria(int n) {
		// Condição de parada: O primeiro termo da série é 1 (que é a mesma coisa que 1 / 1!)
		if (n == 1) {
			return 1.0; 
		} 
		// Passo recursivo: 1 dividido pelo fatorial de 'n', somado ao resultado da função para 'n - 1'
		else {
			return (1.0 / calcularFatorial(n)) + calcularSomatoria(n - 1);
		}
	}

	// Método auxiliar recursivo para calcular o fatorial (que fica no divisor)
	// Retornamos double aqui também para evitar problemas de limite de tamanho do int (overflow)
	private double calcularFatorial(int n) {
		if (n <= 1) {
			return 1.0;
		} else {
			return n * calcularFatorial(n - 1);
		}
	}
}