class Solution {
    static boolean possible(int[] piles, int h, int speed) {
        long hours = 0;

        for (int pile : piles) {
            hours += pile / speed;
            if (pile % speed != 0) {
                hours++;
            }
        }
        return hours <= h;
    }

    public int minEatingSpeed(int[] piles, int h) {
        int n = piles.length;
        int start = 1;
        int end = -1;
        int ans = 0;

        for (int pile : piles) {
            end = Math.max(end, pile);
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (possible(piles, h, mid)) {
                ans = mid;
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return ans;
    }
}
