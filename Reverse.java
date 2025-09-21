import java.util.Scanner;

class Reverse{
    public static void main(String[]args){
       int count =0;
        Scanner sc=new Scanner (System.in);
        System.out.println("Enter size of array");
        int n=sc.nextInt();
        int arr[]=new int[n];
        System.out.println("enter the elements : ");
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
            }
            for (int i=n-1;i>=0;i--){
                System.out.print(arr[i]);
            }
    }
}
