class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
       
         boolean[] isOn = new boolean[101];

        // Toggle each bulb
        for (int bulb : bulbs) {
            isOn[bulb] = !isOn[bulb];
        }

        List<Integer> ans = new ArrayList<>();

        // Collect bulbs that are ON
        for (int i = 1; i <= 100; i++) {
            if (isOn[i]) {
                ans.add(i);
            }
        }

        return ans;
    }
}