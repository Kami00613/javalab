package course.internal.notifier;

import course.CourseInfo;
import org.springframework.stereotype.Component;

@Component
public class EmailNotifier implements EnrollmentNotifier {

    @Override
    public void notifyEnrollment(CourseInfo course) {
        System.out.println(
                "Email-уведомление: выбран курс " +
                        course.getTitle()
        );
    }
}