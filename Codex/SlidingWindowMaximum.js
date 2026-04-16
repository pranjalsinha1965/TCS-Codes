// Given an array nums and a window size k, slide the window from left to right and return the maximum element in each window.

var maxSlidingWindow = function(nums, k){
    const dq = []
    const result = [];

    for(let i=0; i<nums.length; i++)
    {
        // Remove indices outside the window
        if (dq.length && dq[0] <= i - k)
        {
            dq.shift();
        }

        // Maintain the decreasing order 
        while (dq.length && nums[dq[dq.length - 1]] <= nums[i])
        {
            dq.pop();
        }

        dq.push(i);

        //First Window complete 

        if (i >= k - 1)
        {
            result.push(nums[dq[0]]);
        }
    }
    return result;
};


const nums = [1,3,-1,-3,5,3,6,7];
const k = 3;

const result = maxSlidingWindow(nums, k);
console.log(result);

// Link: https://medium.com/codex/dsa-day-28-250-sliding-window-maximum-leetcode-239-f7d628075588