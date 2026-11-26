import java.util.Scanner;
import java.util.Random;

public class FractionQuiz{
	public static void main(String[] args){
		Random random = new Random();
        int num = random.nextInt(20) + 1;
        int num1 = random.nextInt(20) + 1;
        int num2 = random.nextInt(20) + 1;
        int num3 = random.nextInt(20) + 1;
        Fraction f1 = new Fraction(num, num1);
        Fraction f2 = new Fraction(num2, num3);
        String[] sign = {"+","-","*","/"};
        Scanner in = new Scanner(System.in);
        while(true){
			String index = sign[random.nextInt(4)];
			//+
			if (index == "+"){
				System.out.print(f1 + "+" + f2 + "= ");
				String number1 = in.next();
				int index = number1.indexOf("/");
				String num1 = a.substring(0,index);
				String num2 = a.substring(index+1);
				numerator = Integer.parseInt(num1);
				setDenom(Integer.parseInt(num2));
				
			}
			
			//-
			if (index == "-"){
				
				
			}
				
			//*
			if (index == "*"){
				
				
			}
				
			// /
			if (index == "/"){
				
				
			}
			
		}
       
	}
}
