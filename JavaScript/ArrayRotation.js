function rotateArray(arr, k)
{
    const n = arr.length;
    k = k % n;

    const rotated = [...arr.slice(n - k), ...arr.slice(0, n - k)];
    return rotated;
}

console.log(rotateArray([1, 2, 3]))   