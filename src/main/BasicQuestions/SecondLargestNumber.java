package src.main.BasicQuestions;

import java.util.Arrays;

//Program to find second-largest element in an array
public class SecondLargestNumber {
    static void main() {
        int[] nums = {123,567,943,627,398};

        //Using Arrays sort method
        Arrays.sort(nums);
//        System.out.println(Arrays.toString(nums));
        int position = nums.length - 2;
        System.out.println("Second largest element is: "+nums[position]);

        //Without using built in methods

        int largest = Integer.MIN_VALUE;
        int seclargest = Integer.MIN_VALUE;

        for(int i=0;i<nums.length;i++){
            if(nums[i] > largest){
                seclargest = largest;
                largest = nums[i];
            } else if (nums[i] > seclargest && nums[i]!=largest) {
                seclargest = nums[i];
            }
        }
        System.out.println("First largest number: "+largest);
        System.out.println("Second largest number: "+seclargest);

        // find sec highest num using streams
       int[] numbers = {123,567,943,627,398};

      Integer ans = Arrays.stream(numbers)
              .boxed()   // onverts IntStream to Stream<Integer>
              .distinct()  // remove duplicate
              .sorted(Comparator.reverseOrder())
              .skip(1)
              .findFirst()
              .orElseThrow();

        System.out.println(ans);

    }
}
