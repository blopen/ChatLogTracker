#!/bin/bash

echo "Testing ChatGPT Logger API"
echo "-------------------------"

BASE_URL="http://localhost:5000/api/logs"

echo -e "\n1. Get current log statistics..."
curl -s -X GET "$BASE_URL/stats" | jq

echo -e "\n2. Creating a new chat log..."
curl -s -X POST "$BASE_URL" | jq

echo -e "\n3. Adding a new chat entry..."
curl -s -X POST "$BASE_URL/entries" \
  -H "Content-Type: application/json" \
  -d '{
    "input": "Tell me about artificial intelligence",
    "output": "Artificial Intelligence (AI) refers to the simulation of human intelligence in machines that are programmed to think and learn like humans. The term can also be applied to any machine that exhibits traits associated with the human mind such as learning and problem-solving."
  }' | jq

echo -e "\n4. Adding another chat entry..."
curl -s -X POST "$BASE_URL/entries" \
  -H "Content-Type: application/json" \
  -d '{
    "input": "What are some applications of AI?",
    "output": "AI has numerous applications including: natural language processing (like chatbots), recommendation systems, autonomous vehicles, facial recognition, medical diagnosis, fraud detection, smart assistants, content creation, and much more."
  }' | jq

echo -e "\n5. Getting all entries..."
curl -s -X GET "$BASE_URL/entries" | jq

echo -e "\n6. Getting updated statistics..."
curl -s -X GET "$BASE_URL/stats" | jq

echo -e "\nAPI test completed!"