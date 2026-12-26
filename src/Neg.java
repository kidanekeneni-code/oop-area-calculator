
import UserDefinedOperations.NegativeInventerException;

public class Neg  
{
    public static void SearchNeg (double number) throws NegativeInventerException{
        if(number<=0){
            throw new NegativeInventerException("you cannot enter negative or zero number ");
        }
    }

    public static void Constraint (double s1, double s2, double s3) throws NegativeInventerException{
       if ((s1 + s2 < s3) || (s1 + s3 < s2) || (s2 + s3 < s1)) {
        System.out.println(" Sides doesn't form valid Triangle !!!");
        throw new NegativeInventerException("doesn't form valid triangle . make sure you've entered the right value");
}
    }
}

