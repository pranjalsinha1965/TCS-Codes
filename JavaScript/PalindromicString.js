function isPalindromeString(str)
{
    const cleanStr = str.toLowerCase().replace(/[^a-z0-9]/g, '');
    return cleanStr === cleanStr.split('').reverse().join('');
}

console.log(isPalindromeString("A man, a plan, a canal: Panama"));
console.log(isPlaindromeString("hello"));

