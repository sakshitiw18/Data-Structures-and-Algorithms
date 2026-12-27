class Solution {
    public int findMinDifference(List<String> timePoints) {
        List<Integer> list = new ArrayList<>();

        for (String time : timePoints) {
            int h = Integer.parseInt(time.substring(0, 2));
            int m = Integer.parseInt(time.substring(3));
            list.add(h * 60 + m);
        }

        Collections.sort(list);

        int min = 1440;

        for (int i = 1; i < list.size(); i++) {
            min = Math.min(min, list.get(i) - list.get(i - 1));
        }

        min = Math.min(min, 1440 - list.get(list.size() - 1) + list.get(0));

        return min;
    }
}