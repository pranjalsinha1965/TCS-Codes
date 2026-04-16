function divisibleWithinRange(x, y){
    let count = 0;
    for(let i= x; i <= y; i+=y)
    {
        count++;
    }
    return count;
}

function main()
{
    const input = "3 18";
    const [x, y] = input.split(" ").map(Number);
    console.log(divisibleWithinRange(x, y));
}

main();
