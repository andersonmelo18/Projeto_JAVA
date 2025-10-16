package ToString;

import java.util.Scanner;

public class Main {
    @Override
    public String toString() {
        return "Main{}";
    }

    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        Pessoa p = new Pessoa();

        System.out.println("Digite seu nome: ");
        p.setNome(sc.nextLine());
        System.out.println("Seu nome é: " + p.getNome());

        System.out.println("Digite sua idade: ");
        p.setIdade(sc.nextInt());
        System.out.println("Idade: " + p.getIdade());

        System.out.println("Digite sua altura: ");
        p.setAltura(sc.nextDouble());
        System.out.println("Sua altura é: " + p.getAltura());

        System.out.println(p);
    }
}