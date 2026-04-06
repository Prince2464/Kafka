# Driver Location Tracking System

A beginner-friendly Spring Boot + Apache Kafka project that tracks driver locations in real-time on a live map.

## Tech Stack
- **Spring Boot 3.2** — REST API + WebSocket server
- **Apache Kafka** — Message streaming
- **Leaflet.js** — Interactive map (OpenStreetMap)
- **STOMP over SockJS** — Real-time WebSocket updates

## Project Structure
```
src/main/java/com/drivertracker/
├── DriverTrackerApplication.java     # Main entry point
├── config/
│   ├── KafkaConfig.java              # Topic creation
│   └── WebSocketConfig.java          # STOMP/WebSocket setup
├── model/
│   └── DriverLocation.java           # Data model
├── producer/
│   └── DriverLocationProducer.java   # Simulates driver GPS updates
├── consumer/
│   └── DriverLocationConsumer.java   # Reads Kafka, pushes via WebSocket
├── service/
│   └── DriverLocationService.java    # In-memory location store
└── controller/
    └── DriverController.java         # REST API endpoints

src/main/resources/
├── application.yml                   # App + Kafka config
└── static/
    └── index.html                    # Live map UI (Leaflet.js)

docker-compose.yml                    # Kafka + Zookeeper setup
```

## How to Run

### Step 1 — Start Kafka
```bash
docker-compose up -d
```

### Step 2 — Run the Spring Boot App
```bash
mvn spring-boot:run
```

### Step 3 — Open the Map
```
http://localhost:8080/index.html
```

## REST API Endpoints
| Method | URL | Description |
|--------|-----|-------------|
| GET | `/drivers` | List all drivers with latest location |
| GET | `/drivers/{id}` | Get a specific driver's location |

## How It Works
```
[Scheduler every 3s]
      ↓ DriverLocation JSON
[Kafka Producer] → topic: driver-location
      ↓
[Kafka Consumer]
      ├── DriverLocationService (ConcurrentHashMap in memory)
      └── SimpMessagingTemplate → WebSocket /topic/locations
                                          ↓
                                [Browser — index.html]
                                SockJS + STOMP client
                                          ↓
                                Leaflet.js marker updates
```

## Requirements
- Java 17+
- Maven 3.8+
- Docker + Docker Compose
