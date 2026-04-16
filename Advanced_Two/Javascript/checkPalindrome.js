function isPalindrome(string){
    const reversed = string.split('').reverse().join('');
    return string === reversed ? "true" : "false";
}

const inputString = "abba";
console.log(isPalindrome(inputString));
