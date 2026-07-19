import NextAuth from "next-auth"

import Credentials from "next-auth/providers/credentials"
import { use } from "react"
import signInGetUser from "@/feature/signInGetUser"
// Your own logic for dealing with plaintext password strings; be careful!
//import { saltAndHashPassword } from "@/utils/password"


//テスト用ログイン関数
function getUserFromDb({email,password}:{email:string|unknown,password:string|unknown}){
    return{
        //id: 0,
        email: "ts@ta.com",
        image: "",
        name: "test",
    }
}

 
export const { handlers, signIn, signOut, auth } = NextAuth({
    providers: [
        Credentials({
            // You can specify which fields should be submitted, by adding keys to the `credentials` object.
            // e.g. domain, username, password, 2FA token, etc.
            credentials: {
                email: {},
                password: {},
            },
            authorize: async (credentials) => {
                let user = null
        
                // user = await getUserFromDb({
                //     email:credentials.email,
                //     password:credentials.password
                // })

                user = await signInGetUser({
                    //username:credentials.email,
                    email:credentials.email,
                    password:credentials.password
                })
                
        
                if (!user) {
                // No user found, so this is their first attempt to login
                // Optionally, this is also the place you could do a user registration
                throw new Error("Invalid credentials.")
                }
        
                // return user object with their profile data
                return user
            },
        }),
    ],
})