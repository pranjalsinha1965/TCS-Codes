var minSteps = function(s1, s2) {
    let steps = 0;
    let base = 'a'.charCodeAt(0);
    let freq = new Array(26).fill(0);

    for(let ch of s1){
        freq[ch.charCodeAt(0) - base]++;
    }

    for(let ch of s2){
        freq[ch.charCodeAt(0) - base]--;
    }

    for(let i=0; i<26; i++)
    {
        steps += Math.abs(freq[i]);
    }
    return steps;
}

const stringOne = "leetcode";
const stringTwo = "coats";

const result = minSteps(stringOne, stringTwo);
console.log(result);

