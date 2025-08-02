package collectionFramework;

import java.util.*;

public class ArrayList {

	public static void main(String[] args) {
		
		 Integer[] a = {3,4,5,6,7,8,9};
		 
		List<Integer> list = Arrays.asList(a);
		
		int[] arr = {3,4,5,6};
		System.out.println(arr.length);
		
		int [] b = arr.clone();
		System.out.println(b[0]);
		
		String str = arr.toString();
		System.out.println(str.charAt(2));
		
		int length = arr.length;
		
		Arrays.fill(arr, 34);
		System.out.println(arr.length);
		System.out.println(arr[2]);
		
		 Arrays.sort(arr);
		System.out.println();		
	}
}
