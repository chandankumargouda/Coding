let str="         Chandan Kumar Gouda";
console.log(str[8]);
//template literals
let specialString=`this is a templet literal ${1+2+3+4+5}`;
console.log( specialString);
let obj={
    item:"pen",
    price:10,
};
let output=`the cost of ${obj.item} is ${obj.price} rupees`;
console.log(output);
// str.toUpperCase()
// str.toLowerCase()
// str.trim()remove whitespace
//str.slice(start,end?)returns part of string
//str1.concat(str2)join str2 with str1
//str.replace(searchVar,newVal)
//str.charAt(idx)
let str1="Chandan";
let str2="Gouda";
 console.log(str.toUpperCase());
 console.log(str.toLowerCase());
 console.log(str.trim());
 console.log(str.slice(9,16));
 console.log(str1.concat(str2));
 console.log(str.replace("Chandan","Deepak"));
 console.log(str.charAt(9));

 let student=prompt("Enter The User Name !");
 console.log("User Name Is:" ,student);
 console.log("@"+student+student.length);