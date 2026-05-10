const input = require("prompt-sync")(); 

let userNumber = input("Enter number = ");

let passMark = 42;

if (userNumber < passMark){
	console.log("Fail")
}  
else{
	console.log("Pass")
}