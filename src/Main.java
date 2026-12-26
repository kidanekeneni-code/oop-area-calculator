import UserDefinedOperations.*;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

 public class Main{
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        ArrayList <String> History = new ArrayList<>();
        Triangle sh1 = new Triangle(0, 0, 0, 0);
        Circle Cr =new Circle();
        Square SQ =new Square();
        FoursidedShape FS=new FoursidedShape(0, 0);
           boolean cond;
           boolean Runnig=true;
           
        System.out.println("**********Well come*********");
while(Runnig){ 
         System.out.println("choose the following options :");
        System.out.println("   This is Calculator that calculates Areas of shapes.");
        System.out.println("Choose whatever shape you desire we have :");

            System.out.println("-----1:Triangle--------");
            System.out.println("-----2: Circle--------");
            System.out.println("-----3: Square--------");
            System.out.println("-----4: Rectangle-----");
            System.out.println("-----5: History-------");
            System.out.println("-----6: Exit----------");
            System.out.print(">>");
          
             int choice=scanner.nextInt();    
    
       
           
           
        switch (choice) {
            case 1 -> {
                cond=true;


                System.out.println(" ****** you've choosen Triangle shape ********");
           
             while(cond){
      
                
                System.out.println("A: operate area of the triangle and parameter based on SIDES");
                System.out.println("B: operate area of the and parameter based on the base and the height ");
                System.out.println(" C: Back");
                System.out.print(">>");
                        char Triside= scanner.next().toUpperCase().charAt(0);
                
     switch (Triside) {
         case 'A' ->    { 
            cond=true;
            boolean cond1=true,cond2=true,cond3=true;
            double s2=0,s3=0,s1=0;
            while(cond3){
 while(true){
     try{ 
        System.out.println(" enter the frist Side :"); 
       System.out.print(">>");
      
              
                    s1 = scanner.nextDouble();
                   Neg.SearchNeg(s1);
               break;
            }
                catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }
    
   }
                  
              
              while(cond1){ 
                try{ 
                System.out.println("enter the second Side :");
              System.out.print(">>");
                s2 = scanner.nextDouble();
              
                 Neg.SearchNeg(s2);
                 

                cond1=false;
                }catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }}
                
                
         while(cond2){ 
          try{  
                System.out.println("enter the third side :");
                System.out.print(">>");
                scanner.nextLine();
                 s3=scanner.nextDouble();
                 
               Neg.SearchNeg(s3);
                
              
               cond2=false;
            }
               catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }}
                
              try{ 

                Neg.Constraint(s1,s2,s3);

                cond3=false;
              }
              catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }
            }
sh1.setbase(s3);
sh1.setsideA(s1);   
sh1.setsideB(s2);
System.out.println("Area of the Triangle is "+sh1.Area() +" Parameter of the Triangle is ="+sh1.Parameter() +
" Type of Triangle :"+sh1.Displayinfo());
sh1.Displayinfo();
String Record = "Triangle sides with "+s1+","+s2+","+s3+" -> Area ="+sh1.Area()+" -> Parameter ="
+ sh1.Parameter() + " TYPE -> "+sh1.Displayinfo();
History.add(Record);
break;
         
                        }
        case 'B' -> {
            cond=true;
            double baTri=0;
            double hiTri=0;
           while(cond){
             try{
     while(true){
                try{ 
                System.out.println("please enter the base of the Triangle :");
                System.out.print(">>");
                scanner.nextLine();
             baTri=scanner.nextDouble();
            
            Neg.SearchNeg(baTri);
          break;
        } 
            catch ( InputMismatchException |NegativeInventerException e) {
                System.out.println(e.getMessage());
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();

             }
          
               }



while(true){
          try{  System.out.println(" now, enter the Height of the Triangle :");
            System.out.print(">>");
            scanner.nextLine();
             hiTri=scanner.nextDouble();
        Neg.SearchNeg(hiTri);
           
            break;
} catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }
}
         
         
         double result1=sh1.Area(baTri,hiTri);
         double result2=sh1.Parameter();
        System.out.println("the Area of the triangle = "+result1+" It's Parameter is "+result2);
        sh1.Displayinfo();
        String Record="Triangle with BASE ="+baTri+" and HEIGTH ="+ hiTri +"  AREA-> "+ result1 +" PARAMETER ="+result1; 
History.add(Record);
cond=false;
        }catch (NegativeInventerException | InputMismatchException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }
            }
            break;

        }
    
        case 'C' ->{
            System.out.println("*********************************************************");
            cond=false;
        }
         default -> System.out.println("invalid input detected !!! YOU ARE ONLY ALLOWED TO ENTER A,B & C");

     }
      }
      }

                case 2 ->{
                   
                    double radCir=0;
                        cond=true;
                    System.out.println("**************************you've choosen Circle*******************************");
                   while(cond){
                   try{ System.out.println("enter the Radius of the circle :");
                   System.out.print(">>");
                     radCir=scanner.nextDouble();
                     Neg.SearchNeg(radCir);
                     Cr.setRadius(radCir);
                     cond=false;
                    }
                      catch(NegativeInventerException | InputMismatchException e){
                        System.out.println("Error !! "+e.getMessage());
                        System.out.println("you are not allowed to enter Negative number or other data types other");
                        scanner.nextLine();
                    }
                }
                    
                    double Result1=Cr.Area();
                    double Result2= Cr.Parameter();
                    System.out.println("---------Calculating--------- ");
                    System.out.println("the Area of the Circle is ="+Result1 +" and it's Parameter is "+Result2);
                    String Record=" Circle With Radius -> "+ radCir +" Area -> "+Result1 +" Parameter ->"+ Result2;
                    History.add(Record);
                             break;

                }
                case 3 -> { 
                    double LeSq=0;
                    cond=true;
                   
                    System.out.println("*************** you have choosen Square ***************");
                    while(cond){
                        try{
System.out.println("enter the length of the Square :");
System.out.print(">>");
 LeSq=scanner.nextDouble();
 Neg.SearchNeg(LeSq);
SQ.setlength(LeSq);
cond=false;
} 
catch(NegativeInventerException | InputMismatchException e){
                        System.out.println("Error !! "+ e.getMessage());
                        System.out.println("you are not allowed to enter Negative number or other data types other");
                        scanner.nextLine();
                    }

                    }
                    
double result1=SQ.Area();
double result2=SQ.Parameter();
System.out.println(" ----------------Calculating-----------");
System.out.println(" The Area of the Square ="+result1);
System.out.println("The Parameter ="+ result2);
String Record=" Square with Length ="+ LeSq+" Area ->"+ result1 +" Parameter ->"+result2 ;
History.add(Record);
                    
break;
                }
  case 4->{
                    double LenRec=0;
                    double WidRec=0;
                     cond=true;
                    System.out.println("*********************you choosed rectangle *******************");
 while(cond){
                        
                while(true){  
                    try{  
                    System.out.println("enter the length of the Reactangle :");
                    System.out.print(">>");
                     LenRec=scanner.nextDouble();
                     Neg.SearchNeg(LenRec);
                    break;
                    } 
                     catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }
                    }


while(true){
                  try{  System.out.println(" enter the width of the Rectangle :");
                        System.out.print(">>");
                    WidRec=scanner.nextDouble();
                   Neg.SearchNeg(WidRec);
                 break;} 
                 catch ( InputMismatchException |NegativeInventerException e) {
                    System.out.println("you are not allowed to enter negative number or other  data types ");
                    scanner.nextLine();
                }
                }
            
                
                    FS.setlength(LenRec);
                    FS.setwidth(WidRec);
                    double Result1=FS.Area();
                    double Result2=FS.Parameter(); 
                    System.out.println(" the Area of the Rectangle ="+Result1);
                    System.out.println(" The Parameter ="+Result2);
                    String Record=" The Rectangle with Length of "+LenRec +" and Width "+WidRec+" Area -> "+Result1+ " Parameter ->"+Result2;
                    History.add(Record);
                    break;
            }
                }


 case 5->{
                     cond=true;
                    do{
                    System.out.println("--- Calculation History ---");
    if (History.isEmpty()) {
        System.out.println("No calculations yet.");
        cond=false;
    } else {
      
        for (String Record : History) {
            System.out.println(Record);
        }
        System.out.println("1: Clear History");
        System.out.println("2: Exit");
            System.out.print(">>");
        int Histchoice=scanner.nextInt();
                        switch (Histchoice) {
                            case 1 -> {
                                History.clear();
                                System.out.println("History has been wiped clean.");
                                cond=false;
                            }
                            case 2 -> {
                                System.out.println("*******************************");
                                cond=false;
                            }
                            default -> System.out.println(" you are not allowed to enter other than 1 and 2");
                        }
    }

                    }while(cond);
                    break;
                }
                case 6 ->{
                    System.out.println("*********************************");
                    System.out.println("exiting ----------------------");
                    System.out.println("bye ....... bye '^' ");
                    Runnig=false;
                }
        
              default -> {System.out.println("invalid input detected!!");
              System.out.println("you are not allowed to enter other than 1- 6 numbers !!");
                }
        }
    }
    scanner.close();
    }
    
}