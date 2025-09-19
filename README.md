# Car Rental System (Java OOP Project)

A simple **Car Rental System** built in Java using Object-Oriented Programming (OOP) concepts.  
This project demonstrates the use of **classes, objects, constructors, lists, and encapsulation** in a real-world problem.

---

## 🚗 Features
- Add cars with model, number, and rental price per day.  
- View available cars.  
- Rent a car for a chosen number of days (auto bill calculation).  
- Return a rented car and finalize payment.  
- Menu-driven console interface.

---

## 🛠️ Technologies Used
- **Java (Core Java, OOP concepts)**
- **Collections (ArrayList for car management)**
- **Scanner (for user input)**

---

## 📂 Project Structure
- **Car** → Holds car details like model, number, availability, and price.  
- **Customer** → Stores customer info, rented car details, and bill.  
- **RentalService** → Manages available cars, renting, and returning logic.  
- **CarRentalSystem (Main Class)** → Menu-driven program for user interaction.  

---

## ▶️ How to Run
1. Install Java (JDK 11 or higher recommended).  
2. Clone this repository or download the `.java` file.  
3. Open terminal in the project folder.  
4. Compile the program:
   ```bash
   javac CarRentalSystem.java
   ```
5. Run the program:
   ```bash
   java CarRentalSystem
   ```

---

## 💻 Sample Output
```
Enter your name: Vishal

--- Car Rental Menu ---
1. Show Available Cars
2. Rent a Car
3. Return Car
4. Exit
Choose option: 1

Available Cars:
Honda City - MH12AB1234 | ₹800 per day
Hyundai i20 - MH12CD5678 | ₹600 per day
Maruti Swift - MH14EF9101 | ₹500 per day

Choose option: 2
Enter car model to rent: Honda City
Enter number of days: 3
Vishal rented Honda City for 3 days.
Estimated Bill: ₹2400

Choose option: 3
Vishal returned Honda City
Total Bill to Pay: ₹2400
```

---

## 🚀 Future Improvements
- Add support for multiple customers.  
- Save data to a file or database for persistence.  
- Add input validation for safer usage.  
- Build a GUI version using JavaFX or Swing.  
- Add unit tests for service methods.

---

## 📜 License
This project is free to use for learning and practice purposes.
