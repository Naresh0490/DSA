package com.searching;

import java.util.Scanner;

public class LinearSearch {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N=scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int k=scanner.nextInt();
		int res = linearSearch(arr,k);
		System.out.println(res);
	}
	public static int linearSearch(int [] arr,int k)
	{
		for(int i=0;i<arr.length;i++)
		{
			if(arr[i]==k)
			{
				return i;
			}
		}
		return -1;
	}

}
