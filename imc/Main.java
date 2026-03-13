package imc;
import java.util.Scanner;
import java.text.DecimalFormat;

public class Main {

    public static void main(String[] args) {

        Pessoa[] pessoas = new Pessoa[10];
        Scanner sc = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat("0.00");
        
        int total = 0;
        String nomeAnterior = "";
        String sobrenomeAnterior = "";
        
        for (int i = 0; i < 10; i++) {
        	String nome = sc.next();
        	String sobrenome = sc.next();
        	double altura = sc.nextDouble();
        	int peso = sc.nextInt();
        	int dia = sc.nextInt();
        	int mes = sc.nextInt();
        	int ano = sc.nextInt();

        	if (i > 0 && nome.equalsIgnoreCase(nomeAnterior) && sobrenome.equalsIgnoreCase(sobrenomeAnterior)) {
        		break;
        	}

        	pessoas[i] = new Pessoa(nome, sobrenome, altura, peso, dia, mes, ano);
        	total++;
        	
        	nomeAnterior = nome;
        	sobrenomeAnterior = sobrenome;
        }
        
        for (int i = 0; i < total; i++) {
        	Pessoa p = pessoas[i];
        	System.out.println("Cadastro " + (i + 1) + ":");
        	System.out.println("Nome completo: " + p.getNome() + " " + p.getSobrenome());
        	System.out.println("Nome de referencia: " + p.getSobrenome() + ", " + p.getNome().toUpperCase());
        	System.out.println("Idade: " + p.getIdade());
        	System.out.println("Peso: " + df.format(p.getPeso()));
        	System.out.println("Altura: " + df.format(p.getAltura()));
        	System.out.println("IMC: " + df.format(p.getImc()));
        	System.out.println("Classificacao: " + p.informaObesidade());
        }

    }

}
