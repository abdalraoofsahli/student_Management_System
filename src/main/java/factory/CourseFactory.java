package factory;

import coursemanagment.CourseInterface;
import coursemanagment.Course;


public class CourseFactory {
    public static CourseInterface createKurs(String name, int id, int number) {
        return new Course( id , name ,number);
    }
}
