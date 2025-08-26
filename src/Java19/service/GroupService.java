package Java19.service;

import Java19.Models.Group;

public interface GroupService {
//    C-Create
    void addGroup(Group newGroup);

//    default public void add(){
//    }


//    R-Reade

    Group[] getAllGroups();
    Group readbyID(Long id);
//    U-Update
    void updateGroup(Long id, String newName);
//    D-Delete
    void deleteGroup(Long id);
}
