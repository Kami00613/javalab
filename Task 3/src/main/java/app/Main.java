package app;

import config.ApplicationConfig;
import course.CourseApi;
import course.CourseInfo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(
                             ApplicationConfig.class
                     )) {

            CourseApi courseApi = context.getBean(CourseApi.class);

            System.out.println("Все курсы:");

            for (CourseInfo course : courseApi.getCourses()) {
                System.out.println(course);
            }

            System.out.println("\nКурс с id 1:");
            System.out.println(courseApi.getCourse(1));

            try {
                System.out.println(courseApi.getCourse(99));
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}