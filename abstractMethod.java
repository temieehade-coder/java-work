
abstract class Car{
    public abstract void drive();
    public void playMusic(){
        System.out.print("Music playing");
    }
    
    
} 


class Toyota extends Car{
    public void drive(){
        System.out.println("Driving...");
    }
}



public class abstractMethod {
    
    public static void main(String[] args) {
    Toyota obj = new Toyota();
    obj.playMusic();
    obj.drive();

    
    }
   

}
