import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int T = sc.nextInt();
        int correct=0;
        while(T!=0){
            int c_one = 0;
            for(int i=1; i<=3; i++){
                int input = sc.nextInt();
                if(input==1)
                    c_one++;
            }
            if (c_one >= 2)
                correct++;
            T--;
        }
        System.out.println(correct);
    }
    
}
