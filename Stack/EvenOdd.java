import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int EvenCount,OddCount;
        EvenCount=0;
        OddCount=0;

        System.out.println("Enter 5 values !");
        int[] arr=new int[5];
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }

        for(int t=0;t<5;t++ ){
            int value=arr[t];
            if(value%2==0){
                
                EvenCount++;
            }else{
                OddCount++;
            }
        }
        System.out.println("Hii git");
        System.out.println("Total  "+EvenCount+" total odd "+OddCount);


    }
}
