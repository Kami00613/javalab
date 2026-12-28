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

            CourseInfo course = courseApi.createCourse(
                    new CreateCourseInfo(
                            "Java",
                            "Программирование на языке Java",
                            List.of(
                                    "Основы Java",
                                    "Классы и объекты",
                                    "Работа с коллекциями"
                            )
                    )
            );

            System.out.println("Все курсы:");

            for (CourseInfo info : courseApi.getCourses()) {
                System.out.println(info);
            }

            System.out.println("\nОдин курс:");
            System.out.println(courseApi.getCourse(course.getId()));
        }
    }
}