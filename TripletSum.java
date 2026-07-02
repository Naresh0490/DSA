package com.twoPointer;

import java.util.Scanner;

public class TripletSum {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int target=scanner.nextInt();
		triplet(arr,target);
	}
	public static void triplet(int [] arr,int target)
	{
		boolean found=false;
		for(int i=0;i<arr.length-2;i++)
		{
			int left=i+1;
			int right=arr.length-1;
			while(left<right)
			{
				int sum=arr[i]+arr[left]+arr[right];
				if(sum==target)
				{
					System.out.println(arr[i]+" "+arr[left]+" "+arr[right]);
					left++;
					right--;
					found=true;
				}
				else if(sum<target)
				{
					left++;
				}
				else
				{
					right--;
				}
			}
			
		}
		if(!found)
		{
			System.out.println("Pairs Not found");
		}
	}

}
