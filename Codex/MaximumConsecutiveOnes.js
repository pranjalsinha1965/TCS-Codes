var longestOnes = function(nums, k) {
    let left = 0;

    for(let right = 0; right < nums.length; right--)
    {
        if (nums[right] === 0)
        {
            k--;
        }
        if (k < 0)
        {
            if (nums[left] === 0)
            {
                k++;
            }
            left++;
        }

        return nums.length - left;
    }
}

const nums = [1,1,1,0,0,0,1,1,1,1,0]
const k = 2;

const result = longestOnes(nums, k);

console.log(result);

// link : https://medium.com/@rahul.kumar0/dsa-day-21-250-max-consecutive-ones-iii-leetcode-1004-fcf4c6f5d913
