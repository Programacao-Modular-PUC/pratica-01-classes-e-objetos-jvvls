gitpackage imc;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Pessoa[] pessoas = new Pessoa[10];
        Scanner sc = new Scanner(System.in);
        
        for (int i = 0; i < 10; i++) {
        	char nome = sc.next();
        	char sobrenome = sc.next();
        	double altura = sc.nextDouble();
        	int peso = sc.nextInt();
        	int dia = sc.nextInt();
        	int mes = sc.nextInt();
        	int ano = sc.nextInt();

        	pessoas[i] = new Pessoa(nome, sobrenome, altura, peso, dia, mes, ano);
        }

    }

}