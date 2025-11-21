package collage;

import java.util.ArrayList;
import java.util.List;

public class Course{

    private String courseId;
    private String courseName;
    private Instructor instructor;
    private List<Student> students;


    public Course(String courseId, String courseName, Instructor instructor) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.students = new ArrayList<Student>();
    }
    public String getCourseId(){
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }
    public Instructor getInstructor(){
        return instructor;
    }
    public void addStudent(Student s){
        boolean c = true;

        for(Student st : students){
            if(st.getId() == s.getId()){
                c = false;
                break;
            }
        }


        if(c){
            students.add(s);
        }
    }
    public void removeStudent(Student s){
        Student tmp = null;

        for(Student st : students){
            if(st.getId() == s.getId()){
                tmp = st;
                break;
            }
        }

        if(tmp != null){
            students.remove(tmp);
        }
    }

    public int getTotalStudents(){
        return students.size();
    }



}

