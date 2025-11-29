package Object;

class Math{
    public void calculate(int x , int y){
        System.out.println(x*y);
    }

    public void calculate(double x , double y){
        System.out.println(x+y);
    }
}


public class CompileTimePolymorphism {
    public static void main(String[] args) {
        Math obj = new Math();
        obj.calculate(4, 5);
        obj.calculate(4.0,5.0);
        obj.calculate(4,5.0);
    }
}
