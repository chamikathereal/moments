import axios, { AxiosRequestConfig } from "axios";

const AXIOS_INSTANCE = axios.create({
  baseURL: "http://localhost:8081",
  headers: {
    "Content-Type": "application/json",
  },
});

export const customAxios = <T>(config: AxiosRequestConfig): Promise<T> => {
  return AXIOS_INSTANCE({
    ...config,
  }).then(({ data }) => data);
};

export default AXIOS_INSTANCE;