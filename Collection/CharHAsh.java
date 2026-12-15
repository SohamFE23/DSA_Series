public class CharHAsh{
    public static void main(String args[]){
        String s = "abracadabra";

        // 1. Precompute frequencies using relative ASCII index (ch - 'a')
        int[] hash = new int[26];
        for (int i = 0; i < s.length(); i++) {
            hash[s.charAt(i) - 'a']++;
        }

        // 2. Answer queries in O(1) time
        char[] queries = {'a', 'b', 'r', 'z'};
        for (char q : queries) {
            System.out.println("'" + q + "' appears " + hash[q - 'a'] + " times");
        }
    }
}

