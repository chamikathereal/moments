import { AuthCard } from "@/components/auth/auth-card";
import { RegisterForm } from "@/components/auth/register-form";
import Link from "next/link";

export default function RegisterPage() {
  return (
    <div className="flex flex-col items-center justify-center flex-1 w-full min-h-full px-4 py-12">
      <div className="w-full max-w-md space-y-6">
        <AuthCard
          title="Create an account"
          description="Join Moments to start sharing your travel experiences."
        >
          <RegisterForm />
        </AuthCard>

        <p className="px-8 text-sm text-center text-zinc-500">
          Already have an account?{" "}
          <Link
            href="/login"
            className="font-medium underline underline-offset-4 hover:text-black dark:hover:text-white"
          >
            Sign in
          </Link>
        </p>
      </div>
    </div>
  );
}
