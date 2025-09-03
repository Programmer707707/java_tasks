import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter numbers separated by spaces:");
        String input = sc.nextLine();

        System.out.println("Enter a target number:");
        int target = sc.nextInt();

        String[] draft = input.split(" ");

        int[] nums = new int[draft.length];
        for (int i = 0; i < draft.length; i++) {
            nums[i] = Integer.parseInt(draft[i]);
        }

        int x = 0, y = 0;
        boolean found = false;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] + nums[j] == target) {
                    x = nums[i];
                    y = nums[j];
                    found = true;
                    break; 
                }
            }
            if (found) break;
        }

        if (found) {
            System.out.println("Result: " + x + "+" + y + "=" + target);
        } else {
            System.out.println("No two numbers found that sum to " + target);
        }

        sc.close();
    }
}