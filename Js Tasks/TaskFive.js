const input = require("prompt-sync")(); 

let userNumber = input("Enter number = ");

factors = [] 

multiples = []
 
for (let numbers = 1; numbers <= 100; numbers ++){
	if(userNumber % numbers == 0){
		factors.push(numbers);
	}
	if(numbers % userNumber == 0){
		multiples.push(numbers)
	}
}

let highestCommonFactor = 0;

for (let foctor_number of factors){
	
	if (foctor_number > highestCommonFactor){
		highestCommonFactor = foctor_number;
	}
}

let lowestCommonMultiple = 100000;

for (let multiple_number of multiples){
	
	if(multiple_number < lowestCommonMultiple){
		lowestCommonMultiple = multiple_number;
	}
}
console.log(highestCommonFactor)
console.log(lowestCommonMultiple)