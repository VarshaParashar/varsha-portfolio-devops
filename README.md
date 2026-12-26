# Varsha Portfolio Website - DevOps Project

Spring Boot portfolio website built and deployed with a full DevOps flow.

## Flow
GitHub -> Maven build and test -> Docker image -> Jenkins pipeline -> GitHub Actions CI -> Kubernetes deployment

## Run locally
mvn clean package
java -jar target/portfolio.jar
Open http://localhost:8080

## Docker
docker build -t varsha-portfolio:latest .
docker run -d -p 8080:8080 varsha-portfolio:latest

## Kubernetes
kubectl apply -f k8s/deployment.yaml
kubectl get pods
kubectl get service
