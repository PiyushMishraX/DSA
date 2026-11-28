
class Solution {
    public String[] findRelativeRanks(int[] score) {
        int n = score.length;
        
        Integer[] indices = new Integer[n];
        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }
        
      
        Arrays.sort(indices, (a, b) -> Integer.compare(score[b], score[a]));
        
        String[] result = new String[n];
        String[] medals = {"Gold Medal", "Silver Medal", "Bronze Medal"};
        
        
        for (int i = 0; i < n; i++) {
            if (i < 3) {
                result[indices[i]] = medals[i];
            } else {
                result[indices[i]] = String.valueOf(i + 1);
            }
        }
        
        return result;
    }
}
