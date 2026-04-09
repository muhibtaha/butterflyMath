import net.objecthunter.exp4j.Expression;
import net.objecthunter.exp4j.ExpressionBuilder;
import java.lang.Math;

public class flyBisection {
    static double solve(String equ, double from, double to, double tolarence){
        /*  Inputs: 
                equ: equations that user want to solve
                from: start of the range
                to: end of the range
                tolarence: tolarence that calculates end

            Output: A double, the root of the equation


         */
        String formul = equ.replaceAll("(\\d)([a-zA-Z])", "$1*$2"); //Precaution about the format
        Expression e = new ExpressionBuilder(formul).variables("x").build(); //Changing string to calculateable format


        boolean haveSolution= controlSign(e,from, to);
        if(!haveSolution) {
            System.out.println("No solution betwwen this range");
            return -42;
        }
        
        //double f_arti_h = e.evaluate();
            double p1,p2;
            p1= from; p2=to;
            double valPoint1;
            double valPoint2;
        
        do  {
    
            e.setVariable("x", p1);
           valPoint1 = e.evaluate();

            e.setVariable("x", (p1+p2)/2);
            valPoint2= e.evaluate();

            //if multiple result is negative it means new p2= (p1+p2)/2
            if(controlSign(e, p1, (p1+p2)/2)){
                p2=(p1+p2)/2;
            }else p1= (p1+p2)/2;

        }while(Math.abs(valPoint2-valPoint1)>=tolarence);

        return p2;


        



    }

    public static boolean controlSign(Expression e, double from, double to) {

        e.setVariable("x", from);
        double valFrom = e.evaluate();
        
        e.setVariable("x", to);
        double valTo = e.evaluate();


        if(valFrom*valTo<0) return true;
            else return false;


    }

}
