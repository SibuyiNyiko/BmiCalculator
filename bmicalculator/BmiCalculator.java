package bmicalculator;
import java.util.Scanner;
public class BmiCalculator{
	//Declaration
	public static String name;
	public static String surname;
	public static int age;
	public static String province;
	
	public static int getUnitChoice(Scanner sc){
		int choice;
		while(true){
		 System.out.println("Select a preferred unit:\n"
		                    + "1. Metric (kg, n)\n"
							+ "2. Imperial (lbs, in)\n"
							+ "Please select either option 1 or 2");
		if(sc.hasNextInt()){
			choice = sc.nextInt();
			if(choice==1 || choice ==2){
				break;
			}else{
				System.out.println("Invalid choice. Please enter either 1 or 2");
			}
			
		}else{
			System.out.println("Invalid input, Please enter a number(1 or 2)");
			sc.next();
		}
	}
	    return choice;
	}
	//Unit -Metric and Imperial
	public static double getValidInput(Scanner sc, String prompt, double min, double max){
		double value;
		
		while(true){
			System.out.println(prompt);
			if(sc.hasNextDouble()){
				value=sc.nextDouble();
				if(value >= min && value<=max){
					break;
				}else{
					System.out.printf("Please enter the value between %.1f and %.1f\n",min,max);
				}
			}else{
				System.out.println("Invalid Input. Please enter a value");
				sc.next();
			}
		}
		return value;
	}
	public static double calculateBMI(int unitChoice, double weight, double height){
		double totalBMI ;
		 if(unitChoice == 1){
			 totalBMI = weight/(height*height);
		 }else{
			 totalBMI=(703*weight)/(height*height);
		 }
		return totalBMI;
	}
	public static void categoryBMI(int unitChoice, double bmi){
		if(bmi<18.5&&bmi>0){
				System.out.println("Category: Underweight"); 
			 }else if(bmi>=18.5&&bmi<25){
				 System.out.println("Category: Normal");
			 }else if(bmi>=25&&bmi<30){
				 System.out.println("Category: OverWeight");
			 }else if(bmi>=30&&bmi<35){
				 System.out.println("Category: Obese");
			 }
			 else{
				 System.out.println("Category: Severely Obese");
			 }
		
	}
	public void  createItem(String name,String surname, int age,String province){
		this.name=name;
		this.surname=surname;
		this.age=age;
		this.province=province;
	}
	public void doctorLocation(String province){
		switch(province){
			case "gauteng": System.out.println("Organisation near you that you can contact: Netcare Waterfall City Hospital");
			break;
			case "mpumalanga": System.out.println("Organisation near you that you can contact: Beyond the Scale - Weight Management Clinic");
			break;
			case "free state": System.out.println("Organisation near you that you can contact: Mediclinic Bloemfontein");
			break;
			case "kwazulu natal": System.out.println("Organisation near you that you can contact: Netcare St Augustine's Hospital");
			break;
			case "western cape": System.out.println("Organisation near you that you can contact: N1 City Hospital");
			break;
			case "eastern cape": System.out.println("Organisation near you that you can contact: Netcare Greenacres Hospital");
			break;
			case "north west": System.out.println("Organisation near you that you can contact: Lenmed Wilmed Park Hospital");
			break;
			case "northern cape": System.out.println("Organisation near you that you can contact: Mediclinic Kimberley Hospital");
			break;
			case "limpopo": System.out.println("Organisation near you that you can contact: Netcare Pholoso Hospital");
			break;
			default:  System.out.println("INVALID PROVINCE.!! INPUT THE PROVINCE WITHIN SOUTH AFRIKA REGION");
		}
	}
	public void userDetails(String name, String surname, int age, String province, double bmi){
		System.out.println("FullName: "+name+" "+surname);
		System.out.println("Age: "+age);
		System.out.println("Province: "+province);
		System.out.println("Your bmi is: "+bmi);
	}
	public static int ageChecker(Scanner sc){
	int age;
		while(true){
			if(sc.hasNextInt()){
				age=sc.nextInt();
				if(age>0){
					break;
				}else{
					System.out.print("Age must be positive");
					sc.nextLine();
				}
			}else{
				System.out.println("Enter a valid age");
				sc.nextLine();
			}
		}
		return age;
	}
}