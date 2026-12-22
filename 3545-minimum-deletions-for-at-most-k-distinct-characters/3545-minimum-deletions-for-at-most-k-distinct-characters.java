class Solution {
    public int minDeletion(String s, int k) {
        HashMap <Character,Integer> map  = new HashMap<>();
        int ans = 0;
        for(int i = 0;i<s.length();i++){
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }

        int x = map.size()-k;

        ArrayList <Integer> list = new ArrayList<>(map.values());

        Collections.sort(list);
        
        for(int i = 0;i<x;i++){
            ans += list.get(i);
        }

        return ans;
    }
}