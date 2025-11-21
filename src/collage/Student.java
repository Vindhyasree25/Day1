package collage;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private int id;
    private String name;
    private String email;
    private List<Course> courses;


    public Student(int id,String name,String email){
             this.id=id;
             this.name=name;
             this.email=email;
             this.courses = new ArrayList<Course>();
    }
    public int getId(){
        return id;
    }
    public String getname(){
        return name;
    }
    public String getemail(){
        return email;
    }
    public List<Course> getcourses(){
        return courses;
    }
    public void enrollInCourse(Course c){
        boolean already = false;

        for(Course x : courses){
            if(x.getCourseId().equals(c.getCourseId())){
                already = true;
                break;
            }
        }

        if(!already){
            courses.add(c);
        }
    }
    public void dropCourse(Course c){
        Course remove = null;

        for(Course x : courses){
            if(x.getCourseId().equals(c.getCourseId())){
                remove = x;
                break;
            }
        }

        if(remove != null){
            courses.remove(remove);
        }
    }
}