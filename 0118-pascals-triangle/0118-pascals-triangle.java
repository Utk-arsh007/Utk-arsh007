class Solution {


    public List<Integer> generateRow(int row){
        int ans = 1;
        List<Integer> ansRow = new ArrayList<>();
        ansRow.add(1);
        for(int col = 1;col<row;col++){
            ans = ans*(row-col);
            ans = ans/col;
            ansRow.add(ans);
        }
        return ansRow;
    }

    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> Ans = new ArrayList<>();
        for(int i = 1;i<=numRows;i++){
            Ans.add(generateRow(i));
        }
        return Ans ;
    }
}