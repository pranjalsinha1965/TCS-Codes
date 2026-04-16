var removeKdigits = function(num, k) {
    const stack = [];

    for (let digit of num) {

        // Remove larger previous digits
        while (k > 0 && stack.length > 0 && stack[stack.length - 1] > digit) {
            stack.pop();
            k--;
        }

        stack.push(digit);
    }

    // If k still remains, remove from end
    while (k > 0) {
        stack.pop();
        k--;
    }

    // Build result and remove leading zeros
    let result = stack.join('').replace(/^0+/, '');

    return result === '' ? "0" : result;
};