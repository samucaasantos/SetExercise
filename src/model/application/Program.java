package model.application;

import model.entities.User;

import java.util.HashSet;
import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Set;

public class Program {
    public static void main(String[] args) {
        Set<User> a = new HashSet<>();
        Set<User> b = new HashSet<>();
        Set<User> c = new HashSet<>();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("How many students for course A? ");
            int n;
            n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {
                Integer studentCode = sc.nextInt();
                User student = new User(studentCode);
                a.add(student);
            }

            System.out.print("How many students for course B? ");
            n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {
                Integer studentCode = sc.nextInt();
                User student = new User(studentCode);
                b.add(student);
            }

            System.out.print("How many students for course C? ");
            n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {
                Integer studentCode = sc.nextInt();
                User student = new User(studentCode);
                c.add(student);
            }

            Set<User> students = new HashSet<>(a);
            students.addAll(b);
            students.addAll(c);

            System.out.println("Total students: " + students.size());

        } catch (InputMismatchException e){
            System.out.println("Error: " + e.getMessage());;
        }
        sc.close();

    }
}
