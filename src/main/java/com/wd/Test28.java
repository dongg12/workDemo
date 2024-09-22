package com.wd;

import java.util.*;
import java.util.stream.Collectors;

public class Test28 {


    public List<String> letterCombinations(String digits) {
        HashMap<String, List<String>> listHashMap = new HashMap<>();
        listHashMap.put("2", Arrays.asList("a", "b", "c"));
        listHashMap.put("3", Arrays.asList("d", "e", "f"));
        listHashMap.put("4", Arrays.asList("g", "h", "i"));
        listHashMap.put("5", Arrays.asList("j", "k", "l"));
        listHashMap.put("6", Arrays.asList("m", "n", "o"));
        listHashMap.put("7", Arrays.asList("p", "q", "r", "s"));
        listHashMap.put("8", Arrays.asList("t", "u", "v"));
        listHashMap.put("9", Arrays.asList("w", "x", "y", "z"));

        Deque<List<String>> deque = new ArrayDeque<>();
        for (String s : digits.split("")) {
            if (listHashMap.get(s) == null) {
                continue;
            }
            deque.offer(listHashMap.get(s));
        }

        List<String> arrayList = new ArrayList<>();
        while (!deque.isEmpty()) {
            List<String> poll = deque.poll();
            arrayList = combineTwoList(arrayList, poll);
        }
        return arrayList;
    }

