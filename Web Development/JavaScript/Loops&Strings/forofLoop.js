let str="chandan kumar gouda";
let size=0;
for(let i of str){
    console.log("i=",i);
    size++;
}
console.log("string size=",size);
let chandan={
    name:"chandan",
    isFollow:true,
    folllowing:123,
    followers:134,
}
for(let key in chandan){
    console.log("key=",key," value=",chandan[key]);
}
for(let i=0;i<=100;i++){
    if(i%2==0){
        console.log(i);
    }
}
let gameNum=45;
let userNum=prompt("Guess The Game Number:");
while(userNum!=gameNum){
     userNum=prompt("You Entered Wrong Number:Guess Again");
}
console.log("Congratulations ! You Guess The Right Number");
 