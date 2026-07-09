// import java.util.*;
public class trappedRainwater {
    public static int trappedWater(int height[], int width[]) {
        int n = height.length;

        //find left max bar --> array
        int leftMax[] = new int[n];
        leftMax[0] = height[0];
        for (int i = 1; i < n; i++) {
            leftMax[i] = Math.max(height[i], leftMax[i - 1]);
        }
        // System.out.println(Arrays.toString(leftMax));

        //find right max bar --> array
        int rightMax[] = new int[n];
        rightMax[n - 1] = height[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            rightMax[i] = Math.max(height[i], rightMax[i + 1]);
        }
        // System.out.println(Arrays.toString(rightMax));

        int water = 0;
        //loop
        for (int i = 0; i < n; i++) {
            int waterLvl = Math.min(leftMax[i], rightMax[i]); //min(leftmax bar, rightmax bar)
            water += (waterLvl - height[i]) * width[i]; //trapped water = (waterlevel - height) * width;
        }

        return water;
    }
    public static void main (String args[]) {
        int height[] = {4, 2, 0, 6, 3, 2, 5};
        int width[] = {1, 2, 3, 4, 5, 6, 7};
        System.out.println("The Trapped Rain Water is: " + trappedWater(height, width) + ".");
        
        // Test with different widths
        int height2[] = {3, 0, 2, 0, 4};
        int width2[] = {1, 3, 1, 2, 1};
        System.out.println("The Trapped Rain Water for another building is: " + trappedWater(height2, width2) + ".");
    }
}