    public List<String> combineTwoList(List<String> l1, List<String> l2) {
        if (l1.isEmpty()) {
            return l2;
        }

        if (l2.isEmpty()) {
            return l1;
        }
        List<String> list = new ArrayList<>();
        for (String s : l1) {
            for (String string : l2) {
                list.add(s + string);
            }
        }
        return list;
    }

    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> list = new ArrayList<>();
        if (k == 0 || n < k) {
            return list;
        }
        dfs(n, 1, k, new ArrayDeque<>(), list);
        return list;
    }

    public void dfs(int n, int start, int k, Deque<Integer> path, List<List<Integer>> list) {
        if (path.size() == k) {
            list.add(new ArrayList<>(path));
            return;
        }

        for (int i = start; i <= n; i++) {
            path.addLast(i);
            dfs(n, start + 1, k, path, list);
            path.removeLast();
        }
    }

    List<List<Integer>> result = new ArrayList<>();
    Deque<Integer> path = new LinkedList<>();

    public List<List<Integer>> permute(int[] nums) {

        backTracking(nums);
        return result;
    }

    private void backTracking(int[] nums) {
        if (path.size() == nums.length) {
            result.add(new ArrayList<>(path));
            return;
        }
        for (int i = 0; i < nums.length; i++) {
            if (path.contains(nums[i])) {
                continue;
            }
            path.add(nums[i]);
            backTracking(nums);
            path.removeLast();
        }
    }

    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> list = new ArrayList<>();
        dfsV2(0, candidates, target, list, new ArrayDeque<>(), 0);
        return list;
    }

    public void dfsV2(int sum, int[] candidates, int target, List<List<Integer>> list, Deque<Integer> deque, int start) {
        if (sum > target) {
            return;
        }

        if (sum == target) {
            list.add(new ArrayList<>(deque));
            return;
        }

        for (int i = start; i < candidates.length; i++) {
            deque.addLast(candidates[i]);
            sum += candidates[i];
            dfsV2(sum, candidates, target, list, deque, i);
            deque.removeLast();
            sum -= candidates[i];
        }
    }


    public List<List<String>> solveNQueens(int n) {
        char[][] chars = new char[n][n];
        for (int i = 0; i < chars.length; i++) {
            for (int j = 0; j < chars[0].length; j++) {
                chars[i][j] = '.';
            }
        }
        List<List<String>> list = new ArrayList<>();
        dfsV3(0, chars, n, list);
        return list;


    }

    public void dfsV3(int row, char[][] chars, int n, List<List<String>> list) {
        if (row >= n) {
            list.add(construct(chars));
            return;
        }

        for (int i = 0; i < n; i++) {
            if (isSafe(row, i, chars)) {
                chars[row][i] = 'Q';
                dfsV3(row + 1, chars, n, list);
                chars[row][i] = '.';
            }
        }
    }

    public boolean isSafe(int row, int column, char[][] chars) {
        for (int k = 0; k < chars[0].length; k++) {
            if (chars[row][k] == 'Q') {
                return false;
            }
        }

        for (int k = 0; k < chars.length; k++) {
            if (chars[k][column] == 'Q') {
                return false;
            }
        }

        // Check upper left diagonal
        for (int i = row - 1, j = column - 1; i >= 0 && j >= 0; i--, j--) {
            if (chars[i][j] == 'Q') {
                return false;
            }
        }
        // Check upper right diagonal
        for (int i = row - 1, j = column + 1; i >= 0 && j < chars.length; i--, j++) {
            if (chars[i][j] == 'Q') {
                return false;
            }
        }
        return true;
    }

    private List<String> construct(char[][] chars) {
        List<String> list = new ArrayList<>();
        for (char[] aChar : chars) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < chars[0].length; j++) {
                sb.append(aChar[j]);
            }
            list.add(sb.toString());
        }
        return list;
    }

    public List<String> generateParenthesis(int n) {
        List<String> list = new ArrayList<>();
        dfsV4(0, 0, list, n, "");
        return list;
    }

    public void dfsV4(int left, int right, List<String> list, int n, String sb) {
        if (left == n && right == n) {
            list.add(sb);

        }
        if (left < right) {
            return;
        }

        if (left > n) {
            return;
        }

        dfsV4(left + 1, right, list, n, sb + "(");

        dfsV4(left, right + 1, list, n, sb + ")");

    }

    public boolean exist(char[][] board, String word) {
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[0].length; j++) {
                if (dfsV4(board, i, j, word, 0)) {
                    return true;
                }
            }
        }
        return false;
    }

    public boolean dfsV4(char[][] board, int row, int column, String word, int index) {
        int l1 = board.length;
        int l2 = board[0].length;
        if (row < 0 || column < 0 || row >= l1 || column >= l2 || index >= word.length() || board[row][column] == '*') {
            return false;
        }

        if (word.charAt(index) != board[row][column]) {
            return false;
        }

        if (index + 1 == word.length()) {
            return true;
        }
        char temp = board[row][column];
        board[row][column] = '*';

        boolean bo = dfsV4(board, row + 1, column, word, index + 1) ||
                dfsV4(board, row, column + 1, word, index + 1) ||
                dfsV4(board, row - 1, column, word, index + 1) ||
                dfsV4(board, row, column - 1, word, index + 1);

        board[row][column] = temp;
        return bo;
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null;
        }
        return sortedArrayToBST(nums, 0, nums.length - 1);
    }

    private TreeNode sortedArrayToBST(int[] nums, int left, int right) {
        if (left > right) {
            return null;
        }

        // Middle element to be the root
        int mid = left + (right - left) / 2;
        TreeNode node = new TreeNode(nums[mid]);

        // Recursively construct the left subtree and right subtree
        node.left = sortedArrayToBST(nums, left, mid - 1);
        node.right = sortedArrayToBST(nums, mid + 1, right);

        return node;
    }


    private ListNode getMid(ListNode head) {
        ListNode current = head;
        ListNode fast = head.next;
        while (fast != null && fast.next != null) {
            current = current.next;
            fast = fast.next.next;
        }
        return current;
    }


    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) {
            return null;
        }
        return merge(0, lists.length - 1, lists);

    }

    private ListNode merge(int start, int end, ListNode[] lists) {
        if (start > end) {
            return null;
        }


        int mid = (start + end) / 2;
        merge(start, mid, lists);
        merge(mid + 1, end, lists);
        return null;
    }

    public int maxSubArray(int[] nums) {
        int l1 = nums.length;
        int[][] dp = new int[l1][l1];

        dp[0][0] = nums[0];
        int max = nums[0];
        for (int i = 1; i < l1; i++) {
            for (int j = 0; j <= i; j++) {
                dp[j][i] = dp[j][i - 1] + nums[i];
                max = Math.max(dp[j][i], max);
            }
        }
        return max;
    }

    public int maxSubarraySumCircular(int[] nums) {
        int l1 = nums.length;
        int[] dp = new int[l1 + 1];
        int[] copyNums = new int[l1 * 2];
        for (int i = 0; i < copyNums.length; i++) {
            copyNums[i] = nums[(i) % l1];
        }

        dp[0] = nums[0];
        int max = nums[0];
        for (int i = 1; i < l1 * 2; i++) {
            if (dp[i - 1] < 0) {
                dp[i] = copyNums[i];
            } else {
                dp[i] = copyNums[i] + dp[i - 1];
            }
            max = Math.max(dp[i], max);
        }
        return max;
    }

    public int searchInsert(int[] nums, int target) {
        return findNum(nums, target, 0, nums.length - 1);
    }

    public int findNum(int[] nums, int target, int left, int right) {
        if (nums[left] == target) {
            return left;
        }
        if (nums[right] == target) {
            return right;
        }

        if (left == right) {
            if (nums[left] < target) {
                return left + 1;
            } else {
                return left;
            }
        }

        int mid = (left + right) / 2;

        if (nums[mid] >= target) {
            return findNum(nums, target, left, mid);
        } else {
            return findNum(nums, target, mid + 1, right);
        }
    }

    public int kadane(int[] nums) {
        int currentMax = nums[0];
        int nodeMax = nums[0];
        for (int i = 0; i < nums.length; i++) {
            nodeMax = Math.max(nums[i], nodeMax + nums[i]);
            currentMax = Math.max(currentMax, nodeMax);
        }
        return currentMax;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        int l1 = matrix.length;
        int index = findColumnIndex(matrix, target, 0, l1 - 1);
        int count = findRowIndex(matrix, target, 0, matrix[0].length - 1, index);
        return count != -1;
    }

    private int findRowIndex(int[][] matrix, int target, int left, int right, int index) {
        if (matrix[index][left] == target) {
            return left;
        }
        if (matrix[index][right] == target) {
            return right;
        }
        if (left == right) {
            return -1;
        }
        int mid = (left + right) / 2;
        if (matrix[index][mid] >= target) {
            return findRowIndex(matrix, target, left, mid, index);
        } else {
            return findRowIndex(matrix, target, mid + 1, right, index);
        }
    }

    private int findColumnIndex(int[][] matrix, int target, int min, int max) {
        if (matrix[min][0] == target) {
            return min;
        }

        if (matrix[max][0] == target) {
            return max;
        }
        if (min == max) {
            if (matrix[max][0] > target) {
                return min - 1 < 0 ? 0 : min;
            } else {
                return min;
            }
        }

        int mid = (min + max) / 2;
        if (target > matrix[mid][0]) {
            return findColumnIndex(matrix, target, mid + 1, max);
        } else {
            return findColumnIndex(matrix, target, min, mid);
        }
    }

    public int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target) {
                return mid;
            }

            if (nums[left] <= nums[mid]) { // 左侧是递增
                if (nums[left] <= target && target < nums[mid]) {
                    right = mid - 1;
                } else {
                    left = mid + 1;
                }
            } else { // 右侧是递增
                if (nums[mid] < target && target <= nums[right]) {
                    left = mid + 1;
                } else {
                    right = mid - 1;
                }
            }
        }
        return -1;
    }

    public int[] searchRange(int[] nums, int target) {
        if (nums.length == 0) {
            return new int[]{-1, -1};
        }
        int left = 0;
        int right = nums.length - 1;
        int index = -1;
        while (left <= right) {
            int mid = (left + right) / 2;
            if (nums[mid] == target) {
                index = mid;
                break;
            }

            if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (index == -1) {
            return new int[]{-1, -1};
        }
        int leftIndex = index;
        int rightIndex = index;
        while (leftIndex >= 0 && nums[leftIndex] == target) {
            leftIndex = leftIndex - 1;
        }

        while (rightIndex <= nums.length - 1 && nums[rightIndex] == target) {
            rightIndex = rightIndex + 1;
        }
        return new int[]{leftIndex + 1, rightIndex - 1};
    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int l1 = nums1.length;
        int l2 = nums2.length;
        int index1 = 0;
        int index2 = 0;
        int mid = (l1 + l2) / 2;
        boolean flag = (l1 + l2) % 2 == 0;
        int preNum = 0;
        while (index1 < l1 || index2 < l2) {
            if (nums1[index1] < nums2[index2]) {
                preNum = nums1[index1];
                index1++;
            } else {
                preNum = nums2[index2];
                index2++;
            }
            if (flag) { // 偶
                if (index1 == mid) {
                    return nums1[index1];
                }

                if (index2 == mid) {
                    return nums2[index2];
                }
            } else {
                if (index1 == mid) {
                    return nums1[index1];
                }

                if (index2 == mid) {
                    return nums2[index2];
                }
            }


        }
        return 0;
    }

    public int findKthLargest(int[] nums, int k) {
        Arrays.sort(nums);
        return nums[nums.length - k];
//        return quickSelectMethod(nums, 0, nums.length - 1, nums.length - k);
    }

    private int quickSelectMethod(int[] nums, int left, int right, int k) {
        if (left == right) {
            return nums[left];
        }

        int index = (int) (Math.random() * (right - left + 1)) + left;
        int indexV2  = partition(nums,left,right,index);

        if (indexV2 == k){
            return nums[k];
        }else if (indexV2 < k){
            return quickSelectMethod(nums,indexV2 + 1,right,k);
        }else {
            return quickSelectMethod(nums,left,indexV2 - 1,k);
        }
    }

    private int partition(int[] nums, int left, int right, int index) {
        swap(nums,index,right);
        int count = left;
        for (int i = left; i < right; i++) {
            if (nums[i] < nums[right]){
                swap(nums,i,count);
                count++;
            }
        }
        swap(nums,right,count);
        index = count;
        return index;
    }

    private void swap(int[] nums,int a,int b){
        int temp = nums[a];
        nums[a] = nums[b];
        nums[b] = temp;
    }

    public List<List<Integer>> kSmallestPairs(int[] nums1, int[] nums2, int k) {
        List<List<Integer>> list = new ArrayList<>();
        if (nums1.length == 0 || nums2.length == 0 || k == 0){
            return list;
        }
        PriorityQueue<int[]> queue = new PriorityQueue<>((o1, o2) -> o1[0] + o1[1] - o2[0] - o2[1]);
        for (int i = 0; i < nums1.length && i < k; i++) {
            queue.add(new int[]{nums1[i],nums2[0],0}); // 最后面那个0 是代表nums2的偏移index
        }
        while (k-- > 0 && !queue.isEmpty()){
            int[] current = queue.poll();
            list.add(Arrays.asList(current[0],current[1]));
            if (current[2] == nums2.length - 1){
                continue;
            }
            queue.add(new int[]{current[0],nums2[current[2] + 1],current[2] + 1});
        }
        return list;
    }


    public static void main(String[] args) {
        MedianFinder finder = new MedianFinder();
        finder.addNum(1);
        finder.addNum(2);
        finder.addNum(3);
        System.out.println(finder.findMedian());
    }
}

