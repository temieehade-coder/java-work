class A{
    public void show(){
        System.out.println("in show");
    }
}
abstract class B{
    public abstract void show1();


}



public class anonymousClass {
    public static void main(String a[]){
        A obj = new A()
        {
            //this is an example of method overriding with the helps of anonymous class instead of subclass
            public void show(){
                System.out.println("in anonymous");
            }
        };
        obj.show();
        B obj1 = new B()
        {
            //this is an example of declaring an abstract method with the help of anonymous class instead of subclass 
            public void show1(){
                System.out.println("in anonymous class");
            }
        };
        obj1.show1();
        
    }
}
