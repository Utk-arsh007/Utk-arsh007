class Solution {
    public List<Integer> getRow(int rowIndex) {
        List <Integer> res = new ArrayList<>();
        long ans = 1;
        res.add(1);
        for(int col = 1;col<rowIndex+1;col++){
            ans = ans * (rowIndex+1-col);
            ans = ans/col;
            res.add((int)ans);
        }
        return res;
    }
}