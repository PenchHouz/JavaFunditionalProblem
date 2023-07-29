
package comp1110.lab2;

public class CountEvens {

    public static int countEvens(int[] nums) {
	int count = 0;
	for (int i : nums){
	    count += (i % 2 == 0 ? 1 : 0);
	}
	return count;
    }

    public static void main(String[] args) {
	// First test case, works correctly
	int[] array1 = {0,1,2,3,4,5,6,7,8,9};
	System.out.println("array1 has " + countEvens(array1) + " even numbers");

	// Second test case, wrong answer!
	int[] array2 = {0,1,2,3,4,5,6,7,8,9,10};
	System.out.println("array2 has " + countEvens(array2) + " even numbers");
    }

}
