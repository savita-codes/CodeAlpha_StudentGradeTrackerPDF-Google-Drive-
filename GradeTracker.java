import java.util.ArrayList;
import java.util.Scanner;
public class GradeTracker {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        ArrayList<Double> grades = new ArrayList<>();

        System.out.println("---Student Grade Tracker---");
        System.out.println("Enter Students Marks (for stop type -1): ");
        while(true){
            System.out.print("Enter Marks: ");
            double grade = sc.nextDouble();

            if(grade == -1){
                break;
            }
            if(grade<0 || grade>100){
                System.out.println("Please enter marks between 0 to 100. ");
            }else{
                grades.add(grade);
            }
        }
        if(!grades.isEmpty()){
            double total= 0;
            double highest = grades.get(0);
            double lowest= grades.get(0);

            for(double g : grades){
                total +=g;

                if(g>highest){
                    highest=g;
                }
                if(g<lowest){
                    lowest=g;
                }
            }
            double average =total / grades.size();

            System.out.println("\n--- Summary Report ---");
            System.out.println("Total Students: "+grades.size());
            System.out.println("Average Score: "+average);
            System.out.println("Highest Score: "+highest);
            System.out.println("Lowest Score: "+lowest);
        }else{
            System.out.println("the data is not inserted yet.");
        }
        sc.close();
    }
    
}
