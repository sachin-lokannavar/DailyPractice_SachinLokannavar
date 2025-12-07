/*let a = prompt("whats your age?");
let b = prompt("whats your weight?");
let c = prompt("whats your height?");

let bmi = b/(c*c);
console.log("your BMI is", bmi);
if(bmi < 18.5){
    console.log("You are underweight");
}
else if(bmi >= 18.5 && bmi <= 24.9){
    console.log("You are normal weight");
}
else if(bmi >= 25 && bmi <= 29.9){
    console.log("You are overweight");
}
else{
    console.log("You are obese");
}*/

const prompt = require('prompt-sync')();

let age = ("What's your age?");
let weight = prompt("What's your weight in kilograms?");
let height = prompt("What's your height in meters?");

// Calculate BMI
let bmi = weight / (height * height);

// Display BMI and classification
console.log("Your BMI is", bmi.toFixed(2)); // Limit BMI to 2 decimal places

if (bmi < 18.5) {
    console.log("You are underweight.");
} else if (bmi >= 18.5 && bmi <= 24.9) {
    console.log("You have a normal weight.");
} else if (bmi >= 25 && bmi <= 29.9) {
    console.log("You are overweight.");
} else {
    console.log("You are obese.");
}