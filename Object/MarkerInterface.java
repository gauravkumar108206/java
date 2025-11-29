package Object;


interface PermissionAllowed{}

class Admin implements PermissionAllowed{
    String name;
    Admin(String name){
        this.name = name;
    }
}

class Manager {
    String name;
    Manager(String name){
        this.name = name;

    }
}
class PermissionManager{
    void grantPermission(Object obj ){
        if(obj instanceof PermissionAllowed){
            System.out.println("Permission Allowed");
        }else {
            System.out.println("Permission denied");
        }
    }
}
public class MarkerInterface {
    public static void main(String[] args) {
        Admin e1 = new Admin("Gaurav");
        Manager e2 = new Manager("Vivek");
        PermissionManager manager  = new PermissionManager();
        manager.grantPermission(e1);
        manager.grantPermission(e2);
    }
}
