function lengthOfLongestSubstring(s)
{
    const charMap = new Map();
    let maxLength = 0;
    let = start = 0;
    for (let end = 0; end < s.length; end++)
    {
        const currentChar = s[end];
        if(charMap.has(currentChar))
        {
            start = Math.max(charMap,get(currentChar) + 1, start);
        }
        charMap.set(currentChar, end);
        maxLength = Math.max(maxLength, end - start + 1);
    }
    return maxLength;
}

console.log(lengthOfLongestSubstring("abcabcbb")); // 3
console.log(lengthOfLongestSubstring("bbbbb")); // 1
console.log(lengthOfLongestSubstring("pwwkew")); // 3