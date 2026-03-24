from flask import Flask, request, jsonify
from datetime import datetime, timedelta
import random
import threading
import time

app = Flask(__name__)

drawings = {}
history = []
lock = threading.Lock()

@app.route('/register', methods=['POST'])
def register():
    data = request.get_json()
    slot = data.get("slot")
    slot = datetime.strptime(slot, "%Y-%m-%d %H:%M").replace(minute=0, second=0, microsecond=0)
    slot = datetime.strftime(slot, "%Y-%m-%d %H:%M")
    number = int(data.get("number"))
    email = data.get("email")
    
    if not slot or not email or number is None:
        return jsonify({"status": "error", "message": "Incomplete entry form."}), 400
    
    try:
        draw_time = datetime.strptime(slot, "%Y-%m-%d %H:%M")
        current_time = datetime.now()
        
        if draw_time < current_time:
            return jsonify({"status": "error", "message": "Cannot register for past draws."}), 400
        
    except ValueError:
        return jsonify({"status": "error", "message": "Invalid date format, please use \"%Y-%m-%d %H:%M\""}), 400
    
    if number < 0 or number > 255:
        return jsonify({"status": "error", "message": "Invalid number."}), 400
    
    with lock:
        if slot not in drawings:
            drawings[slot] = {"users": [], "pool": 0}
            
        for user in drawings[slot]["users"]:
            if user["email"] == email and user["number"] == number:
                return jsonify({"status": "error", "message": "Cannot register for the same slot with the same number twice."}), 400
            
        drawings[slot]["users"].append({"email": email, "number": number})
        drawings[slot]["pool"] += 100
        
    return jsonify({"status": "success", "message": "Registration completed successfully."}), 200

@app.route('/history', methods=['GET'])
def get_history():
    start_date = request.args.get("start_date")
    end_date = request.args.get("end_date")
     
    try:
        start = datetime.strptime(start_date, "%Y-%m-%d %H:%M")
        end = datetime.strptime(end_date, "%Y-%m-%d %H:%M")
         
        if start > end:
            return jsonify({"status": "error", "message": "Start date must be before end date"}), 400
    except ValueError:
        return jsonify({"status": "error", "message": "Invalid date format, please use \"%Y-%m-%d %H:%M\""}), 400
    
    result = [draw for draw in history if start <= datetime.strptime(draw["time"], "%Y-%m-%d %H:%M") <= end]
    
    return jsonify({"status": "success", "data": result}), 200

def perform_drawing():
    while True:
        now = datetime.now()
        next_hour = (now + timedelta(hours=1)).replace(minute=0, second=0, microsecond=0)
        wait_time = (next_hour - now).total_seconds()
        time.sleep(wait_time)
        draw_time = next_hour.strftime("%Y-%m-%d %H:%M")
        random_number = random.randint(0, 255)
        
        with lock:
            exists = False
            if draw_time in drawings:
                exists = True
                slot_data = drawings.pop(draw_time)
                winners = [user for user in slot_data["users"] if user["number"] == random_number]
                
                if winners:
                    prize = slot_data["pool"] // len(winners)
                    for winner in winners:
                        print(f"Email to {winner['email']}: You won {prize}!")
                    history.append({"time": draw_time, "number": random_number, "winners": len(winners), "pool": slot_data["pool"]})
                else:
                    next_slot = (next_hour + timedelta(hours=1)).strftime("%Y-%m-%d %H:%M")  
                    if next_slot not in drawings:
                        drawings[next_slot] = {"users": [], "pool": 0}
                    drawings[next_slot]["pool"] += slot_data["pool"]
                    print(f"No winners, adding pool to next drawing.")
                    history.append({"time": draw_time, "number": random_number, "winners": 0, "pool": slot_data["pool"]})
            if not exists:
                print(f"No predictions or pool for this slot.")
                history.append({"time": draw_time, "number": random_number, "winners": 0, "pool": 0})
            
                

if __name__ == "__main__":
    drawing_thread = threading.Thread(target=perform_drawing, daemon=True)
    drawing_thread.start()
    
    app.run(port=5000)