class WordDictionary {
    private HashSet<String> words;

    public WordDictionary() {
        words = new HashSet<>();
    }

    public void addWord(String word) {
        words.add(word);
    }

    public boolean search(String word) {
        if (words.contains(word)) {
            return true;
        }

        if (!word.contains(".") && !words.contains(word)) {
            return false;
        }

        Iterator<String> iterator = words.iterator();
        boolean flag = false;
        while (iterator.hasNext()) {
            String next = iterator.next();
            if (next.length() != word.length()) {
                continue;
            }
            int count = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == '.') {
                    count++;
                    continue;
                }
                if (word.charAt(i) == next.charAt(i)) {
                    count++;
                }
            }
            flag = count == word.length();
            if (flag) break;
        }
        return flag;
    }
}

class MedianFinder {
    private PriorityQueue<Integer> maxHeap;
    private PriorityQueue<Integer> minHeap;

    public MedianFinder() {
        maxHeap = new PriorityQueue<>((o1, o2) -> o2 - o1); // 最大堆
        minHeap = new PriorityQueue<>(); // 最小堆
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() || num <= maxHeap.peek()){
            maxHeap.offer(num);
        }else {
            minHeap.offer(num);
        }

        if (maxHeap.size() > minHeap.size() + 1){
            minHeap.offer(maxHeap.poll());
        }else if (minHeap.size() > maxHeap.size()){
            maxHeap.offer(minHeap.poll());
        }
    }

    public double findMedian() {
        if (maxHeap.size() == minHeap.size()){
            return (double) (maxHeap.peek() + minHeap.peek()) / 2.0;
        }else {
            if (maxHeap.size() > minHeap.size()){
                return maxHeap.peek();
            }else {
                return minHeap.peek();
            }
        }
    }
}
