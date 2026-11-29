class Solution {
    public int findPivotIdx(int[] arr) {
        int start = 0, end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }

            if (mid > start && arr[mid] < arr[mid - 1]) {
                return (mid - 1);
            }

            if (start < arr.length - 1 && arr[start] > arr[start + 1]) {
                return start;
            }

            if (end >= 1 && arr[end] < arr[end - 1]) {
                return (end - 1);
            }

            if (arr[mid] == arr[end]) {
                end--;
            } else if (arr[mid] == arr[start]) {
                start++;
            } else if (arr[mid] > arr[end]) {
                start = mid + 1;
            } else {
                end = mid;
            }
        }

        return -1;
    }

    public boolean binarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] == target) {
                return true;
            }

            if (arr[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return false;
    }

    public boolean search(int[] nums, int target) {
        int pivotIdx = findPivotIdx(nums);

        if (pivotIdx == -1) {
            return binarySearch(nums, target, 0, nums.length - 1);
        }

        if (nums[pivotIdx] == target) {
            return true;
        }

        if (target >= nums[0]) {
            return binarySearch(nums, target, 0, pivotIdx);
        } else {
            return binarySearch(nums, target, pivotIdx + 1, nums.length - 1);
        }
    }
}