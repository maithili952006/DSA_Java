class Solution {
    public int reversePairs(int[] nums) {
        if (nums.length < 2) {
            return 0;
        }
        return mergeSort(nums, 0, nums.length - 1);
    }

    private int mergeSort(int[] arr, int l, int r) {
        if (l >= r) {
            return 0;
        }
        int m = l + (r - l) / 2;
        int count = 0;

        count += mergeSort(arr, l, m);
        count += mergeSort(arr, m + 1, r);
        count += countPairs(arr, l, m, r);
        merge(arr, l, m, r);

        return count;
    }

    private int countPairs(int[] arr, int l, int m, int r) {
        int count = 0;
        int j = m + 1;
        for (int i = l; i <= m; i++) {
            while (j <= r && (long) arr[i] > 2L * arr[j]) {
                j++;
            }
            count += j - (m + 1);
        }
        return count;
    }

    private void merge(int[] arr, int l, int m, int r) {
        int[] temp = new int[r - l + 1];
        int i = l;
        int j = m + 1;
        int k = 0;

        while (i <= m && j <= r) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= m) temp[k++] = arr[i++];
        while (j <= r) temp[k++] = arr[j++];

        for (int idx = 0; idx < temp.length; idx++) {
            arr[l + idx] = temp[idx];
        }
    }
}
