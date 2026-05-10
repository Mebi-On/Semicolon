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

console.log(factors)
console.log(multiples)