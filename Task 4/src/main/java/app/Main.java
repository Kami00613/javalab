package app;

import config.ApplicationConfig;
import course.CourseApi;
import course.CourseInfo;
import course.internal.MemoryCourseService;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        try (AnnotationConfigApplicationContext context =
                     new AnnotationConfigApplicationContext(
                             ApplicationConfig.class
                     )) {

            CourseApi courseApi = context.getBean(CourseApi.class);

            System.out.println("Все курсы из базы данных:");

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

            MemoryCourseService memoryService =
                    context.getBean(MemoryCourseService.class);

            System.out.println("\nКурс из памяти:");
            System.out.println(memoryService.getCourse(5));

            System.out.println("\nЗапись на курс:");
            courseApi.enroll(5);
        }
    }
}