import java.util.Scanner;
    public static void main(String[] args){
        int arr[]=new int[5];    
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the 5 array element:");
        for(i=0;i<5;i++){
            arr[i]=sc.nextInt();
        }
        max=arr[0];
        min=arr[0];
        for(i=0;i<5;i++){
            if(arr[i]>max)
            {
                max=arr[i];
            }
            else if(arr[i]<min){
                min=arr[i];
        }
    }
        System.out.println("Enter the max value:" +max);
        System.out.println("Enter the min value:" +min);
    }

