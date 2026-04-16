var longestPalindrome = function(s) {
    if (s.length < 2) return s;
    let start = 0;
    let maxLength = 0;
    function expand(left, right){
        while (
            left >= 0 && 
            right < s.length &&
            s[left] === s[right]
         ) {
            left--;
            right++;
        }
        return right + left + 1;
    }
    for (let i=0; i<s.length; i++)
    {
        let lenOne = expand(i, i);
        let lenTwo = expand(i, i + 1);
        let currentMax = Math.max(lenOne, lenTwo);
        if (currentMax > maxLength) {
            maxLength = currentMax;
            start = i - Math.floor((currentMax - 1) / 2);
        }
    }
    return s.substring(start, start + maxLength);
};

const input = "babad";
const result = longestPalindrome(input);
console.log(result);

