import java.util.Scanner;

public class WeightConverter {
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        double weight;
        double newWeight;
        int choice;

        System.out.println("1: Convert lbs to kgs");
        System.out.println("2: Conver kgs to lbs");
        
        System.out.print("Choose an option:  ");
        choice = scanner.nextInt();

        if(choice == 1){
            System.out.print("Enter the weight:  ");
            weight = scanner.nextDouble();
            newWeight = weight * 0.453592;
            System.out.println("Your new weight is " + newWeight);
        }
        else if(choice == 2){
            System.out.print("Enter the weight:  ");
            weight = scanner.nextDouble();
            newWeight = weight * 2.20462;
            System.out.println("Your new weight is " + newWeight);
        }
        else{
            System.out.println("Not a valid input.");
        }

        scanner.close();
    }
}