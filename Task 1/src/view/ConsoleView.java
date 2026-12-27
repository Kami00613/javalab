package view;

import entities.Course;
import service.StudyPlanService;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final StudyPlanService studyPlanService;
    private final String studentEmail;
    private final Scanner scanner = new Scanner(System.in);

    public ConsoleView(
            StudyPlanService studyPlanService,
            String studentEmail
    ) {
        this.studyPlanService = studyPlanService;
        this.studentEmail = studentEmail;
    }

    public void run() {
        System.out.println("Учебный центр");

        while (true) {
            System.out.println();
            System.out.println("1. Показать все курсы");
            System.out.println("2. Добавить курс в план");
            System.out.println("3. Показать мой план");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        showCourses();
                        break;

                    case "2":
                        addCourse();
                        break;

                    case "3":
                        showStudyPlan();
                        break;

                    case "0":
                        System.out.println("До свидания!");
                        return;

                    default:
                        System.out.println("Неверная команда");
                }
            } catch (NumberFormatException e) {
                System.out.println("Введите целое число");
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private void showCourses() {
        System.out.println("Доступные курсы:");

        for (Course course : studyPlanService.getAllCourses()) {
            System.out.println(course);
        }
    }

    private void addCourse() {
        showCourses();

        System.out.print("Введите id курса: ");

        int courseId = Integer.parseInt(scanner.nextLine());

        studyPlanService.addCourse(studentEmail, courseId);

        System.out.println("Курс успешно добавлен в план");
    }

    private void showStudyPlan() {
        List<Course> courses =
                studyPlanService.getStudentPlan(studentEmail);

        if (courses.isEmpty()) {
            System.out.println("Ваш план обучения пуст");
            return;
        }

        System.out.println("Ваш план обучения:");

        for (Course course : courses) {
            System.out.println(course);
        }
    }
}