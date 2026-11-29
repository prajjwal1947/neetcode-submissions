class Solution {
      public int minEatingSpeed(int[] piles, int h) {

            int start = 1;
            int minHours = Integer.MAX_VALUE;
            int maxNum = 0;

            for (int i = 0; i < piles.length; i++) {
                maxNum = Math.max(maxNum, piles[i]);
            }

            int end = maxNum;

            while (start <= end) {

                int mid = start + (end - start) / 2;

                if (totalHours(piles, mid) <= h) {
    minHours = Math.min(mid, minHours);
    end = mid - 1;
} else {
    start = mid + 1;
}
            }

            return minHours;
        }

       public long totalHours(int[] piles, int rate) {

    long hour = 0;

    for (int i = 0; i < piles.length; i++) {
        hour += (piles[i] + (long) rate - 1) / rate;
    }

    return hour;
}
}
