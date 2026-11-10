package StaticAndFinal;


// Important !   Static method can access static member only but non-static method can access both static and non-static member(data or variables) -- static varibales and static methods
//   Inner class can be static but outer class can not be changed into static -------- static class
//  Static block can be access only static member and one or many static block can be present in class and they will be executed by class loader in order wise as they are written after that main method is executed by class loader of class  (means if the static block is present then it executes evenif in main method nothing is there )
// if the class is not loaded then the static block will not executed--------- static block
class hondaCity{
    static int price=10;   // Memory of the static variable in method area (where the data of the method is stored). It is shared by all objects (means all objects have same value evenif any objects modify the value )
    int a,b;
}
public class basicsSaF {
    public static void main(String[] args) {
        hondaCity h1= new hondaCity();
        hondaCity h2= new hondaCity();
        System.out.println(h1.price);  // 10
        System.out.println(h2.price);  // 10
        System.out.println(hondaCity.price);//10  // this static variable can be accessed by using class name only
        h1.price=20;
        System.out.println(h1.price);  // 20
        System.out.println(h2.price); //20   // As we can see that i had changed the value of object h1 but the value is same in both objects
        System.out.println(hondaCity.price);  //20
    }
}
