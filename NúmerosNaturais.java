package EstruturaRepetição;

public class NúmerosNaturais {
	public static void main(String[] args) {
		int soma = 0;

		for (int i = 0; i <= 100; i++) {
			soma += i;
			System.out.println("A soma dos números naturais é: " + soma);
		}
	}
}