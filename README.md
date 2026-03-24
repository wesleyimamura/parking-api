# Parking System API 

## Author: Wesley Akio Imamura
- Email: wesley.imamura@gmail.com
- LinkedIn: https://www.linkedin.com/in/wesleyimamura/

## 📌 Overview
REST API for managing parking events, occupancy and dynamic pricing.

## 🚀 Tech Stack
- Kotlin 2.3
- Spring Boot 4.0.4
- MySQL
- Docker

## ⚙️ How to Start the Simulator
docker run -d --network="host" cfontes0estapar/garage-sim:1.0.0

## ⚙️ How to Start MySQL
docker compose up -d

## ⚙️ How to Run

### Local 
./gradlew bootRun

### Dockerized
- docker build -t parking-api:1.0 .
- docker run --network="host" parking-api:1.0

## 📡 Endpoints

### POST /webhook
Handles ENTRY, PARKED, EXIT events

### GET /revenue
Returns total revenue by date and sector

### GET /deleteData (JUST FOR TESTING PURPOSES AND SHOULD BE REMOVED)
Delete all data from the PARKING, SPOT and GARAGE tables

## 🧠 Design Decisions
- No JPA relationships (performance-first), would add only when strictly necessary
- Event-driven approach
- Dynamic pricing based on occupancy rate
- Followed the assumptions below:
- Pending: unit & integration testing using JUnit, Mockito. Please let me know if it's necessary for this test. I can work on that. 
- Not taking into account the simulator garage open and close hours and duration limit as they were not mentioned in the specs, but would ask more info about possible additional business rules regarding this  
- The specs documentation mention that the sectors are logical so there's no clear way to control opening and closing of sectors
- Not taking into account a vehicle entering the garage to mark an occupied spot and refuse others because it may enter and exit the garage without parking at all
- Upon loading there's no cross validation between the garage max_capacity per sector and number of spots per sector, but it should be done to check consistency
- It would've been better to create a sector table with a proper id for a production system instead of using the sector name for table keys. 


## 🧪 Request Samples
### Endpoint '/webhook'
```json
{
  "license_plate": "ZUL0005",
  "entry_time": "2025-01-01T12:00:00.000Z",
  "event_type": "ENTRY"
}
```
```json
{
  "license_plate": "ZUL0005",
  "lat": -23.561684,
  "lng": -46.655981,
  "event_type": "PARKED"
}
```
```json
{
  "license_plate": "ZUL0005",
  "exit_time": "2025-01-01T13:30:00.000Z",
  "event_type": "EXIT"
}
```
### Endpoint '/revenue'
#### Request:
```json
{
  "date": "2025-01-01",
  "sector": "A"
}
```
#### Response:
```json
{
  "amount": 101.25,
  "currency": "BRL",
  "timestamp": "2025-01-01T00:00:00Z"
}
```

## 🧪 Postman Collection
[parking_api.postman_collection.json](parking_api.postman_collection.json)