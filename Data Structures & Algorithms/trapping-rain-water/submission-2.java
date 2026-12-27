class Solution {
    public int trap(int[] height) {
        int l, total = 0, b = 0, i = 0, n = height.length;

        while (i < n) {
            if (height[i] > 0) {
                l = i;
                while (i < n) {
                    if (height[i] >= height[l]) {
                        l = i;
                        i++;
                        continue;
                    } break;
                }

                if (i >= n - 1) break;

                b = l + 1;
                while (b < n && height[b] <= height[b - 1]) {
                    b++;
                }
                if (b == n) break;

                int maxHeight = b;
                while (b < n) {
                    if (height[b] > height[l]) {
                        maxHeight = b;
                        break;
                    }
                    if (height[b] > height[maxHeight]) {
                        maxHeight = b;
                    }
                    b++;
                }

                int trapHeight = Math.min(height[l], height[maxHeight]);
                System.out.println(
                    l + " " + maxHeight + " " + trapHeight
                );
                for (int k = l + 1; k < maxHeight; k++) {
                    if (height[k] == 0) {
                        total += trapHeight;
                    } else {
                        if (trapHeight - height[k] > 0)
                            total += trapHeight - height[k];
                    }
                }

                if (maxHeight == n) break;
                else i = maxHeight;
            } else {
                i++;
            };
        }

        return total;
    }
}
