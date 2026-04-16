function isArmstrongNumber(num)
{
    const digits = num.toString().split('');
    const power = digits.length;
    const sum = digits.reduce((acc, digit) => {
        return acc + Math.pow(parseInt(digit), power);
    }, 0);
    return sum === num;
}

console.log(isArmstrongNumber(153));
console.log(isArmstrongNumber(370));
console.log(isArmstrongNumber(123));

