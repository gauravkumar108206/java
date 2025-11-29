package Object;


class Sum1 extends  InstanceMethod{
    int sum( ){
        result = a + b ;
        return result;
    }
}

public class InstanceMethod {
    int a = 10;
    int b = 20;
    int result;

    public static void main(String[] args) {
        Sum1 result = new Sum1();
        System.out.println(result.sum());
    }
}
