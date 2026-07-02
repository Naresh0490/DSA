package com.searching;

import java.util.Scanner;

public class BinarySearch {

	public static void main(String[] args) 
	{
		Scanner scanner = new Scanner(System.in);
		int N =scanner.nextInt();
		int [] arr = new int[N];
		for(int i=0;i<arr.length;i++)
		{
			arr[i]=scanner.nextInt();
		}
		int k=scanner.nextInt();
		int res = binarySearch(arr,k);
		System.out.println(res);
	}
	public static int binarySearch(int [] arr,int k)
	{
		int l=0,r=arr.length-1;
		while(l<=r)
		{
			int mid=(l+r)/2;
			if(arr[mid]==k)
			{
				return mid;
			}
			else if(arr[mid]<k)
			{
				l=mid+1;
			}
			else
			{
				r=mid-1;
			}
		}
		return -1;
	}

}
