var maxScore = function(cardPoints, k) {
    let size = cardPoints.length;
    let leftSum = 0;

    for (let i = 0; i < k; i++) {
        leftSum += cardPoints[i];
    }
    let rightIndex = size - 1;
    let rightSum = 0;
    let result = leftSum;
    for (let i = k - 1; i >= 0; i--) {
        leftSum -= cardPoints[i];
        rightSum += cardPoints[rightIndex];
        result = Math.max(result, leftSum + rightSum);
        rightIndex--;
    }
    return result;
};

// Example - 1
const inputArray = [1, 2, 3, 4, 6, 1];
const k = 3;
const result = maxScore(inputArray, k);

console.log(result);

// Link: https://medium.com/codex/dsa-day-22-250-maximum-points-you-can-obtain-from-cards-leetcode-1423-d3dc111a8e37