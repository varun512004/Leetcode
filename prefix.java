public class prefix {
    public static String longestCommonPrefix(String[] strs) {
        String prefix = strs[0];
        for (int i = 0; i < strs.length; i++) {
            while (!strs[i].startsWith(prefix)) {
                prefix = prefix.substring(0, prefix.length() - 1);
                if (prefix.isEmpty()) {
                    return "";
                }
            }
        }
        return prefix;
    }
    public static void main(String args[]) {
        // String strs[] = {"flower","flow","flight"};
        String strs[] = {"dog","racecar","car"};
        System.out.println("Longest common prefix: \"" + longestCommonPrefix(strs) + "\"");
    }
}
