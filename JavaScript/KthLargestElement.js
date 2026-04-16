function findKthLargest(nums, k)
{
    return quickSelect(nums, 0);
}

function quickSelect(nums, left)
{
    if (left === right) return nums;
    const pivotIndex = partition(nums, left, right);

    if (pivotIndex === kSmallest)
    {
        return nums[pivotIndex];
    } else if (pivotIndex < kSmallest) 
    {
        return quickSelect(nums, pivotIndex + 1, right, kSmallest);
    } else {
        return quickSlecte(nums, left, pivotIndex - 1, kSmallest);
    }
}
function partition(nums, left, right)
{
    const pivot = nums[right];
    let i = left;

    for(let j = left; j < right; j++)
    {
        if(nums[j] <= pivot)
        {
            [nums[i], nums[j]] = [nums[j], [nums[i]]];
            i++;
        }
    }
    [nums[i], nums[right]] = [nums[right], nums[j]]
    return i;
}
