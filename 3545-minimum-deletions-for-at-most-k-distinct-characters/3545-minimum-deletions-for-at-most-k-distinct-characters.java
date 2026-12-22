class Solution {
    public int minDeletion(String s, int k) {
        int[] hash = new int[26];

        for(int i = 0; i < s.length(); i++){
            hash[s.charAt(i)- 'a']++;
        }
        Arrays.sort(hash);
        int sum = 0;
        for(int i = 0; i < 26-k; i++){
            sum += hash[i];
        }
        return sum;

        
    }
}