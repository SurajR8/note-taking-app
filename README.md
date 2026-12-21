# Note Taking App - Jenkins CI/CD Lab

A simple Spring Boot note-taking web application built for learning CI/CD.

## Features

- Create notes
- View notes
- Edit notes
- Delete notes
- In-memory storage
- No database
- Simple HTML/CSS/JavaScript UI
- REST API
- Automated tests
- Docker support
- Jenkins CI/CD support

> Notes are stored only in memory. Restarting the application/container removes all notes.

## Technology

- Java 17
- Spring Boot
- Maven
- HTML/CSS/JavaScript
- JUnit / Spring MockMvc
- Docker
- Jenkins
- SonarQube
- Docker Hub

## Run locally

Build and test:

```bash
mvn clean verify
```

Start the application:

```bash
mvn spring-boot:run
```

Open:

```text
http://localhost:8080
```

## REST API

### Get all notes

```http
GET /api/notes
```

### Get one note

```http
GET /api/notes/{id}
```

### Create note

```http
POST /api/notes
Content-Type: application/json

{
  "title": "Jenkins Lab",
  "content": "Learn CI/CD end to end"
}
```

### Update note

```http
PUT /api/notes/{id}
Content-Type: application/json

{
  "title": "Jenkins CI/CD Lab",
  "content": "GitHub -> Jenkins -> Maven -> SonarQube -> Docker"
}
```

### Delete note

```http
DELETE /api/notes/{id}
```

## Docker

Build:

```bash
mvn clean package
docker build -t note-taking-app:local .
```

Run on port 8082:

```bash
docker run -d --name note-taking-app -p 8082:8080 note-taking-app:local
```

Open:

```text
http://localhost:8082
```

Check container:

```bash
docker ps
```

View logs:

```bash
docker logs note-taking-app
```

Stop:

```bash
docker stop note-taking-app
```

Remove:

```bash
docker rm note-taking-app
```

## Jenkins Pipeline

Pipeline flow:

```text
GitHub
   |
   v
Jenkins Checkout
   |
   v
Maven Build + Test
   |
   v
SonarQube
   |
   v
Docker Build
   |
   v
Docker Hub Push
```

### Jenkins configuration

1. Create a Pipeline job.
2. Select **Pipeline script from SCM**.
3. Select Git.
4. Add your GitHub repository URL.
5. If private, use Jenkins credential ID:

```text
github-creds
```

6. Jenkins should automatically find the `Jenkinsfile`.

### SonarQube

Configure your SonarQube server in Jenkins with:

```text
SonarQube-Local
```

### Docker Hub

Change this in `Jenkinsfile`:

```text
YOUR_DOCKERHUB_USERNAME/note-taking-app
```

Create a Jenkins username/password credential:

```text
dockerhub-creds
```

Use your Docker Hub username and access token/password as appropriate.

## Important Jenkins Docker requirement

The Jenkins agent must have access to Docker and the Docker CLI.

For a Jenkins container running Docker builds, configure Docker access appropriately for your lab environment.

## Future CI/CD additions

Once the basic pipeline works, add stages one at a time:

```text
Checkout
   |
Maven Build
   |
Unit Test
   |
SonarQube
   |
Trivy Scan
   |
Docker Build
   |
Docker Hub Push
   |
Deploy to OpenShift
```
