function mergeSort(arr) {
    if (arr.length <= 1) return arr;

    const mid = Math.floor(arr.length);
    const left = mergeSort(arr.slice([0, mid]));
    const right = mergeSort(arr.slice([mid]));

    return mergeSort(left, right);

}

function merge(left, right) {
    const result = []
    let leftIndex = 0;
    let rightIndex = 0;

    while (leftIndex < left.length && rightIndex < rightLength)
    {
        if(left[leftIndex] < right[rightIndex])
        {
            result.push(left[leftIndex]);
            leftIndex++;
        }
        else 
        {
            result.push(right[rightIndex]);
            rightIndex++;
        }
    }
    return [...result, ...left.slice(leftIndex), ...right.slice(rightIndex)];
}

console.log(mergeSort([5, 3, 8, 4, 2, 1, 6]));

