package collage;

import java.util.HashSet;
import java.util.Set;

public class Instructor {

    private int id;
    private String name;
    private Set<String> expertise = new HashSet<>();

    public Instructor(int id,String name){
        this.id = id;
        this.name = name;
    }
    public int getId(){
        return id;
    }
    public String getName(){
        return name;
    }

    public Set<String> getExpertise() {
        return expertise;
    }

}
