package collage;

import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Comparator;

public class StudentService {

    private List<Student> students;

    public StudentService(){
        students = new ArrayList<Student>();
    }

    public void addStudent(Student s){
        students.add(s);
    }

    public Student getStudent(int id){
        for(Student st : students){
            if(st.getId() == id){
                return st;
            }
        }
        return null;
    }

    public List<Course> listCourses(int studentId){
        Student st = getStudent(studentId);

        if(st == null){
            return new ArrayList<Course>();
        }

        List<Course> temp = new ArrayList<Course>(st.getcourses());

        Collections.sort(temp, new Comparator<Course>(){
            public int compare(Course a, Course b){
                return a.getCourseName().compareTo(b.getCourseName());
            }
        });

        return temp;
    }
}