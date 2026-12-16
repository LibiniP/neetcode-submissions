class Solution {
    public boolean isPalindrome(String s) {
        StringBuilder nstr = new StringBuilder();
        for (int i = 0; i < s.length(); i++)
         {
            char ch = s.charAt(i);

            if (Character.isLetterOrDigit(ch)) 
            {
                nstr.append(Character.toLowerCase(ch));
            }
         }
         String original = nstr.toString();
         String reversed = nstr.reverse().toString();
         return original.equals(reversed);
    }
}