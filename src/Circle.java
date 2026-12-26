public class Circle implements Shapes {
    final private double PI=Math.PI;
    private double Radius;

   

    public void setRadius(double Rad){
this.Radius=Rad;
    }
    @Override
    public double Area(){
        return PI*(Math.pow(Radius, 2));

    }
    @Override
public double Parameter(){
    return 2*PI*Radius;

}
    
}
