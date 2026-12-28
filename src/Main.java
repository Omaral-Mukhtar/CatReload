import java.io.IOException;
import java.io.PrintWriter;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;


public class Main {
    public static void main(String[] args) throws IOException {



        List<String>AllLines = Files.readAllLines(Path.of("student.txt"));
        List<Student>student=new ArrayList<>();

        for(String Line:AllLines){
        Student ste = new Student();
            if(Line.isBlank()){continue;}
            String[]parts=Line.split("\\|");

            ste.setId(parts[0].trim());
            String levelPre= parts[2].trim().replace("level=","");
            ste.setLevel(Integer.parseInt(levelPre));
            ste.setName(parts[1].trim());

            String PreCourse = parts[3].trim().replace("courses=","");
            List<String> courses = new ArrayList<>();
            for(String course: PreCourse.split(",")){
                courses.add(course.trim());
            }
            ste.setCourse(courses);
            student.add(ste);
        }
        Map<String,List<Student>>courseMap =new LinkedHashMap<>();
        for(Student s : student){
            for(String course: s.getCourse()){
                if(!courseMap.containsKey(course)){
                    courseMap.put(course,new ArrayList<>());

                }
                courseMap.get(course).add(s);
            }
        }
        List<StudentGroup> groups = new ArrayList<>();
        Map<Student,List<String>> unplaced= new LinkedHashMap<>();
        int groupCounter = 1;
        for(Map.Entry<String,List<Student>>entry: courseMap.entrySet()){
            String course =entry.getKey();
            List<Student> enrolled = entry.getValue();

            if (enrolled.size() < 3) {
                for (Student s : enrolled) {
                    if (!unplaced.containsKey(s)) {
                        unplaced.put(s, new ArrayList<>());
                    }
                    unplaced.get(s).add(course);
                }
            } else {
            int n = enrolled.size();
            int numGroups = (n ) / 5;
            if(n%5 !=0){
                numGroups++;
            }
            int baseSize = n / numGroups;
            int remainder = n % numGroups;

            int index = 0;
            for (int i = 0; i < numGroups; i++) {
                int currentSize = baseSize + (i < remainder ? 1 : 0);
                List<String> studentIds = new ArrayList<>();

                for (int j = 0; j < currentSize; j++) {
                    studentIds.add(enrolled.get(index + j).getId());
                }

                groups.add(new StudentGroup("G" + groupCounter++, course, studentIds));
                index += currentSize;
            }
        }
        }
        PrintWriter out = new PrintWriter("groups.txt");
        for (StudentGroup g : groups) {
            out.println(g.getGroupId() + " | " + g.getCourseCode() + " | " + String.join(", ", g.getStudentIds()));
        }
        out.close();


        PrintWriter unplacedOut = new PrintWriter("unplaced.txt");
        for (Map.Entry<Student, List<String>> entry : unplaced.entrySet()) {
            Student s = entry.getKey();
            unplacedOut.println(s.getId() + " | " + s.getName() + " | " + String.join(", ", entry.getValue()));
        }
        unplacedOut.close();
    }
}
