package Hw;

class Methods {
    // static method
    static int square(int num){
        return num*num;
    }
}

public class TestStaticMethod{
    public static void main(String[] args) {
        int result = Methods.square(5);
        System.out.println("Square of 5 = " + result);
    }
}


