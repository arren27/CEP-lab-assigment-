class Animal {
    void eat(){
        System.out.println("this animal eat food");
    
    }
}

class mammal extends Animal {
    void walk(){
        System.out.println("this animal can walk");
    }

}
class dog extends mammal{
    void bark(){
        System.out.println("the dog barks and walk");
    }
}
public class inheritance{
    public static void main(String[] args) {
        dog d = new dog();
        d.eat();
        d.walk();
        d.bark();
        
    }
}
