package Java19.service.impl;

import Java19.Models.Group;
import Java19.service.GroupService;

public class GroupIMPl implements GroupService {

    static Group[] groupsMassiv = new Group[10];
    static int groupCount;

    @Override
    public void addGroup(Group newGroup) {
        groupsMassiv[groupCount ++] = newGroup;
        System.out.println(" кошулдуу !");
    }


    @Override
    public Group[] getAllGroups() {
        Group[] result = new Group[groupCount];
        for (int i = 0; i < groupCount; i++) {
            result[i] = groupsMassiv[i];
        }
        return result;
    }

    @Override
    public Group readbyID(Long id) {
        for (int i = 0; i < groupCount; i++) {
            if (groupsMassiv[i].getID().equals(id)) {
                return groupsMassiv[i];
            }
        }
        return null;
    }

    @Override
    public void updateGroup(Long id, String newName) {
        for (int i = 0; i < groupCount; i++) {
            if (groupsMassiv[i].getID().equals(id)) {
                groupsMassiv[i].setGroupName(newName);
                System.out.println(" жаныртылды !");
                return;
            }
        }
        System.out.println("Сен жазган группа табылган жок !");
    }

    @Override
    public void deleteGroup(Long id) {
        for (int i = 0; i < groupCount; i++) {
            if (groupsMassiv[i].getID().equals(id)) {
                groupsMassiv[i] = groupsMassiv[groupCount-1];
                groupsMassiv[groupCount - 1] = null;
                groupCount--;
                System.out.println("Сен жазган группа өчүрүлдү !");
                return;
            }
        }
    }
    }