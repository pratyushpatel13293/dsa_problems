class Solution {
    ArrayList<Integer> removeDuplicates(int[] arr) {
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : arr) {
            if (result.isEmpty() || result.get(result.size() - 1) != num) {
                result.add(num);
            }
        }

        return result;
    }
}
