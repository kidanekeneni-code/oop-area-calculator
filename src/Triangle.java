public class Triangle implements Shapes{
    private double heigth;
    private  double base;
    private  double sideA;
    private double sideB;

    public Triangle(double height, double base, double sideA, double sideB) {
        this.heigth = height;
        this.base = base;
        this.sideA = sideA;
        this.sideB = sideB;
    }
    public void setheight(double heigth){
        this.heigth=heigth;
    } 
public void setbase(double base){
    this.base=base;
}
public void setsideA(double sideA){
    this.sideA=sideA;
}
public void setsideB(double sideB){
    this.sideB=sideB;
}

public String Displayinfo(){
    if(base==sideA && base==sideB){
        return "EQUILATERAL"; 
    }
    else if (base == sideA || base == sideB || sideA == sideB ){
        return "ISOCELES";
    } 
    else if((base*base) + (sideA*sideA) ==(sideB*sideB) || (sideB*sideB) + (base*base) ==(sideA*sideA) || (sideA*sideA) + (sideB*sideB) == base*base){
        return "RIGHT TRIANGLE";

    }
    else {
        return " SCALENE ";
    }
}

@Override
    public double Area(){
        double s =(base+sideA+sideB)/2.0;

        return Math.sqrt(s*(s-sideA)*(s-sideB)*(s-base));
    }

    public double   Area(double heigth, double base){
     return (1.0/2.0)*(base*heigth);
       
    }
    
 @Override
    public double Parameter(){
        return base+sideA+sideB;
    }
    public double Parameter(double base , double height){
    return base+(Math.pow(base/2.0 ,2.0) )+ 2.0* (Math.pow(height, 2.0));
}
}
