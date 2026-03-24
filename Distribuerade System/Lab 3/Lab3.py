import requests
import math

api_url = "http://127.0.0.1:5002"

def check_number(number):
    return requests.get(f"{api_url}/check/{number}")

def add_prime(prime):
    json = {"number": prime}
    requests.post(f"{api_url}/primes", json=json)

def add_nonprime(nonprime):
    json = {"number": nonprime}
    requests.post(f"{api_url}/nonprimes", json=json)
        
def is_prime(number):
    if number <= 1:
        return False
    return not any(number % n == 0 for n in range(2, int(math.sqrt(number)) + 1))

def check_if_prime(number):
    primedata = check_number(number).json()
    if primedata["is_prime"] is not None:
        return primedata["is_prime"]
    result = is_prime(number)
    if result:
        add_prime(number)
    else:
        add_nonprime(number)
    return result
    
if __name__ == "__main__":
    print("Enter a number to check if it is a prime. Type 'exit' to quit.")
    while True:
        user_input = input("Enter a number: ").strip()
        if user_input.lower() == "exit":
            break
        if not user_input.isdigit():
            print("Please enter a valid number.")
            continue
        
        number = int(user_input)
        if check_if_prime(number):
            print(f"{number} is a prime number.")
        else:
            print(f"{number} is not a prime number.")