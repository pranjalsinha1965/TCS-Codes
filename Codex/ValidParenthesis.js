var isValid = function (s) {
    const stack = [];
    const map = {
        ')': '(',
        '}': '{',
        ']': '['
    };

    for (let char of s) {
        if (map[char]) {
            // Closing bracket
            if (stack.length === 0 || stack.pop() !== map[char]) {
                return false;
            }
        } else {
            // Opening bracket
            stack.push(char);
        }
    }

    return stack.length === 0;
};

console.log(isValid("()"));        // true
console.log(isValid("()[]{}"));    // true
console.log(isValid("(]"));        // false
console.log(isValid("([])"));      // true
console.log(isValid("([)]"));      // false
console.log(isValid(""));          // true (edge case)
console.log(isValid("("));         // false
console.log(isValid(")"));         // false
console.log(isValid("((()))"));    // true
console.log(isValid("((())"));     // false
