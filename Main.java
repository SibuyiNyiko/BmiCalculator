import bmicalculator.BmiCalculator;
import java.util.Scanner;
import java.util.Locale;
public class Main{
	public static void main(String[] args){
		BmiCalculator bm = new BmiCalculator();
	    Scanner sc = new Scanner(System.in);
		sc.useLocale(Locale.US);
		
		char repeat;
		
		
		do{
			
			//User Input
		    System.out.println(".....................BMI FORM...................");
		    System.out.println("<<<Please Fill In The Following Form>>> ");
		    System.out.println("Enter Your name: ");
		    bm.name=sc.nextLine();
		    System.out.println("Enter Your surname: ");
		    bm.surname=sc.nextLine();
		    System.out.println("Enter Your age: ");
		    bm.age = bm.ageChecker(sc);
		    System.out.println("Enter Your Province: ");
		    bm.province=sc.next().toLowerCase();
		    System.out.println(".................................................");
			//Get & Calculate bmi
			int unitChoice = bm.getUnitChoice(sc);
			double weight = (unitChoice == 1) ? bm.getValidInput(sc,"Enter your weight in kilograms: ",10,600)
			          :bm.getValidInput(sc,"Enter you weight in pounds", 22,1300);
			double height = (unitChoice == 1) ? bm.getValidInput(sc,"Enter your height in meters: ",0.5,2.5)
			          :bm.getValidInput(sc,"Enter you height in inches", 20,100);
			double bmi = bm.calculateBMI(unitChoice, weight, height);
			//User Output
			bm.userDetails(bm.name,bm.surname,bm.age,bm.province, bmi);
			bm.categoryBMI(unitChoice,bmi);
			bm.doctorLocation(bm.province);
			//Exit
			System.out.println(".................................................");
			System.out.println("THE DEFAULT VALUE IS 'YES' Y/y. ");
			System.out.println("Do You Want To Exit The Program? (y/n)");
		    repeat=sc.next().charAt(0);
			if(repeat=='N'||repeat=='n'){
				System.out.println("PROGRAM RESTARTED SUCCESSFULLY...");
			}else{
                System.out.println("PROGRAM TERMINATED SUCCESSFULLY...");					
			}
		}while(repeat == 'N' || repeat=='n');	
	}
}
