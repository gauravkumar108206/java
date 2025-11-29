package Object;

interface W{
    void function1();
}

interface Q extends W{
    void function2();
}
class b implements W, Q{
    public void function1(){
        System.out.println("am function1");
    }

    public void function2(){
        System.out.println("am function2");
    }

}



public class HybridInheritance {
    public static void main(String[] args) {
        b obj = new b();
        obj.function1();
        obj.function2();
    }
}

