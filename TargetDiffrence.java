package com.twoPointer;

import java.util.Arrays;
import java.util.Scanner;

public class TargetDiffrence {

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
		targetDifference(arr,target);
		
	}
	public static void targetDifference(int [] arr,int target)
	{
		Arrays.sort(arr);
		int left=0,right=1;
		boolean found=false;
		while(left<right && right<=arr.length-1)
		{
			int sum=arr[right]-arr[left];
			if(sum==target)
			{
				System.out.println(arr[left]+" "+arr[right]);
				found=true;
				left++;
				right++;
			}
			else if(sum<target)
			{
				left++;
			}
			else
			{
				right++;
			}
		}
		if(!found)
		{
			System.out.println("Pairs not found");
		}
		
	}

}
