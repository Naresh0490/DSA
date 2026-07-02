package com.twoPointer;

import java.util.Arrays;
import java.util.Scanner;

public class MoveZeros {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr1 = new int[N];
		for(int i=0;i<arr1.length;i++)
		{
			arr1[i]=scanner.nextInt();
		}
		moveZeros(arr1);
		
	}
	public static void moveZeros(int [] arr)
	{
		int i=0;
		for(int j=0;j<arr.length;j++)
		{
			if(arr[j]!=0)
			{
				int temp=arr[j];
				arr[j]=arr[i];
				arr[i++]=temp;
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
