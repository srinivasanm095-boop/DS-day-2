import java.util.Scanner;
public class Hero8 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int negative=0,positive=0,zero=0;
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        
        if(arr[i]>0){
            positive++;
        }
        else if(arr[i]<0){
            negative++;
        }
        else{
            zero++;
        }
        }
        System.out.println("positive number:"+positive);
        System.out.println("negative number:"+negative);
        System.out.println("number of zero:"+zero);
    }
    
}
