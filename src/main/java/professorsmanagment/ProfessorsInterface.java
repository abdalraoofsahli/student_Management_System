package professorsmanagment;

import studentsmanagment.StudentInterface;

public interface ProfessorsInterface extends StudentInterface {
    double getSalary();
    String getSubject();
 }