package imc;
import java.math.*;
import java.util.Calendar;


public  class Pessoa {
	protected char nome;
	protected char sobrenome;
	protected int idade;
	protected double altura;
	protected double peso;
	protected double imc;
	protected abstract Data dataNascimento(int dia, int mes, int ano);
	
	
	public Pessoa(String nome2, String sobrenome2, double altura2, int peso2, int dia, int mes, int ano) {
		this.nome = nome2;
		this.sobrenome = sobrenome2;
		this.altura = altura2;
		this.peso = peso2;
		this.imc = calcularIMC();
		this.dataNascimento(dia, mes, ano);
		this.idade = calculaIdade(this.dataNascimento(dia, mes, ano));
}
	
	public int calculaIdade(Data data) {

	    Calendar hoje = Calendar.getInstance();
	    Calendar nascimento = Calendar.getInstance();

	    nascimento.set(data.getAno(), data.getMes() - 1, data.getDia());

	    int idade = hoje.get(Calendar.YEAR) - nascimento.get(Calendar.YEAR);

	    int mesHoje = hoje.get(Calendar.MONTH);
	    int diaHoje = hoje.get(Calendar.DAY_OF_MONTH);

	    int mesNascimento = nascimento.get(Calendar.MONTH);
	    int diaNascimento = nascimento.get(Calendar.DAY_OF_MONTH);

	    if (mesHoje < mesNascimento || 
	       (mesHoje == mesNascimento && diaHoje < diaNascimento)) {
	        idade--;
	    }

	    return idade;
	}

	public double calcularIMC() {
		double peso = getPeso();
		double altura = getAltura();
		
		return peso/Math.pow(altura, 2);
	}
	
	public String informaObesidade() {

	    if (imc < 18.5) {
	        return "Abaixo do peso";
	    }
	    else if (imc < 25) {
	        return "Peso normal";
	    }
	    else if (imc < 30) {
	        return "Sobrepeso";
	    }
	    else if (imc < 35) {
	        return "Obesidade grau 1";
	    }
	    else if (imc < 40) {
	        return "Obesidade grau 2";
	    }
	    else {
	        return "Obesidade grau 3";
	    }

	}
	
	public char getNome() {
		return nome;
	}
	public void setNome(char nome) {
		this.nome = nome;
	}
	public char getSobrenome() {
		return sobrenome;
	}
	public void setSobrenome(char sobrenome) {
		this.sobrenome = sobrenome;
	}
	public int getIdade() {
		return idade;
	}
	public void setIdade(int idade) {
		this.idade = idade;
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public double getPeso() {
		return peso;
	}
	public void setPeso(double peso) {
		this.peso = peso;
	}
	public double getImc() {
		return imc;
	}
	public void setImc(double imc) {
		this.imc = imc;
	}
}
