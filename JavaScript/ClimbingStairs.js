function climbStairs(n) {
    if (n <= 2) return n;

    let oneStepBefore = 2;
    let twoStepBefore = 1;

    let ways = 0;

    for(let i=3; i<=n; i++)
    {
        ways = oneStepBefore + twoStepBefore;
        twoStepBefore = oneStepBefore;
        oneStepBefore = ways;
    }
    return ways;
}

// Example Usage 
console.log(climbStairs(3)); // 3
console.log(climbStairs(5)); // 8

