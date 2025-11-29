package Object;

class Light{
    void turnOn(){
        System.out.println("I am inside light class");
    }
}
class Fan extends Light{
    public void turnOn(){
        System.out.println("Fan turns on in full speed");
    }
}

class AC extends Light{
    public void turnOn(){
        System.out.println("AC turn on safe mode");
    }
}



public class RuntimePolymorphism {
    public static void main(String[] args) {
        Light obj = new Light();
        Fan obj1 = new Fan();
        AC obj2 = new AC();
        obj.turnOn();
        obj1.turnOn();
        obj2.turnOn();
    }
}
