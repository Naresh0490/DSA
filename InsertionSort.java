package com.sorting;

import java.util.Scanner;

public class InsertionSort {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		insertionSort(arr);
	}
	public static void insertionSort(int [] arr)
	{
		for(int i=1;i<arr.length;i++)
		{
			int temp=arr[i];
			int j=i-1;
			while(j>=0 && arr[j]>temp)
			{
				arr[j+1]=arr[j];
				j--;
			}
			arr[j+1]=temp;
		}
		for(int i=0;i<arr.length;i++)
		{
			System.out.print(arr[i]+" ");
		}
	}

}
