function reverseWords(sentence){
    // split the sentence into an array of words
    const words = sentence.split(' ');

    // Reverse the order of the whole words 
    const reverseWords = words.reverse();

    // Join the reversed words to form the reversed sentence
    const reversedSentence = reverseWords.join(' ');

    return reversedSentence;
}

const sentence = "Programming is a fun";
console.log(reverseWords(sentence));
