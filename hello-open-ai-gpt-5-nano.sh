curl https://api.openai.com/v1/responses \
  -H "Content-Type: application/json" \
  -H "Authorization: Bearer $OPENAI_API_KEY" \
  -d '{
    "model": "gpt-5-nano-2025-08-07",
    "input": "Tell me a three sentence bedtime story about a unicorn."
  }'
