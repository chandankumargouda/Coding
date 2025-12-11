console.log("chandan");
//Windw object 
//the window object represents an open window in a browser.it is browser's object
//& is automatically created by browser
//it is a global object with lots of properties & methodes.

//DOM-when a web page is loaded, the browser creates a 
//Document object model(DOM)of the page

// console.dir(document.body);
// console.log(document.body);
//DOM Manupulation
//selecting with id: document.getElementByid("myid")
//selecting with class: document.getElementsByClassName("myClass")
//selecting with tag: document.getElementsByTagName("p")
// let chandana=document.getElementById("chandan");
// console.dir(chandana);

// let h2=document.querySelector("h2");
// console.dir(h2.innerText);
// h2.innerText=h2.innerText + "from Apna College Students";

// let divs=document.querySelectorAll(".box");
// let i=0;
// for(div of divs){
//     div.innerText=`New Unique Value ${i+1}`;
//     i++;
// }

let button=document.createElement("button");
button.innerText="click me!";
button.style.backgroundColor="red";
button.style.color="white";
button.style.textAlign="center";
document.querySelector("body").prepend(button);

let para=document.querySelector("p");
