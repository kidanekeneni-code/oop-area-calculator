public class FoursidedShape implements Shapes  {
    protected double length;
    protected  double width;

    public FoursidedShape(double length, double width) {
        this.length = length;
        this.width = width;
    }
public void setlength(double length){
    this.length=length;
}
public void setwidth(double width){
    this.width=width;
}

public void infoFour(){
    if(length==width){
        System.out.println("the shape is SQUARE ");
    }
    
}
@Override
    public double Area(){
        return length*width;
    }
    @Override
    public double Parameter(){
        return 2*(length+width);
    }
}
