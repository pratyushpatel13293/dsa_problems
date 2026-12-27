class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;

        Integer[] indexes = new Integer[n];

        for (int i = 0; i < n; i++) {
            indexes[i] = i;
        }

        Arrays.sort(indexes, (a, b) -> Integer.compare(score[b], score[a]));

        String[] result = new String[n];

        for (int i = 0; i < n; i++) {
            int index = indexes[i];

            if (i == 0) {
                result[index] = "Gold Medal";
            } else if (i == 1) {
                result[index] = "Silver Medal";
            } else if (i == 2) {
                result[index] = "Bronze Medal";
            } else {
                result[index] = String.valueOf(i + 1);
            }
        }

        return result;
    }
}