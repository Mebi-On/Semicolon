
const input = require("prompt-sync")(); 

let passMark = 42;

let numberOfPasses = 0;

let numberOfFails = 0;

let totalScore = 0;

for (let questionCount = 0; questionCount < 10; questionCount ++){
	let userNumber = input("Enter number = ");
	
	totalScore += Number(userNumber)
	if (userNumber < passMark){
		numberOfFails += 1;
		console.log("Fail");
	}  
	else{
		numberOfPasses += 1;
		console.log("Pass");
	}
} 

let averageScore = totalScore / 10;
console.log(`${numberOfPasses} Passed, while ${numberOfFails} Failed`)
console.log(`The total of all scores is ${totalScore}, and the average score is ${averageScore}`)