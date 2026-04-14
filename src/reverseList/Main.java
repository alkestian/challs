package reverseList;

import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		ArrayList<Integer> nums = new ArrayList<>();
		nums.add(12);
		nums.add(89);
		nums.add(99);
		System.out.println(nums.toString());
		reverse(nums);
		System.out.println(nums.toString());

	}

	public static ArrayList<Integer> reverse(ArrayList<Integer> arrList) {
		if (arrList.size() < 2) {
			System.out.println("Reached base");
			return arrList;
		}

		Integer firstItem = arrList.remove(0);
		
		System.out.println("Current list: " + arrList.toString());
		
		reverse(arrList);
		
		System.out.println("Current list: " + arrList.toString());
		
		arrList.add(firstItem);
		
		return arrList;
	}
}
