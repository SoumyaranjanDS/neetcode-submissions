class Solution {
    public static void findPrevMinElements(int[] heights, int[] prevMin) {
        Deque<Integer> stack = new ArrayDeque<>();

        // ITERATE ON HEIGHTS AND ACCORDINGLY POP THE ELEMENT AND
        // UPDATE PREVMIN AND PUSH INTO STACK

        for (int i = 0; i < heights.length; i++) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }

            prevMin[i] = stack.isEmpty() ? -1 : stack.peek();

            stack.push(i);
        }
    }

    public static void findNextMinElements(int[] heights, int[] nextMin) {
        Deque<Integer> stack = new ArrayDeque<>();

        // ITERATE ON HEIGHTS AND ACCORDINGLY POP THE ELEMENT AND
        // UPDATE NEXTMIN AND PUSH INTO STACK

        for (int i = heights.length - 1; i >= 0; i--) {
            while (!stack.isEmpty() && heights[stack.peek()] >= heights[i]) {
                stack.pop();
            }

            nextMin[i] = stack.isEmpty() ? heights.length : stack.peek();

            stack.push(i);
        }
    }

    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        int[] prevMin = new int[n];
        int[] nextMin = new int[n];

        findPrevMinElements(heights, prevMin);
        findNextMinElements(heights, nextMin);

        int maxArea = -1;

        for (int i = 0; i < n; i++) {
            int width = nextMin[i] - prevMin[i] - 1;

            int area = heights[i] * width;

            maxArea = Math.max(maxArea, area);
        }
        return maxArea;
    }
}
