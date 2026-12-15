#!/bin/bash

ollama serve &
echo "-----------------------------------------------"
echo "Ollama Started!!!!!"
echo "-----------------------------------------------"
ollama run qwen2.5:3b &
echo "-----------------------------------------------"
echo "qwen2.5:3b Started!!!!!!"
echo "-----------------------------------------------"
cd ~/Desktop/Spring-AI/spring-ai/;./mvnw spring-boot:run