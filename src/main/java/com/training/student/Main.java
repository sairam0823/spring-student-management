package com.training.student;

import java.util.NoSuchElementException;
import java.util.Scanner;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.training.student.config.AppConfig;
import com.training.student.model.Student;
import com.training.student.service.StudentService;

public class Main {
    private static final Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(AppConfig.class)) {

            StudentService service = context.getBean(StudentService.class);

            while (true) {
                System.out.println("\n1.Add  2.List  3.Search  4.Update  5.Delete  0.Exit");
                String choice = ask("Choose: ");
                if (choice.equals("0")) {
                    break;
                }
                try {
                    switch (choice) {
                        case "1":
                            Student added = service.registerStudent(ask("Name: "),
                                    ask("Email: "), ask("Course: "), askNumber("Age: "));
                            System.out.println("Added: " + added);
                            break;
                        case "2":
                            service.displayStudents();
                            break;
                        case "3":
                            System.out.println(service.findStudent(askNumber("Student ID: ")));
                            break;
                        case "4":
                            Student s = service.findStudent(askNumber("Student ID: "));
                            s.setCourse(ask("New course: "));
                            service.updateStudent(s);
                            System.out.println("Updated: " + s);
                            break;
                        case "5":
                            service.deleteStudent(askNumber("Student ID: "));
                            System.out.println("Deleted.");
                            break;
                        default:
                            System.out.println("Choose a number from 0 to 5.");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Please type a whole number.");
                } catch (IllegalArgumentException | NoSuchElementException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            }
        }
    }

    private static String ask(String question) {
        System.out.print(question);
        return input.nextLine().trim();
    }

    private static int askNumber(String question) {
        return Integer.parseInt(ask(question));
    }
}