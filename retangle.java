package retangle;
import java.util.Scanner;
public class retangle {
    private final static Scanner sc=new Scanner(System.in);
    public static void main(String[] args){
        System.out.print("Enter width and height of retangle: ");
        double width=sc.nextDouble();
        double height=sc.nextDouble();
        newRetangle retangle1= new newRetangle(width,height);
        System.out.println(retangle1.display());
        System.out.println("The area of retangle: "+retangle1.getArea());
        System.out.println("The perimeter of retangle: "+retangle1.getPerimeter());
    }
    
}
class newRetangle{
    double width;
    double height;
    newRetangle(){
        width=1.0;
        height=1.0;
    }
    newRetangle(double newwidth,double newheight){
        width=newwidth;
        height=newheight;
    }
    double getArea(){
        return width*height;
    }
    double getPerimeter(){
        return 2*(width+height);
    }
    String display(){
        return "Retangle{ width = "+width+",height = "+height+"}";
    }
}