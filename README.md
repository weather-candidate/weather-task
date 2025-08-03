# Weather Forecast Aggregator

This Java application fetches a list of cities and retrieves the current weather for each one using the OpenWeatherMap API.

## ✅ How to Build & Run

### Prerequisites
- Java 8 or higher 
- Maven 3.x

### Build the project
mvn clean install


### (Run the project)
mvn exec:java -Dexec.mainClass="org.example.Main"
### Or run directly from IntelliJ via the main method


Rate Limiting
The app sleeps for 500–1500ms before each weather API request.
It detects HTTP 429 errors (rate limit exceeded) and skips that request.


Concurrency
This version uses sequential requests for simplicity and stability.
With more time: could use ExecutorService for parallel city processing.

Improvements With More Time
Add retry logic
Use a configuration file for API endpoints and keys
Add caching and unit tests
Save the results to a local CSV file or in-memory database 
Add a Dockerfile to run the application in a container
