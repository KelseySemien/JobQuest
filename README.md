# JobQuest - Job Application Tracker

A simple web application to track job applications with status management.

## Features
- Add new job applications
- Track application status (Applied, Interviewing, Offer, Rejected)
- Delete job entries
- Clean, responsive interface

## Tech Stack
- **Backend**: Spring Boot, Java 21, H2 Database, JPA/Hibernate
- **Frontend**: HTML, CSS, JavaScript
- **Development**: VS Code, Live Server

## Getting Started

### Prerequisites
- Java 21 or higher
- Maven (included with mvnw)

### Running the Application

1. **Start the Backend**:
   ```bash
   cd backend
   ./mvnw spring-boot:run
   ```
   The backend will run on `http://localhost:8080`

2. **Start the Frontend**:
   - Open the frontend files in VS Code
   - Use Live Server extension to serve the HTML files
   - Usually runs on `http://localhost:5500`

### API Endpoints
- `GET /api/jobs` - Get all jobs
- `POST /api/jobs` - Create new job
- `DELETE /api/jobs/{id}` - Delete job by ID

## Project Structure
```
JobQuest/
├── backend/          # Spring Boot application
├── frontend/         # HTML, CSS, JS files
└── README.md
```

## Database
Uses H2 in-memory database for development. Access H2 console at `http://localhost:8080/h2-console`

## Contributing
1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request
