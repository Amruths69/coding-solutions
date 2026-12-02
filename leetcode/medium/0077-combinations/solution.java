//daily-dump
class Solution {

    List<List<Integer>> ans = new ArrayList<>();

    void solve(int start, int n, int k, List<Integer> temp) {

        // Base case: combination contains k elements
        if (temp.size() == k) {
            ans.add(new ArrayList<>(temp));
            return;
        }

        for (int i = start; i <= n; i++) {

            // Choose
            temp.add(i);

            // Explore next numbers
            solve(i + 1, n, k, temp);

            // Undo the choice (backtracking)
            temp.remove(temp.size() - 1);
        }
    }

    public List<List<Integer>> combine(int n, int k) {

        solve(1, n, k, new ArrayList<>());

        return ans;
    }
}
