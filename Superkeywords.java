import java.util.*;
 class parent{
     parent(String a ){
    System.out.println("Hello" +a);
    }
}
 class child1 extends parent{
    child1(){
    super("Hello divya");
    }
}


public class Main{
    public static void main(String[]args){
        child1 obj = new child1();
        
        
    }
}
