package StaticAndFinal;

//  Final variable --  it is like const means it cannot be modified and there are three ways to intialize it
class bfinal{
    final int MAX= 100; // first way to intialize the final variable(SHOULD BE IN CAPITAL) as we intialize the normal variable
    // static final int NORMAL;
    final int NORMAL;
    final int MIN;
    
    // static{     // second way to intialize the final varible using static block
    //     NORMAL=50;
    // }

    // OR
    {  // using normal block
        NORMAL=50;
    }

    public bfinal() {  // third way to intialize the final variable using constructor but if we overload the constructor then we have to intilize it in every constructor
        MIN=1;
    }  

    //  ------     Final method 
    final void show(){   //   final method can not be overrided
        System.out.println("hellow");
    }
}


//   ------ Final class 
final class bf{  // This class can not be extended
    int a=5;
    void show (){
        System.out.println(a);
    }
}
public class basicsFinal {
    public static void main(String args[]){
        
    }
}
