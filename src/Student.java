import java.util.List;

public class Student {
    private String id;
    private String name;
    private int level;
    private List<String> course;

    public Student(){
        this.id=id;
        this.name=name;
        this.level=level;
        this.course=course;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }

    public List<String> getCourse() {
        return course;
    }

    public void setCourse(List<String> course) {
        this.course = course;
    }
}
