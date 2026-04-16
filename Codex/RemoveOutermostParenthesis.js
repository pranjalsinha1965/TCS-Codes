var removeOuterParenthesis = function(s) {
    let depth = 0;
    let result = "";

    for (let char of s)
    {
        if(char === '(')
        {
            if (depth > 0)
            {
                result += char;
            }
            depth++;
        }
        else 
        {
            depth--;
            if (depth > 0)
            {
                result += char;
            }
        }
    }
    return result;
}

// Example - 1
const inputOne = "(()())(())";
const result = removeOuterParenthesis(inputOne);

console.log(result);

// Link: https://medium.com/codex/dsa-day-25-250-remove-outermost-parentheses-leetcode-1021-3c71a0817aaf