class Solution {
    public char findTheDifference(String s, String t) {
        List<Character> ch = new ArrayList<>();

        for (int i = 0; i < t.length(); i++) {
            ch.add(t.charAt(i));
        }

        for (int i = 0; i < s.length(); i++) {
            ch.remove(Character.valueOf(s.charAt(i)));
        }

        return ch.get(0);
    }
}