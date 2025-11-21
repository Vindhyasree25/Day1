package collage;
public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(10, "vindhya", "v@mail.com");


        StudentService studentService = new StudentService();
        studentService.addStudent(s1);
        System.out.println("Courses of vindhya:");
        for(Course c : studentService.listCourses(11)){
            System.out.println(c.getCourseName());
        }






    }
}