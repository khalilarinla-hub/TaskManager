# TaskManager Application

##  Author
Khalil Arinla

ACS201

khalil.arinla@student.kdg.be

##  Overview

The **TaskManager** is a simple web-based task management system built using the Spring Boot framework. It enables users to:
- View a list of tasks
- Add new tasks
- Toggle task completion
- Delete tasks

The frontend is a basic HTML/JavaScript interface styled with CSS. The project focuses on simplicity while meeting modern software engineering practices using **Docker**, **NGINX reverse proxy**, and **Azure cloud deployment**.

---

##  Project Structure

```
taskmanager/
├── backend/               # Spring Boot backend (Java)
│   ├── Dockerfile
│   └── src/...
├── nginx/                 # NGINX configuration
│   └── nginx.conf
├── secrets/               # Secrets like db_password.txt
├── docker-compose.yml     # Multi-service configuration
└── README.md              # Project documentation
```

---

##  Technologies & Why They Were Chosen

| Technology                 | Purpose                       | Reason                                       |
|----------------------------|-------------------------------|----------------------------------------------|
| **Spring Boot**            | RESTful backend               | Widely adopted, easy to set up               |
| **PostgreSQL**             | Relational DB                 | Lightweight and ideal for production         |
| **Thymeleaf**              | Server-side HTML rendering    | Integrates well with Spring Boot             |
| **JavaScript + Fetch API** | Frontend logic                | Simple, browser-native                       |
| **Docker**                 | Containerization              | Consistent environment, easier deployment    |
| **Docker Compose**         | Multi-container orchestration | Manages backend, db, nginx services together |
| **OPENSSL**                | HTTPS Encryption              | Generate Self-Signed Certificates            |
| **NGINX**                  | Reverse proxy                 | Industry standard, easy HTTPS setup          |
| **Azure VM**               | Deployment                    | Reliable cloud hosting                       |

---

##  Setup and Deployment

###  Local Setup
1. Clone the project.
2. Run:
   ```bash
   docker compose up --build
   ```
4. Access via: `http://localhost/`

###  Azure Deployment
1. Create a VM (e.g. Ubuntu 22.04).
2. SSH into the VM.
    ```bash
   ssh -i taskmanager-vm_key.pem azureuser@<your-public-ip>
   ```
3. Install docker and Docker Compose
4. Upload your project using SCP:
   ```bash
   scp -i taskmanager-vm_key.pem -r ./taskmanager azureuser@<ip>:/home/azureuser/
   ```
5. start the app:
   ```bash
   docker compose up --build -d
   ```
6. Visit the app via VM's public IP.

---

##  NGINX Configuration

Reverse proxy configured to:
- Forward `/api` calls to Spring Boot
- Serve static files (JS, CSS)
- Handle HTTPS and domain mapping (e.g., DuckDNS)

---

##  Testing

Used:
- `test.http` files for API endpoint testing
- Browser interaction for full flow (Add, Toggle, Delete)

All tests passed for the final deployed instance.

---



---

