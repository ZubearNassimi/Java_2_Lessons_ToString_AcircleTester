package toString.Acircle;

/**
 * This class +++Insert Description Here+++
 *
 * @author Zubear Nassimi
 */
public class AcircleTester
{
    public static void main (String[]args)
    {
        int numberOfCircles = 0;
        Circle myCircle = new Circle(2);
        ++numberOfCircles;
        
        Circle myOtherCircle = new Circle(5);
        ++numberOfCircles;
        
        myCircle.setRadius(3);
        System.out.println(myCircle.getArea());
        System.out.println(myCircle.toString());
        System.out.println(numberOfCircles);
        

        //System.out.println(numberOfCircles++);
        //System.out.println(++numberOfCircles);
    }
}

class Circle //blueprint for creating actual circles
{
    private double radius;
    
    public Circle (double radius)
    {
        this.radius = radius;
    }
    public double getRadius()
    {
        return radius;
    }
        
    public void setRadius(double radius)
    {
        if (radius>0)
        {
            this.radius = radius;
        }
    }
        
    public double getArea()
    {
        return Math.PI * radius * radius; //Math.PI (called dependencies) try to avoid dependencies
    }
        
    public String toString() // it means identify yourself
    {
        return "I am a red circle of radius " + radius;
    }
}