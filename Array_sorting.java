import java.util.Scanner;

public class Array_sorting{
public static void main(String[]args){
    int i,j,temp;
    int arr[]=new int[5];
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the 5 array");
    for(i=0;i<5;i++)
    {
        arr[i]=sc.nextInt();
    }
    for(i=0;i<5;i++)
        for(j=0;j<5;j++)
    {
        if(arr[i]<arr[j])
        {
            temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
        }
    }
    System.out.println("sorted array:");
for(i=0;i<5;i++){
    System.out.println(arr[i]);
}
}
}