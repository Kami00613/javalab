package app;

import config.ApplicationConfig;
import course.CourseApi;
import course.CourseInfo;
import course.CreateCourseInfo;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(
                             ApplicationConfig.class
                     )) {

            CourseApi courseApi = context.getBean(CourseApi.class);

            courseApi.createCourse(new CreateCourseInfo(
                    "Математика и программирование",
                    "Математические основы программирования"
            ));

            courseApi.createCourse(new CreateCourseInfo(
                    "Java",
                    "Программирование на языке Java"
            ));

            System.out.println("Все курсы:");

            List<CourseInfo> courses = courseApi.getCourses();

            for (CourseInfo course : courses) {
                System.out.println(course);
            }

            System.out.println("\nОдин курс:");

            System.out.println(
                    courseApi.getCourse(courses.get(0).getId())
            );
        }
    }
}