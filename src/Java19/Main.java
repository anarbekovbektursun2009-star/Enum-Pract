package Java19;

import Java19.Enums.Gender;
import Java19.Enums.Languges;
import Java19.Models.Group;
import Java19.Models.Student;
import Java19.service.GroupService;
import Java19.service.impl.GroupIMPl;

import java.time.LocalDate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Student[]students={
                new Student(1L,"Anarbekov1","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
                new Student(2L,"Anarbekov2","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
                new Student(3L,"Anarbekov3","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(4L,"Anarbekov4","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(5L,"Anarbekov5","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(6L,"Anarbekov6","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(7L,"Anarbekov7","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(8L,"Anarbekov8","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(9L,"Anarbekov9","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755),
//                new Student(10L,"Anarbekov10","Bektursun", LocalDate.of(2009,9,5),Gender.MALE,Languges.KGZ,75643755)
        };


//        for (Student s:students){
//            System.out.println(s);
//        }
        GroupService service = new GroupIMPl();

        service.addGroup(new Group(1L, "Java19"));
        service.addGroup(new Group(2L, "Java20"));

        for (Group g : service.getAllGroups()) {
            System.out.println(
                    "ID: " + g.getID() +"\n"+
                    "Name: " + g.getGroupName());
        }

        service.updateGroup(1L, "Java18");
        for (Group g : service.getAllGroups()) {
            System.out.println(
                    "ID: " + g.getID() + "\n"+
                    "Name: " + g.getGroupName());
        }

        Group g = service.readbyID(2L);
        if (g != null) {
            System.out.println("Сен издеген группа: " + g.getGroupName());
        }
        else System.out.println("Сен жазган группа табылган жок !");

        service.deleteGroup(2L);
        for (Group e : service.getAllGroups()) {
            System.out.println(
                    "ID: " + e.getID() + "\n"+
                    "Name: " + e.getGroupName());
        }
    }
}



