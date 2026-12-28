import java.util.List;

public class StudentGroup {
    private String GroupId;
    private String courseCode;
    private List<String>studentIds;

    public StudentGroup(String GroupId, String courseCode,List<String>studentIds){
        this.GroupId=GroupId;
        this.courseCode=courseCode;
        this.studentIds=studentIds;

    }

    public String getGroupId() {
        return GroupId;
    }

    public void setGroupId(String groupId) {
        GroupId = groupId;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public void setCourseCode(String courseCode) {
        this.courseCode = courseCode;
    }

    public List<String> getStudentIds() {
        return studentIds;
    }

    public void setStudentIds(List<String> studentIds) {
        this.studentIds = studentIds;
    }
}
