package Object;

class Animal{
    void dog(){
        System.out.println("Dog");
    }
    void cat(){
        System.out.println("Cat");
    }
}


class Pet extends Animal{
    void dog(){
        System.out.println("Pet dog");
    }
    void bird(){
        System.out.println("Parrot");
    }
}


public class practice {
    public static void main(String[] args) {

        Pet obj  = new Pet();
        Animal obj1 = new Pet();
        obj1.dog();
        obj.bird();




    }
}
