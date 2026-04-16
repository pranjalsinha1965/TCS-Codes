var arrayStringsAreEqual = function(word1, word2) {
    let pointer1 = 0;
    let pointer2 = 0;      
    let idx1 = 0;
    let idx2 = 0;

    while (pointer1 < word1.length && pointer2 < word2.length) {
        const char1 = word1[pointer1][idx1];
        const char2 = word2[pointer2][idx2];
        if (char1 !== char2) {
            return false;
        }
        idx1++;
        idx2++;
        if (idx1 === word1[pointer1].length) {
            idx1 = 0;
            pointer1++;
        }
        if (idx2 === word2[pointer2].length) {
            idx2 = 0;
            pointer2++;
        }
    }
    return pointer1 === word1.length && pointer2 === word2.length;
};

const wordOne = ["ab", "c"];
const wordTwo = ["a", "bc"];

const result = arrayStringsAreEqual(wordOne, wordTwo);
console.log(result);

// Link: https://medium.com/codex/dsa-day-24-250-check-if-two-string-arrays-are-equivalent-leetcode-1662-93572e84ec32