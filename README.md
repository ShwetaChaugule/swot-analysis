# Swot-Analyzer
This is a Spring Boot web application that allows users to input their Strengths, Weaknesses, Opportunities, and Threats and generates a suggestion using the SWOT Matrix.

## Technology Used
- Java 17+
- Spring Boot
- Thymeleaf (for UI rendering)
- HTML & CSS
- Maven

## Project Structure
-  SWOTController.java: Handles form and result logic
-  SwotService.java: Business logic for suggestion
-  input.html: Form UI
-  result.html: SWOT matrix output

## How to Run the Project
1. Open the project in IDE (e.g. IntelliJ).
2. Run the main application: `SwotAnalysisApplication.java`
3. Open browser and go to: `http://localhost:8080`
4. Enter SWOT data and submit

## Logic Summary
- A user submits SWOT data via a form.
- The backend processes the request using Spring Boot.
- Data is passed to a submit template via `Model`.
- The submit page renders the data into a readable SWOT matrix using Thymeleaf.

## Screenshots
screenshots are here:
- input.png
- submit.png

