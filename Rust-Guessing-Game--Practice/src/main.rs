use std::io;
use rand::Rng;
use std::cmp::Ordering;
use colored::*;
fn main() {
   
    let mut rng = rand::rng(); // instantiate rng generator
    // ::new - associative function, static function in other languages
    // in rust variables are immutable by default
    let secret_num = rng.random_range(1..101); //generate random number

    loop{
        println!("Please input your guess.");
        let mut guess: String = String::new(); //instantiate player guess
        io::stdin() //read user input
            .read_line(&mut guess)
            .expect("Failed to read line"); //if system error

        let guess: u32 = match guess.trim().parse(){
            Ok(num) =>num,
            Err(_) => continue,
           };

        println!("You guessed: {}", guess);
        // println!("The secret number: {}", secret_num );

        match guess.cmp(&secret_num){
            Ordering::Less => println!("{}","Too small!".red()),
            Ordering::Greater => println!("{}","Too big!".red()),
            Ordering::Equal => {
                println!("{}","You Win!".green());
                break;
            },
        }
    }
}

