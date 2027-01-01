class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < operations.length; i++) {

            if (operations[i].equals("C")) {
                st.pop();
            }
            else if (operations[i].equals("D")) {
                int prev = st.peek();
                st.push(prev * 2);
            }
            else if (operations[i].equals("+")) {
                int last = st.peek();
                int secondLast = st.get(st.size() - 2);
                st.push(last + secondLast);
            }
            else {
                int num = Integer.parseInt(operations[i]);
                st.push(num);
            }
        }
        int sum = 0 ;
        for (int i = 0; i < st.size(); i++)
        {
            sum = sum + st.get(i);
        }
        return sum;
    }
}