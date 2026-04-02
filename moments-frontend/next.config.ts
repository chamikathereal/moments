import type { NextConfig } from "next";

const nextConfig: NextConfig = {
  turbopack: {
    // process.cwd() provides the absolute path to your project root
    root: process.cwd(),
  },
};

export default nextConfig;
