import vue from "@vitejs/plugin-vue";
import { defineConfig } from "vitest/config";

export default defineConfig({
  plugins: [vue()],
  server: {
    // 開発中は、/api への依頼を Java（8080番）に渡す
    proxy: { "/api": "http://localhost:8080" },
  },
  test: { environment: "jsdom" },
});
