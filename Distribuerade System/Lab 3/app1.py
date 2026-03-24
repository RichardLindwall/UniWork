from flask import Flask, request, jsonify
import requests

app = Flask(__name__)

primes = [
    {"id": 1, "number": 19},
    {"id": 2, "number": 23},
    {"id": 3, "number": 29},
    {"id": 4, "number": 31},
    {"id": 5, "number": 37},
    {"id": 6, "number": 41},
    {"id": 7, "number": 43},
]

nonprimes = [
    {"id": 1, "number": 14},
    {"id": 2, "number": 15},
    {"id": 3, "number": 16},
    {"id": 4, "number": 18},
    {"id": 5, "number": 20},
    {"id": 6, "number": 21},
    {"id": 7, "number": 22},
]

peers = ["http://127.0.0.1:5000", "http://127.0.0.1:5002"]

def _find_next_prime_id():
    return max(prime["id"] for prime in primes) + 1

def _find_next_nonprime_id():
    return max(nonprime["id"] for nonprime in nonprimes) + 1

@app.get("/check/<int:number>")
def check_number(number):
    for prime in primes:
        if prime["number"] == number:
            return jsonify({"number": number, "is_prime": True})

    for nonprime in nonprimes:
        if nonprime["number"] == number:
            return jsonify({"number": number, "is_prime": False})
    
    peer_result = query_peers_for_number(number)
    if peer_result is not None:
        return jsonify({"number": number, "is_prime": peer_result})

    return jsonify({"number": number, "is_prime": None})

@app.get("/peercheck/<int:number>")
def peer_check_number(number):
    for prime in primes:
        if prime["number"] == number:
            return jsonify({"number": number, "is_prime": True})

    for nonprime in nonprimes:
        if nonprime["number"] == number:
            return jsonify({"number": number, "is_prime": False})
    
    return jsonify({"number": number, "is_prime": None})

def query_peers_for_number(number):
    for peer in peers:
        response = requests.get(f"{peer}/peercheck/{number}")
        if response.status_code == 200:
            result = response.json()
            if result["is_prime"] is not None:
                if result["is_prime"]:
                    primes.append({"id": _find_next_prime_id(), "number": number})
                else:
                    nonprimes.append({"id": _find_next_nonprime_id(), "number": number})
                return result["is_prime"]
    return None

@app.post("/primes")
def add_prime():
    if request.is_json:
        prime = request.get_json()
        prime["id"] = _find_next_prime_id()
        primes.append(prime)
        return prime, 201
    return {"error": "Request must be JSON"}, 415

@app.post("/nonprimes")
def add_nonprime():
    if request.is_json:
        nonprime = request.get_json()
        nonprime["id"] = _find_next_nonprime_id()
        nonprimes.append(nonprime)
        return nonprime, 201
    return {"error": "Request must be JSON"}, 415

if __name__ == "__main__":
    app.run(port=5001)