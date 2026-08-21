public class Dog extends Animals{
    void haow(){
        System.out.println("Haow haow");
    }

    void run(){
        System.out.println("dog is running");
    }
    void name(){
        System.out.println("The dog name is "+name);
    }
    void dogColor(){
        System.out.println("the color of dog is "+ color);
    }

    public static  void main(String[] args){
        Dog d= new Dog();

        d.haow();
        d.makeSound();
        d.sleep();
        d.run();
        d.name();
        d.color();
       
    }
}