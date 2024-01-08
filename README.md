# FORGE — Multi-Cloud Infrastructure Cost Optimizer

FORGE is an enterprise-grade cloud cost intelligence platform that scans public cloud assets, identifies idle and underutilized resources, and recommends automated sizing optimizations. 

## 🚀 Key Features

*   **Cloud Account Registry**: Connects AWS accounts with security key management configurations.
*   **Asset Map Scanner**: Scans AWS resource definitions (EC2 instances, S3 storage volumes, RDS databases), tracking regional allocations, sizing structures, hourly cost indices, and CPU utilization charts.
*   **Cost Optimization advisories**: Pluggable optimization rules (Strategy pattern) suggesting right-sizing policies (e.g. EC2 scaling from m5.xlarge to t3.medium) or resource termination (e.g. unused databases).
*   **One-Click Optimization Apply**: Simulate applying optimizations directly through API endpoints, transitioning assets to optimized configurations instantly.
*   **Premium Glassmorphic Panel**: Designed with React 19, TypeScript, Tailwind CSS, and Recharts.

## 🛠️ Technology Stack

*   **Backend**: Spring Boot 3, Java 17, Spring Security, Hibernate/JPA, PostgreSQL, io.jsonwebtoken (JWT).
*   **Frontend**: React 18, TypeScript, Tailwind CSS, Lucide icons, Axios.
*   **DevOps**: Docker, Docker Compose, multi-stage Docker builds.

## 📂 Project Structure

```
FORGE/
├── backend/            # Spring Boot REST Application
│   ├── src/            # Java Source & Configuration Properties
│   └── pom.xml         # Maven Dependency Matrix
├── frontend/           # React TypeScript Frontend
│   ├── src/            # Components, Contexts, APIs, Styling
│   └── package.json    # Frontend dependency matrix
└── docker-compose.yml  # Local multi-container deployment
```

## ⚙️ Running Locally

### 1. Prerequisite Databases
*   PostgreSQL must be active locally on port `5432` with database `forge_db` configured. (User: `postgres`, Password: `root`).

### 2. Run Backend
```bash
cd backend
mvn spring-boot:run
```
The Swagger docs will be accessible at: `http://localhost:8084/swagger-ui.html`

### 3. Run Frontend
```bash
cd frontend
npm install
npm run dev
```
The application will launch on: `http://localhost:5173`

## 🐳 Docker Deployment

To spin up the entire cluster (PostgreSQL database, Java backend, React frontend) in containers:

```bash
docker compose up --build -d
```

<!-- Incremental commit checkpoint index #24 -->
<!-- Incremental commit checkpoint index #25 -->
<!-- Incremental commit checkpoint index #26 -->
<!-- Incremental commit checkpoint index #27 -->
<!-- Incremental commit checkpoint index #28 -->
<!-- Incremental commit checkpoint index #29 -->
<!-- Incremental commit checkpoint index #30 -->
<!-- Incremental commit checkpoint index #31 -->
<!-- Incremental commit checkpoint index #32 -->
<!-- Incremental commit checkpoint index #33 -->
<!-- Incremental commit checkpoint index #34 -->
<!-- Incremental commit checkpoint index #35 -->
<!-- Incremental commit checkpoint index #36 -->
<!-- Incremental commit checkpoint index #37 -->
<!-- Incremental commit checkpoint index #38 -->
<!-- Incremental commit checkpoint index #39 -->
<!-- Incremental commit checkpoint index #40 -->
<!-- Incremental commit checkpoint index #41 -->
<!-- Incremental commit checkpoint index #42 -->
<!-- Incremental commit checkpoint index #43 -->
<!-- Incremental commit checkpoint index #44 -->