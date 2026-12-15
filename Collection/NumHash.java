public class NumHash{
    public static void main(String args[]){
        int[] arr = {5, 6, 5, 6, 9, 6};

        // 1. Precompute frequencies in a hash array
        // Size is maxElement + 1 (here maxElement is 9, so size 10)
        int[] hashTable = new int[10];
        for (int num : arr) {
            hashTable[num]++;
        }

        // 2. Answer queries in O(1) time
        int[] queries = {5, 6, 9, 3};
        for (int q : queries) {
            System.out.println(q + " appears " + hashTable[q] + " times");
        }
    }
}
