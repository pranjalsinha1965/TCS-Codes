function findSecondLargest(arr) {
  if (arr.length < 2) return -1;

  let largest = arr[0];
  let secondLargest = -Infinity;

  for (let i = 1; i < arr.length; i++) {
    if (arr[i] > largest) {
      secondLargest = largest;
      largest = arr[i];
    } else if (arr[i] < largest && arr[i] > secondLargest) {
      secondLargest = arr[i];
    }
  }

  return secondLargest === -Infinity ? -1 : secondLargest;
}

// Example usage
console.log(findSecondLargest([12, 35, 1, 10, 34, 1])); // 34