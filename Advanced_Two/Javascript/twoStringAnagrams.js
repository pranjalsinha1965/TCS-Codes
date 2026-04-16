function areAnagrams(s1, s2){
    if (s1.length !== s2.length) return false;
    const charCount = {};
    for (let ch of s1)
        charCount[ch] = (charCount[ch] || 0) + 1;

    for (let ch of s2)
        charCount[ch] = (charCount[ch] || 0) - 1;

    for (let key in charCount)
    {
        if (charCount[key] !== 0) {
            return false;
        }
    }
    return true;
}

const s1 = "geeks";
const s2 = "kseeg";
if(areAnagrams(s1, s2)){
    console.log("true");
} else {
    console.log("false");
}