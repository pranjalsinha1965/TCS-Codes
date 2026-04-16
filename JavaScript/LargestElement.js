function findKthLargest(nums, k) {
  // Quick select algorithm
  return quickSelect(nums, 0, nums.length - 1, nums.length - k);
}

function quickSelect(nums, left, right, kSmallest) {
  if (left === right) return nums[left];

  const pivotIndex = partition(nums, left, right);

  if (pivotIndex === kSmallest) {
    return nums[pivotIndex];
  } else if (pivotIndex < kSmallest) {
    return quickSelect(nums, pivotIndex + 1, right, kSmallest);
  } else {
    return quickSelect(nums, left, pivotIndex - 1, kSmallest);
  }
}

function partition(nums, left, right) {
  const pivot = nums[right];
  let i = left;

  for (let j = left; j < right; j++) {
    if (nums[j] <= pivot) {
      [nums[i], nums[j]] = [nums[j], nums[i]];
      i++;
    }
  }

  [nums[i], nums[right]] = [nums[right], nums[i]];
  return i;
}

// Example usage
console.log(findKthLargest([3, 2, 1, 5, 6, 4], 2)); // 5