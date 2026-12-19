variable "aws_region" {
  description = "AWS deployment region"
  type        = string
  default     = "ap-south-1"
}

variable "ecr_repository_name" {
  description = "ECR repository name"
  type        = string
  default     = "aws-devops-cicd"
}
