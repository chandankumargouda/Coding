console.log(" Functions");
function factorial(n){//parameter
    let fact=1;
  for(let i=1;i<=n;i++){
    fact*=i;
  }
  return fact;
}
console.log(factorial(5));//argument

//compact way of writting a function
//const functionName=(param1,param2,...)=>{
//do some work
//}
const summation=(n)=>{
    let sum=0;
  for(let i=0;i<=n;i++){
    sum+=i;
  }
  return sum;
}
console.log(summation(5));

// function vowelsCount(string){
//    let count=0;
//    for(const char of string){
//     if(char=="a"|| char=="e"|| char=="i"|| char=="o"|| char=="u"){
//         count++;
//     }
//    }
//    console.log(count);
//    return;
// }
// vowelsCount("chandan kumar gouda");

 //IN THE ARROW FORM
 const vowelsCount=(string)=>{ 
  let count=0;
  for(const char of string){
   if(char=="a"|| char=="e"|| char=="i"|| char=="o"|| char=="u"){
       count++;
   }
  }
  console.log(count);
  return;
}
vowelsCount("chandan kumar gouda");

//arr.forEach(callBackFunction)
//CallbackFunction: here,it is a function to execute for each element in the array
//A callback is a function passed as an argument to another function
//arr.forEach((val)=>{
//console.log(val);
//})
let arr=[1,2,3,4,5];
 arr.forEach((val)=>{
  console.log(val*val);
})

//Map
//Create a new array with the reesult of some operation.the value its
//callback returns are used to form new array
//arr.map(callbackFnx(value,index,array))
let newArr=arr.map((val)=>{
return val*2;
})
console.log(newArr);

//filter: create out a new array of element that give true
//for a conditionfilter. Eg.all even elements
let newArra=arr.filter((val)=>{
  return val%2==0;
})
console.log(newArra);

//reduce: performs some operation &reduces the array to 
//single value. it returns that single value
const array1=[1,2,3,4,5,6];
const initialValue=0;
const output=array1.reduce(
  (res,curr)=>{
   return (res + curr);
});
console.log(output);

let n=prompt("Enter A Number!");
let array2=[];
for(let i=1;i<=n;i++){
 array2[i-1]=i;
}
console.log(array2);
const sum=array2.reduce((res,curr)=>{
    return res+curr;
});
console.log(sum);
const mul=array2.reduce((res,curr)=>{
  return res*curr;
});
console.log(mul);
