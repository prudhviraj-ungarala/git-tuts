package array_1;

import java.util.Scanner;

public class Reverse { 
	public static  int[] reverse(int []arr)
	{
		int[] arr2=new int[arr.length];
		int index=0;
		for(int i=arr.length-1;i>=0;i--)
		{
			arr2[index++]=arr[i];
		}
		return arr2;
	}
	public static void toArray(int[] arr)
	{ 
		System.out.print("[");
		  
		for(int i=0;i<=arr.length-1;i++)
		{
			if(i<=arr.length-2)
			System.out.print(arr[i]+",");
			else
				System.out.print(arr[i]);
			  
		}
		System.out.print("]");
		System.out.println();
	}
   public static void main(String[] args) {
	 Scanner sc=new Scanner(System.in);
	 System.out.println("enter the size of array");
	 int size=sc.nextInt();
	 int[] arr=new int[size];
	 for(int i=0;i<=arr.length-1;i++)
	 {
		System.out.println("Enter the element in"+i+"th index of array" );
		 arr[i]=sc.nextInt();
	 }
	toArray(arr);
	toArray(reverse(arr));
	
	 
   }
}
