function postToPre(post_exp) {
    const stack = [];
    const operators = new Set(['+', '-', '*', '/', '^']);

    for (let i = 0; i < post_exp.length; i++) {
        const ch = post_exp[i];

        // If operand
        if (!operators.has(ch)) {
            stack.push(ch);

        } else {

            const operand2 = stack.pop();
            const operand1 = stack.pop();
            
            // Prefix formation
            stack.push(ch + operand1 + operand2);
        }
    }
    return stack[0];
}

const InputString = "ABC/-AK/L-*";
const result = postToPre(InputString);

console.log(result);

