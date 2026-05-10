console.log('Hello World');

let x = 3;
let y = 4;


function sum(x, y){
	let sum = x + y;
	return sum;
}

function average (result){
	let average = result / 2
	return average;
} 
function isSumAndAverageEven (sum, average){
	if (average % 2 == 0 && sum % 2 == 0){
		return true
	}
	else{
		return false
	}
}


result = sum(x, y) 
console.log(result)
averageResult = average(result)
console.log(averageResult)
console.log(isSumAndAverageEven(result, averageResult))


 Var -> Global scope


