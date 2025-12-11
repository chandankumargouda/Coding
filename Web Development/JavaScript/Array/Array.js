//Array is mutable
//string is immutable
let arr=[12,13,14,15,16];
let arr1=["chandan","deepak","amit","biswajit"];
console.log(arr);
console.log(arr1);
console.log(arr1[1]);
// for(let i=0;i<arr1.length;i++){
//     console.log(arr1[i]);
// }
for(let arr of arr1){
    console.log(arr.toUpperCase());
}
let sum=0;
let marks=[85,97,44,37,76,60];
for(let i=0;i<marks.length;i++){
    sum+=marks[i];
}
console.log(sum);
let avg=sum/(marks.length);
console.log(avg);

let prices=[250,645,300,900,50];
// for(let price of prices){
//     let appoffer=(price/10);
//     let newPrice=price-appoffer;
//     console.log("Value After Offer: ",newPrice);
// }
let i=0;
for(let val of prices){
    let offer=val/10;
    prices[i]=prices[i]-offer;
    console.log(`Value after the offer=${prices[i]}`);
    i++;
}

//Array Methodes
//push():add to end
//pop();delete from end &return
//toString():converts array to string 
 
let foodItems=["Bhata","Dali","Bhaja","Roti"];
console.log(foodItems);
foodItems.push("chicken","paneer","chhatu");
console.log(foodItems);
foodItems.pop();
console.log(foodItems);
console.log(foodItems.toString());

//concat():joins arrays & returns result
//unshift():add to start
//shift():delete from start and return

let c1=["chandan","kumar","gouda"];
let c2=["sriya","gouda"];
let c3=["saiprity","dash"];
c4=c1.concat(c2,c3);
console.log(c4);
c1.unshift("deepak");
console.log(c1);
c2.shift();
console.log(c2);

//slice():returns a piece of the array ... slice(startidx,endidx)
//splice():change original array(add,remove,replace)
//splice(startidx,delcount,newele...)
let arr3=[1,2,3,4,5,6,7,8];
//arr3.splice(2,2,101,102);
//add elements
//srr3.splice(2,0,101);
//delete elements
//arr3.splice(3,1);
//replace elements
//arr3.splice(3,1,101);
//arr3.splice(4);


//practice questions
let companies=["Bloomberg","Microsoft","Uber","Google","IBM","Netflix"];
console.log(companies);
//delete the first company
// companies.splice(0,1);
// console.log(companies);
// console.log(companies.shift(),companies);

//remove Uber & Add Ola in its place
// companies.splice(2,1,"Ola");
// console.log(companies);
 //add amazon at the end
 companies.splice(6,0,"Amazon");
 console.log(companies);