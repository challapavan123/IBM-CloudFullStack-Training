// console.log("Pavan");//print in js
let a=5; //data type is number
let b=6.5; //declaring variables
var c;
// console.log(a+b);
if(a>b){
    console.log("greater");
}else if(a<b){
    console.log("less");
}else{
    console.log("equal");
}

for(let i=0; i<5; i++){
    console.log(i);
}

let i=0;
while(i<5){
    i++;
    console.log(i);
}

do{
    i++;
}while(i<10);

let arr =["pavan",true,undefined,null,90];

console.log(arr);

arr.forEach(e => console.log(e));

let s = function (a, b){
    return a+b;
}
s(3, 4);

let k=(c, v) => c + v;

for(let e of arr){
    console.log(e);
}
for(let f in arr){
    console.log(f);
}

let a1 = 5;
function sum(a1=10,b){
    console.log(a1, b);
    return a1+b; //?
}
//console.log(sum(6,7));
sum(undefined,7);

function closure() {
    var a2=5;
    console.log(a2);
    function inner(){
        console.log(a2);
    }
    inner();
}
closure();

let l=5; // block scope
var v=6; // global scope
{
    let l=10;
    var v=20;
    console.log("Inside block l:", l);
    console,log("Inside block v:", v);
}
console.log("Outside block l:", l);
console,log("Outside block v:", v);

let str ="Pavan";

console.log(str.length);


if (typeof a === "number"){
    console.log('a is a number');
}

//obj creation
let obj ={
    sum: (a,b) => a+b,
    mul: (c,d) => c*d

}
console.log(obj.sum(3, 8));

// ==(value)
// ===(type of value)


let arr3 =[80,70,50,90];
let arr4=[1,2,3,4];
console.log([...arr3,...arr4]);


arr3.filter(e => e%2==0).forEach(e=>console.log(e));
arr3.map(e=>e*2).forEach(e => console.log(e));

//reduce function
let cal ={
    sum:(...e) => e.reduce((acc, e) => acc + e,0),
    sub:(a,b) => e.reduce((acc, e) => acc - e,0),
    mul:(a,e) => e.reduce((acc, e) => acc * e,1)
}
console.log(cal.sum(3, 4, 10, 8 ));