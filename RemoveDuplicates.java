package com.twoPointer;

import java.util.Scanner;

public class RemoveDuplicates {

	public static void main(String[] args)
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int index = removeDuplicates(arr);
		for(int i=0;i<index;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}
	public static int removeDuplicates(int [] arr)
	{
		int i=0;
		for(int j=1;j<arr.length;j++)
		{
			if(arr[i]!=arr[j])
			{
				i++;
				arr[i]=arr[j];
			}
		}
		return i+1;
	}

}
