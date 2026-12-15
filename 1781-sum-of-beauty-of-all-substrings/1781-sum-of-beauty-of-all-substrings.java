
class Solution {
    public int beautySum(String s) {

        int sum = 0;

        for (int i = 0; i < s.length(); i++) {

            HashMap<Character, Integer> map = new HashMap<>();

            for (int j = i; j < s.length(); j++) {

                char ch = s.charAt(j);

                map.put(ch, map.getOrDefault(ch, 0) + 1);

                int maxFreq = Integer.MIN_VALUE;
                int minFreq = Integer.MAX_VALUE;

                for (int freq : map.values()) {

                    maxFreq = Math.max(maxFreq, freq);
                    minFreq = Math.min(minFreq, freq);

                }

                sum += maxFreq - minFreq;
            }
        }

        return sum;
    }
}
