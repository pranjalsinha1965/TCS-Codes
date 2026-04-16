function isValidParenthesis(s) {
    const stack = [];
    const brackets = {
        '(' : ')', 
        '[' : ']', 
        '{' : '}'
    };

    for(let char of s)
    {
        if (char in brckets) {
            stack.push(char);
        } else {
            const lastBracket = stack.pop();
            if (brackets[lastBracket] !== char)
            {
                return false;
            }
        }
    }
    return stack.length === 0;
}

console.log(isValidParenthesis("()"));
console.log(isValidParenthesis("()[]{}"));
console.log(isValidParenthesis("(]"));

