public class TrianguloRetangulo {

    double h;
    double c1;
    double c2;

    public TrianguloRetangulo(double c1, double c2) {
        this.c1 = c1;
        this.c2 = c2;
    }

    public double CalculaHipotenusa() {
        h = Math.sqrt((c1 * c1) + (c2 * c2));
        return h;
    }

    public double CalculaArea() {
        double area = (c1 * c2) / 2;
        return area;
    }
}

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor do cateto 1: ");
        double c1 = sc.nextDouble();

        System.out.print("Digite o valor do cateto 2: ");
        double c2 = sc.nextDouble();

        TrianguloRetangulo t = new TrianguloRetangulo(c1, c2);

        double hipotenusa = t.CalculaHipotenusa();
        double area = t.CalculaArea();

        System.out.println("Hipotenusa: " + hipotenusa);
        System.out.println("Área do triângulo: " + area);

        sc.close();
    }
}
