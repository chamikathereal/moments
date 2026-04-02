import type { ErrorResponse } from "@/services/model";

// This helper converts unknown API errors into readable messages.
// Good frontend code should not scatter "error?.response?.data" everywhere.
export function getApiErrorMessage(error: unknown): string {
  const maybeError = error as {
    response?: {
      data?: ErrorResponse;
    };
    message?: string;
  };

  const apiError = maybeError?.response?.data;

  if (apiError?.errors?.length) {
    return apiError.errors.join(", ");
  }

  if (apiError?.message) {
    return apiError.message;
  }

  return maybeError?.message || "Something went wrong. Please try again.";
}