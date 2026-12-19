# AWS DevOps CI/CD Pipeline

## Project Overview

This project demonstrates an end-to-end CI/CD pipeline
for a Java Spring Boot application using AWS DevOps tools.

## Architecture

GitHub -> Jenkins -> Maven -> SonarQube -> Docker
-> Trivy -> Amazon ECR -> Amazon EKS

## Technologies

- Java 17
- Spring Boot
- Maven
- Jenkins
- Git and GitHub
- SonarQube
- Docker
- Trivy
- Terraform
- AWS ECR
- AWS EKS
- Kubernetes

## Application Endpoints

GET /
GET /health
GET /version

## Prerequisites

- Java 17
- Maven 3.9+
- Docker
- AWS CLI
- Terraform
- kubectl
- Jenkins
- Trivy
- Access to an AWS account

## Build Application

mvn clean package

## Run Unit Tests

mvn test

## Build Docker Image

docker build -t aws-devops-cicd:latest .

## Run Docker Container

docker run -p 8080:8080 aws-devops-cicd:latest

## Test Application

curl http://localhost:8080/health

## Terraform

cd terraform
terraform init
terraform validate
terraform plan
terraform apply

## Kubernetes Deployment

kubectl apply -f k8s/configmap.yaml
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml

## Check Deployment

kubectl get pods
kubectl get deployments
kubectl get services

## Cleanup

kubectl delete -f k8s/
terraform destroy

Note: Terraform destroy only removes resources
managed by this Terraform configuration.
