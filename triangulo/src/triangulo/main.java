package triangulo;

public class main {

    public static void main(String[] args) {
        TrianguloRetangulo t = new TrianguloRetangulo(3, 4);

        System.out.println("Hipotenusa: " + t.calculaHipotenusa());
        System.out.println("Area: " + t.calculaArea());
    }

}
