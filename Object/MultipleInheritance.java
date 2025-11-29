package Object;

interface X{
    void function1();
}

interface Y {
    void function2();
}
class c implements X, Y{
    public void function1(){
        System.out.println("I am function1");
    }

    public void function2(){
        System.out.println("i am function2");
    }

}



public class MultipleInheritance {
    public static void main(String[] args) {
        c obj = new c();
        obj.function1();
        obj.function2();
    }
}
