package com.twoPointer;

import java.util.Scanner;

public class PairSum {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int target=scanner.nextInt();
		pairSum(arr,target);
	}
	public static void pairSum(int [] arr,int target)
	{
		boolean found=false;
		for(int i=0;i<arr.length;i++)
		{
			int left=i;
			int right=arr.length-1;
			while(left<right)
			{
				int sum=arr[left]+arr[right];
				if(sum==target)
				{
					System.out.println(arr[left]+" "+arr[right]);
					found=true;
					left++;
					right--;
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
			System.out.println("Pairs not found");
		}
	}

}
