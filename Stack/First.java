import java.util.*;
public class First {
    public static void main(String[] args) {
        int[] arr=new int[5];
        System.out.println("enter 5 values :");
        Scanner sc=new Scanner(System.in);
       

        for(int i=0;i<5;i++){
            System.out.print("Enter element "+(i+1));
            arr[i]=sc.nextInt();
        }
        System.out.println("Enter search element : ");//display message
        int searchElement=sc.nextInt();//input Inter

        for(int i=0;i<5;i++){
            if(arr[i]==searchElement){
                System.out.println("Element found");
                return;
            }else{
                System.out.println("not found !");
            }
        }
        
    }
}
