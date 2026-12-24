package application;

import entities.Student;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Student student = new Student();

        System.out.println("NOME: ");
        student.name = sc.nextLine();
        student.notaA = sc.nextDouble();
        student.notaB = sc.nextDouble();
        student.notaC = sc.nextDouble();

        System.out.println(student);

        sc.close();
    }
}
