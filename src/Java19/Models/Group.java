package Java19.Models;

import Java19.service.impl.StudentIMPL;

import java.util.Arrays;

public class Group {
    private Long ID;
    private String groupName;
    private StudentIMPL[]students;

    public Group() {
    }

    public Group(Long ID, String groupName) {
        this.ID = ID;
        this.groupName = groupName;
    }

    public Group(Long ID, String groupName, StudentIMPL[] students) {
        this.ID = ID;
        this.groupName = groupName;
        this.students = students;
    }



    public Long getID() {
        return ID;
    }

    public void setID(Long ID) {
        this.ID = ID;
    }

    public String getGroupName() {
        return groupName;
    }

    public void setGroupName(String groupName) {
        this.groupName = groupName;
    }

    public StudentIMPL[] getStudents() {
        return students;
    }

    public void setStudents(StudentIMPL[] students) {
        this.students = students;
    }

    @Override
    public String toString() {
        return "Group{" +
                "ID=" + ID +
                ", groupName='" + groupName + '\'' +
                ", students=" + Arrays.toString(students) +
                '}';
    }

}
