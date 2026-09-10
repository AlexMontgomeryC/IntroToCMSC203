/*
 * Class: CMSC203 CRN 21410
 * Instructor: Huseyin Aygun
 * Description: Class GradeCalculator calculates  the grades using inputs from files and then writes the summary to a file.
 * Due: 09/13/2026
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment 
  independently. I have not copied the code from a student or   * any source. I have not given my code to any student.
 * Print your Name here: Alexander Zlodorev
*/
import java.util.*;
import java.io.*;
public class GradeCalculator {
	public static void main(String[] args) throws IOException{
		//Program header is displayed
		System.out.println("==============================================");
		System.out.println("  CMSC 2033 Project 1 - Grade Calculator");
		System.out.println("==============================================\n");
		//Most of the variables used in the program are declared here, including information about the student and his course, categories, and grades, 
		//as well as a File object
		File gradeConfig = new File("gradeconfig.txt");
		String className="CMSC203 CRN21410 Computer Science I", inputS, categ1Name="Projects",  categ2Name="Quizzes", categ3Name="Exams";
		String plusMinusGrade = "", regularGrade="";
		int weightProj=0, weightExams=0, weightQuizzes=0;
		double numCateg1=0, numCateg2=0, numCateg3=0;
		double averageCateg1=0, averageCateg2=0, averageCateg3=0, sum=0, overallAverage = 0;
		boolean defaultConfigUsed = false;
		
		System.out.println("Loading configurations from gradeconfig.txt ...");
		if(!(gradeConfig.exists())) {
			// the program checks whether this file exists. If it does not exist, then the default configuration is used.
			defaultConfigUsed = false;
			weightProj = 30;
			weightExams = 40;
			weightQuizzes = 30;
			System.out.println("gradesconfig.txt is not found. The default configuration is used.\n");
		}
		//The else block reads and interprets gradeconfig.txt file
		else{
			
			Scanner gradeConfigReader = new Scanner(gradeConfig);
			className = gradeConfigReader.nextLine();
			gradeConfigReader.next();
			//This loop reads the categories' names and their weight, storing all the information.
			while(gradeConfigReader.hasNext()) {
				inputS = gradeConfigReader.next();
				//Projects information
				if(inputS.equals("Projects")) {
					categ1Name = inputS;
					weightProj = gradeConfigReader.nextInt();
				}//Exams information
				else if(inputS.equals("Exams")) {
					categ3Name = inputS;
					weightExams = gradeConfigReader.nextInt();
				}//Quizzes information
				else if(inputS.equals("Quizzes")) {
					categ2Name = inputS;
					weightQuizzes = gradeConfigReader.nextInt();
				}
			}
			gradeConfigReader.close();
			System.out.println("Configurations loaded successfully.\n");
		}
		
		System.out.println("Using input file: grades_input.txt\nUsing output file: grades_report.txt\n");
		File gradesInput = new File("grades_input.txt");//Creates a new File object referencing grades_input.txt, and checks its existence.
		//If the file is missing, the program closes gently.
		if(!gradesInput.exists()) {
			System.out.print("This file is missing. Sorry, I can't process the grades.");
			return;
		}
		System.out.println("Reading student scores...\n");
		Scanner gradesInputR = new Scanner(gradesInput);//Scanner object for reading from grades_input.txt
		String firstName = gradesInputR.next(), lastName = gradesInputR.next();
		//The following loop reads the file grades_input.txt, and gets the average scores for each category
		while(gradesInputR.hasNext()) {
			inputS = gradesInputR.next();
			if (inputS.equals(categ1Name)) {
				sum=0;
				numCateg1 = gradesInputR.nextDouble();
				for(int i =0; i<numCateg1; i++) {
					sum += gradesInputR.nextDouble();
				}
				averageCateg1 = sum/(double)numCateg1;
			}
			else if (inputS.equals(categ2Name)) {
				sum=0;
				numCateg2 = gradesInputR.nextDouble();
				for(int i =0; i<numCateg2; i++) {
					sum += gradesInputR.nextDouble();
				}
				averageCateg2 = sum/(double)numCateg2;
			}
			else if (inputS.equals(categ3Name)) {
				sum=0;
				numCateg3 = gradesInputR.nextDouble();
				for(int i =0; i<numCateg3; i++) {
					sum += gradesInputR.nextDouble();
				}
				averageCateg3 = sum/(double)numCateg3;
			}
			//If the category doesn't match Projects, Quizzes, or Exams, and it isn't a digit, then the program skips it (doesn't read it)
			else if(Character.isLetter(inputS.charAt(0))) {
				System.out.println("The category " + inputS+" doesn't match any category name in gradeconfig.txt. I skip it. ");	
			}
		}
		if(averageCateg1 ==0.0) {
			System.out.printf("\nStudent: %s %s\nCourse: %s\n\nCategory results:\n", firstName, lastName, className);
			//System.out.println("("+weightProj + "%) average: "+ String.format(" %.2f", averageCateg1));
			System.out.println("  "+categ2Name + " ("+ weightQuizzes+"%) average: " + String.format("%.2f", averageCateg2));
			System.out.println("  "+categ3Name + " ("+ weightExams+"%) average: " + String.format("%.2f", averageCateg3)+"\n");
		}
		else if(averageCateg1 ==0.0) {
				System.out.printf("\nStudent: %s %s\nCourse: %s\n\nCategory results:\n  %s ", firstName, lastName, className, categ1Name);
				System.out.println("("+weightProj + "%) average: "+ String.format(" %.2f", averageCateg1));
				//System.out.println("  "+categ2Name + " ("+ weightQuizzes+"%) average: " + String.format("%.2f", averageCateg2));
				System.out.println("  "+categ3Name + " ("+ weightExams+"%) average: " + String.format("%.2f", averageCateg3)+"\n");
			}
		else if(averageCateg1 ==0.0) {
			System.out.printf("\nStudent: %s %s\nCourse: %s\n\nCategory results:\n  %s ", firstName, lastName, className, categ1Name);
			System.out.println("("+weightProj + "%) average: "+ String.format(" %.2f", averageCateg1));
			System.out.println("  "+categ2Name + " ("+ weightQuizzes+"%) average: " + String.format("%.2f", averageCateg2));
			//System.out.println("  "+categ3Name + " ("+ weightExams+"%) average: " + String.format("%.2f", averageCateg3)+"\n");
		}
		else {
			System.out.printf("\nStudent: %s %s\nCourse: %s\n\nCategory results:\n  %s ", firstName, lastName, className, categ1Name);
			System.out.println("("+weightProj + "%) average: "+ String.format(" %.2f", averageCateg1));
			System.out.println("  "+categ2Name + " ("+ weightQuizzes+"%) average: " + String.format("%.2f", averageCateg2));
			System.out.println("  "+categ3Name + " ("+ weightExams+"%) average: " + String.format("%.2f", averageCateg3)+"\n");
			
		}
		//Category summary printed to the screen
		
		gradesInputR.close();
		//The program asks the user to enter whether he wants to apply +/- grading	
		Scanner keyboard = new Scanner(System.in);
		char answer = 'y';
		do {
			System.out.print("Apply +/- grading? (Y/N) ");
			inputS = keyboard.nextLine();
			answer = inputS.charAt(0);
		}while(answer!='y'&&answer!='Y'&& answer!='N'&& answer!='n');
		//Calculate overallAverage
		overallAverage = averageCateg1*weightProj/100 + averageCateg2*weightQuizzes/100 + averageCateg3*weightExams/100;
		//Apply +/- grading, if enabled, and get the letter grade
		if(answer == 'y'|| answer == 'Y') {
			if(overallAverage >=98.0) {
				plusMinusGrade = "A+";
				regularGrade="A";
			}
			else if(overallAverage >92.0) {
				plusMinusGrade = "A";
				regularGrade = "A";
			}
			else if(overallAverage >=90.0) {
				plusMinusGrade = "A-";
				regularGrade = "A";
			}
			else if(overallAverage >=88.0) {
				plusMinusGrade = "B+";
				regularGrade = "B";
			}
			else if(overallAverage >82.0) {
				plusMinusGrade = "B";
				regularGrade = "B";
			}
			else if(overallAverage >=80.0) {
				plusMinusGrade = "B-";
				regularGrade = "B";
			}
			else if(overallAverage >=78.0) {
				plusMinusGrade = "C+";
				regularGrade = "C";
			}
			else if(overallAverage >72.0) {
				plusMinusGrade = "C";
				regularGrade = "C";
			}
			else if(overallAverage >=70.0) {
				plusMinusGrade = "C-";
				regularGrade = "C";
			}
			else if(overallAverage >=68.0) {
				plusMinusGrade = "D+";
				regularGrade = "D";
			}
			else if(overallAverage >62.0) {
				plusMinusGrade = "D";
				regularGrade = "D";
			}
			else if(overallAverage >=60.0) {
				plusMinusGrade = "D-";
				regularGrade = "D";
			}
			else if(overallAverage <60.0) {
				plusMinusGrade = "F";
				regularGrade = "F";
			}//Overall numeric average and letter grade displayed
			System.out.printf("\nOverall numeric average: %.2f\nBase letter grade: %s\nFinal letter grade: %s\n", overallAverage, regularGrade, plusMinusGrade);
			
			
		}
		else {
			if(overallAverage >=90.0) {
				regularGrade = "A";
			}
			else if(overallAverage >=80.0) {
				regularGrade = "B";
			}
			else if(overallAverage >=70.0) {
				regularGrade = "C";
			}
			else if(overallAverage >=60.0) {
				regularGrade = "D";
			}
			else if(overallAverage <60.0) {
				regularGrade = "F";
			}//Overall numeric average and letter grade displayed
			System.out.printf("\nOverall numeric average: %.2f\nBase letter grade: %s\n", overallAverage, regularGrade);
		}
		//Write the summary to the file grades_report.txt
		PrintWriter gradesOutput = new PrintWriter("grades_report.txt");
		if(answer == 'y'|| answer =='Y') {
			gradesOutput.println(String.format("Student: %s %s\nCourse: %s\nOverall numeric average: "
					+ "%.2f\nBase letter grade: %s\nFinal letter grade: %s\nDefault configuration used: %b", 
				firstName, lastName, className, overallAverage, regularGrade, plusMinusGrade, defaultConfigUsed));
		}
		else {
			gradesOutput.println(String.format("Student: %s %s\nCourse: %s\nOverall numeric average: "
					+ "%.2f\nFinal letter grade: %s\nDEfault configuration used: %b", 
					firstName, lastName, className, overallAverage, regularGrade, defaultConfigUsed));
		}
		//Close all the open resources, display the final message, and exit the program
		gradesOutput.close();
		keyboard.close();
		System.out.print("\nSummary written to grades_report.txt\nProgram complete. Goodbye!\n\nProgrammer: Alexander Zlodorev");
	}
}