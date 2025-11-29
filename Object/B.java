package Object;

class A {
    private String name;

    public int getRoll() {
        return roll;
    }

    public void setRoll(int roll) {
        this.roll = roll;
    }

    private int roll;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


}



public class B {
    public static void main(String[] args) {
        A obj = new A();
        obj.setName("Gaurav");
        obj.setRoll(22);
        System.out.println("Name: " + obj.getName());
        System.out.println("Roll: " + obj.getRoll());
    }

}
