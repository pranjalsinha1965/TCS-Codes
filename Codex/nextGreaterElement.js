function nextGreaterElement(nums1, nums2) {
    const map = new Map();
    const result = new Array(nums1.length).fill(-1);
    const stack = [];

    // Step 1: Store index of nums1 values
    for (let i = 0; i < nums1.length; i++) {
        map.set(nums1[i], i);
    }
    // Step 2: Traverse nums2
    for (let num of nums2) {
        
        // Resolve previous smaller elements
        while (stack.length && num > stack[stack.length - 1]) {
            let val = stack.pop();
            let index = map.get(val);
            result[index] = num;
        }
        // If current number is in nums1, push to stack
        if (map.has(num)) {
            stack.push(num);
        }
    }
    return result;
};