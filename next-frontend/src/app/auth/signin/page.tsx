"use client"

import { signIn } from "next-auth/react"


import { useEffect } from "react";
import { redirect } from "next/navigation";
import { useSession } from "next-auth/react";
 
function SignIn() {
  const credentialsAction = (formData: FormData) => {
    signIn("credentials", {
        email:formData.get("email"),
        password:formData.get("password"),
    })
    alert(formData.get("email")+"でログイン");
  }

  const { data: session, status } = useSession();
  useEffect(() => {
      if (status === "authenticated") {
          redirect("/");
      }
  },[session])

  return (
    <form className="mx-auto bg-white mt-5 p-4 space-y-2" action={credentialsAction}>
      <label className="block text-black" htmlFor="credentials-email">
        Email
        <input className="border p-2" type="text" id="credentials-email" name="email" />
      </label>
      <label className="block text-black" htmlFor="credentials-password">
        Password
        <input className="border p-2" type="password" id="credentials-password" name="password" />
      </label>
      <input type="submit" value="Sign In" className="bg-blue-600 text-white p-3" />
    </form>
  )
}

export default SignIn;