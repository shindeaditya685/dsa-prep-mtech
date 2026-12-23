import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
    static void bubbleSort(int[] nums) {
        int n = nums.length;
        
        boolean flag;
        
        for (int i = 0; i < n - 1; i++) {
            flag = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (nums[j] > nums[j + 1]) {
                    int temp = nums[j];
                    nums[j] = nums[j + 1];
                    nums[j + 1] = temp;
                    flag = true;
                }
            }
            if (!flag) {
                break;
            }
        }
    }
    
    static void insertionSort(int[] nums) {
        int n = nums.length;
        for (int i = 1; i < n; i++) {
            int key = nums[i];
            int j = i - 1;
            
            while (j >= 0 && nums[j] > key) {
                nums[j + 1] = nums[j];
                j--;
            }
            nums[j + 1] = key;
        }
    }
    
    static void selectionSort(int[] nums) {
        int n = nums.length;
        int i = 0;
        while (i < n - 1) {
            int minIndex = i;
            int j = i + 1;
            while (j < n) {
                if (nums[j] < nums[minIndex]) {
                    minIndex = j;
                }
                j++;
            }
            int temp = nums[i];
            nums[i] = nums[minIndex];
            nums[minIndex] = temp;
            i++;
            
        }
    }
    
    static int ternarySearch(int[] nums, int low, int high, int key) {
        if (low > high) {
            return -1;
        }

    
        
        int mid1 = low + (high - low) / 3;
        int mid2 = high - (high - low) / 3;
        
        if (nums[mid1] == key) {
            return mid1;
        } 
        if (nums[mid2] == key) {
            return mid2;
        } 
        
        if (key < nums[mid1]) {
            return ternarySearch(nums, low, mid1 - 1, key);
        } else if (key > nums[mid2]) {
            return ternarySearch(nums, mid2 + 1, high, key);
        } else {
            return ternarySearch(nums, mid1 + 1, mid2 - 1, key);
        }
        
       
    }
    
    static int partition(int[] nums, int left, int right) {
        int pivot = nums[right];
        int i = left - 1;
        
        for (int j = left; j < right; j++) {
            if (nums[j] <= pivot) {
                i++;
                int temp = nums[i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
        }
        
        int temp = nums[i + 1];
        nums[i + 1] = nums[right];
        nums[right] = temp;
        
        return i + 1;
    }
    
    static void quickSort(int[] nums, int left, int right) {
        if (left < right) {
            int pivotIndex = partition(nums, left, right);
            
            quickSort(nums, left, pivotIndex - 1);
            quickSort(nums, pivotIndex + 1, right);
        }
    }
    
    static void mergeSort(int[] nums, int start, int end) {
        if (start < end) {
            int mid = start + (end - start) / 2;
            
            mergeSort(nums, start, mid);
            mergeSort(nums, mid + 1, end);
            merge(nums, start, mid, end);
        
        }
    }
    
    static void merge(int[] nums, int start, int mid, int end) {
        int i = start;
        int j = mid + 1;
        int k = 0;
        int[] temp = new int[end - start + 1];
        while (i <= mid && j <= end) {
            if (nums[i] <= nums[j]) {
                temp[k++] = nums[i++];
            } else {
                temp[k++] = nums[j++];
            }
        }
        
        while (i <= mid) {
            temp[k++] = nums[i++];
        }
        
        while (j <= end) {
            temp[k++] = nums[j++];
        }
        
        for (i = start; i <= end; i++) {
            nums[i] = temp[i - start];
        }
    }
    
    static int fibonnaciSeries(int n) {
        if (n < 0) {
            return -1;
        }
        if (n <= 1) {
            return n;
        }
        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        
        for (int i = 2; i <= n; i++) {
            dp[i] = dp[i - 1] + dp[i - 2];
        }
        
        return dp[n];
    }
    
     
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		int[] nums = {5, 6, 1, 10, 2, 11};
		
// 		System.out.print("Before sorting: ");
// 		System.out.println(Arrays.toString(nums));
// 		System.out.print("After sorting: ");
// 		selectionSort(nums);
// 		System.out.println(Arrays.toString(nums));
		
// 		int index = ternarySearch(20);
// 		System.out.println(index);

        // mergeSort(nums, 0, nums.length - 1);
        // System.out.println(Arrays.toString(nums));
        
        int n = 5;
        System.out.println(fibonnaciSeries(n));
		
		

	}
}
