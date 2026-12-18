package two_pointers.medium;

public class ContainerWithMostWater {

    public int maxArea(int[] heights) {

        int largestArea = 0;
        int i = 0;
        int j = heights.length-1;

        while (j>i) {

            int height = Integer.min(heights[i], heights[j]);
            int width = j-i;
            int area = height * width;

            if (area > largestArea) largestArea = area;

            if (heights[i] <= heights[j]) {
                i++;
            } else if (heights[i] >= heights[j]) {
                j--;
            }

        }

        return largestArea;

    }

}
