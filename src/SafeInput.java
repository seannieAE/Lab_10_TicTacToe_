import java.util.Scanner;
public class SafeInput {
    public static int getRangedInt(Scanner in, String prompt, int low, int high){
        int result=0;
        boolean done=false;
        do{
            System.out.println(prompt);
            if(in.hasNextInt()){
                result=in.nextInt();
                in.nextLine();
                if(result>=low && result <=high){
                    done=true;
                }
                else{
                    System.out.println("Sorry, you must enter a number between "+low+" and "+high);
                }
            }
            else{
                in.nextLine();
                System.out.println("Sorry, you must enter a number between "+low+" and "+high);
            }

        }while(!done);

        return result;
    }
}
