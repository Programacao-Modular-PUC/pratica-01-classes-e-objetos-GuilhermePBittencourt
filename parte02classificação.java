public class Data {

    private int dia;
    private int mes;
    private int ano;

    public Data(int dia, int mes, int ano) {
        this.dia = dia;
        this.mes = mes;
        this.ano = ano;
    }

    public int getDia() {
        return dia;
    }

    public int getMes() {
        return mes;
    }

    public int getAno() {
        return ano;
    }
}

import java.util.Calendar;

public class Pessoa {

    private String nome;
    private String sobrenome;
    private double altura;
    private double peso;
    private double imc;
    private Data dataNascimento;

    public Pessoa(String nome, String sobrenome, double altura, double peso, Data dataNascimento) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.altura = altura;
        this.peso = peso;
        this.dataNascimento = dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public double getAltura() {
        return altura;
    }

    public double getPeso() {
        return peso;
    }

    public double getImc() {
        return imc;
    }

    public int calculaIdade() {
        Calendar hoje = Calendar.getInstance();

        int anoAtual = hoje.get(Calendar.YEAR);
        int mesAtual = hoje.get(Calendar.MONTH) + 1;
        int diaAtual = hoje.get(Calendar.DAY_OF_MONTH);

        int idade = anoAtual - dataNascimento.getAno();

        if (mesAtual < dataNascimento.getMes() ||
           (mesAtual == dataNascimento.getMes() && diaAtual < dataNascimento.getDia())) {
            idade--;
        }

        return idade;
    }

    public void calculaIMC() {
        imc = peso / (altura * altura);
    }

    public String classificaIMC() {

        if (imc < 18.5)
            return "Abaixo do peso";
        else if (imc < 25)
            return "Peso normal";
        else if (imc < 30)
            return "Sobrepeso";
        else if (imc < 35)
            return "Obesidade grau 1";
        else if (imc < 40)
            return "Obesidade grau 2";
        else
            return "Obesidade grau 3";
    }

    public String nomeReferencia() {
        return sobrenome + ", " + nome.toUpperCase();
    }

    public String nomeCompleto() {
        return nome + " " + sobrenome;
    }
}


import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Pessoa[] pessoas = new Pessoa[10];
        int contador = 0;

        while (contador < 10) {

            System.out.println("Cadastro " + (contador + 1) + ":");

            System.out.print("Nome: ");
            String nome = sc.nextLine();

            System.out.print("Sobrenome: ");
            String sobrenome = sc.nextLine();

            System.out.print("Dia de nascimento: ");
            int dia = sc.nextInt();

            System.out.print("Mes de nascimento: ");
            int mes = sc.nextInt();

            System.out.print("Ano de nascimento: ");
            int ano = sc.nextInt();

            System.out.print("Peso: ");
            double peso = sc.nextDouble();

            System.out.print("Altura: ");
            double altura = sc.nextDouble();
            sc.nextLine();

            if (contador > 0) {
                Pessoa anterior = pessoas[contador - 1];
                if (anterior.getNome().equalsIgnoreCase(nome) &&
                    anterior.getSobrenome().equalsIgnoreCase(sobrenome)) {
                    break;
                }
            }

            Data data = new Data(dia, mes, ano);
            Pessoa p = new Pessoa(nome, sobrenome, altura, peso, data);

            p.calculaIMC();

            pessoas[contador] = p;
            contador++;
        }

        System.out.println();

        for (int i = 0; i < contador; i++) {

            Pessoa p = pessoas[i];

            System.out.println("Cadastro " + (i + 1) + ":");
            System.out.println("Nome completo: " + p.nomeCompleto());
            System.out.println("Nome de referencia: " + p.nomeReferencia());
            System.out.println("Idade: " + p.calculaIdade());
            System.out.println("Peso: " + p.getPeso());
            System.out.println("Altura: " + p.getAltura());
            System.out.printf("IMC: %.2f\n", p.getImc());
            System.out.println("Classificacao: " + p.classificaIMC());
            System.out.println();
        }

        sc.close();
    }
}