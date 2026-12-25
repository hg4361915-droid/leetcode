class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        //int[] arr = new int[nums1.length + nums2.length];
        //for(int i=0;i<nums1.length;i++){
          //  arr[i] = nums1[i];
        //}
        //for(int i=0;i<nums2.length;i++){
          //  arr[nums1.length + i] = nums2[i];
        //}
        //Arrays.sort(arr);
         //int n = arr.length;

        //if (n % 2 == 1) {
          //  return arr[n / 2];
        //} else {
          //  return (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
         

        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2, nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0;
        int high = m;

        while (low <= high) {

            int partitionX = (low + high) / 2;
            int partitionY = (m + n + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0)
                    ? Integer.MIN_VALUE : nums1[partitionX - 1];

            int minRightX = (partitionX == m)
                    ? Integer.MAX_VALUE : nums1[partitionX];

            int maxLeftY = (partitionY == 0)
                    ? Integer.MIN_VALUE : nums2[partitionY - 1];

            int minRightY = (partitionY == n)
                    ? Integer.MAX_VALUE : nums2[partitionY];

            if (maxLeftX <= minRightY &&
                maxLeftY <= minRightX) {

                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftX, maxLeftY)
                            + Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    return Math.max(maxLeftX, maxLeftY);
                }
            }

            else if (maxLeftX > minRightY) {
                high = partitionX - 1;
            }

            else {
                low = partitionX + 1;
            }
        }

        return 0.0;
    }
          }
    


        