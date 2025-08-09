class Shape{
    public void Display(){
        System.out.println("we are inside of display");
    }
}
class Square extends Shape{
    public void Area(){
        System.out.println("we are inside of Square");
    }
}
class Circle extends Square{
    public void volume(){
        System.out.println("we are inside of Circle");
    }
}
public class MultilevelInheritance {
    public static void main(String args[]){
        Circle obj =new Circle();
        obj.volume();
        obj.Area();
        obj.Display();

    }
}
