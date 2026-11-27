import java.util.Scanner;
import java.util.Random;

public class FractionQuiz{
	public static void main(String[] args){
		int cor = 0;
		int fal = 0;
		
        while(true){
			int total = cor+fal;
			Random random = new Random();
			int num = random.nextInt(20) + 1;
			int num1 = random.nextInt(20) + 1;
			int num2 = random.nextInt(20) + 1;
			int num3 = random.nextInt(20) + 1;
			Fraction f1 = new Fraction(num, num1);
			Fraction f2 = new Fraction(num2, num3);
			String[] sign = {"+","-","*","/"};
			Scanner in = new Scanner(System.in);
			String index = sign[random.nextInt(4)];
			System.out.print(f1 +""+ index +"" + f2 + "= ");
			String number4 = in.nextLine();
			if (number4.equals( "quit")){
				System.out.println("You answered "+ cor + "/" + total + " correctly");
				break;
				
			}
			//+
			if (index == "+"){
				Fraction answer = Fraction.add(f1, f2);
				Fraction reply = new Fraction(number4);
				if (answer.getNum()==reply.getNum() && answer.getDenom()==reply.getDenom()){
				System.out.println("Correct!");
				cor++;
			}	
				else{
				System.out.println("Incorrect, the answer is "+ answer);	
				fal++;
			}
			}
			
			//-
			if (index == "-"){
				Fraction answer = Fraction.minus(f1, f2);
				Fraction reply = new Fraction(number4);
				if (answer.getNum()==reply.getNum() && answer.getDenom()==reply.getDenom()){
				System.out.println("Correct!");
				cor++;
			}
				else{
				System.out.println("Incorrect, the answer is "+ answer);
				fal++;
			}
			}
			
			//*
			if (index == "*"){
				Fraction answer = Fraction.mult(f1, f2);
				Fraction reply = new Fraction(number4);
				if (answer.getNum()==reply.getNum() && answer.getDenom()==reply.getDenom()){
				System.out.println("Correct!");
				cor++;
			}
				else{
				System.out.println("Incorrect, the answer is "+ answer);
				fal++;
			}
			}
			
			// /
			if (index == "/"){
				Fraction answer = Fraction.divide(f1, f2);
				Fraction reply = new Fraction(number4);
				if (answer.getNum()==reply.getNum() && answer.getDenom()==reply.getDenom()){
				System.out.println("Correct!");
				cor++;
			}
				else{
				System.out.println("Incorrect, the answer is "+ answer);
				fal++;
			}
			}
		}
       
	}
}
