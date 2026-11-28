 
class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();

        String[] arr = path.split("/");

        for (int i = 0; i < arr.length; i++) {

            String curr = arr[i];

            if (curr.equals("") || curr.equals(".")) {
                continue;
            }
            else if (curr.equals("..")) {
                if (!st.isEmpty()) {
                    st.pop();
                }
            }
            else {
                st.push(curr);
            }
        }

        String ans = "";

        while (!st.isEmpty()) {
            ans = "/" + st.pop() + ans;
        }

        if (ans.equals("")) {
            return "/";
        }

        return ans;
    }
}
