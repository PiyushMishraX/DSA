class Solution {
    public List<Integer> getRow(int rowIndex) {
        List<Integer> row = new ArrayList<>();
        long currentVal = 1; 
        row.add(1);

        for (int i = 1; i <= rowIndex; i++) {
            currentVal = currentVal * (rowIndex - i + 1) / i;
            row.add((int) currentVal);
        }

        return row;
    }
}