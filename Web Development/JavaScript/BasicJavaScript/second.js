console.log("chandan");
//this is the single line commnt
/*this is the 
multiple line
comment*/ 
alert("Hello ! coaders");
// let num=prompt("hello!");
// if(num%5==0){
//     console.log("number is divisible by 5");
// }else{
//     console.log("number is not divisible by 5");
// }
let score=prompt("hello!");
let grade;
if(100<=score && score>=90){
    grade="A";
}
else if(80<=score && score<=89){
    grade="B";
}
else if(70<=score && score<=79){
    grade="C";
}
else if(60<=score && score<=69){
    grade="D";
}
else if(50<=score && score<=59){
    grade="E";
}
else{
    grade="F";
}
console.log("According yr Score Yr Grade Is", grade);