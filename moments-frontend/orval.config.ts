import { defineConfig } from "orval";

export default defineConfig({
  momentsApi: {
    input: "http://localhost:8081/v3/api-docs",
    output: {
      mode: "tags-split",
      target: "./src/services/generated",
      schemas: "./src/services/model",
      client: "react-query",
      httpClient: "axios",
      clean: true,
      prettier: true,
      override: {
        mutator: {
          path: "./src/lib/axios.ts",
          name: "customAxios",
        },
      },
    },
  },
});