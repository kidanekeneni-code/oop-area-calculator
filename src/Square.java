public class Square  extends FoursidedShape {

    public Square() {
        super(0, 0);
    }
    
    @Override
     public double Area(){
        return length*length;
    }
    @Override 
    public double Parameter(){
        return 4*length;
    }
}
