//"use client" 

//import { Suspense, useEffect, useState } from 'react'
//import fetchAllPosts from "../repositories/post/fetch-all";
import Loading from "./loading";


//import { cacheTag, cacheLife } from 'next/cache'


// async function getP() {
//   "use cache"
//   cacheTag("articles")
//   cacheLife('hours')

//   const res = await fetchAllPosts()
//   return res
// }

export default async function Post() {

    const data = await fetch('http://localhost:8080/posts')
    const posts = await data.json()



    // const [posts,setPosts] = useState<Post[]>();
    // useEffect(()=>{
    //     const getPosts = async() =>{
    //         "use cache"
    //         try{
    //             const res = await fetchAllPosts()
    //             if(res){
    //                 setPosts(res);
    //             }
    //         }catch(e){

    //         }            
    //     }
    //     getPosts()
    // },[posts])

    //const posts = await getP();

    type Post = {
        id:number,
        title:string,
    }

    return (
        <div className="flex flex-col flex-1 items-center justify-center bg-zinc-50 font-sans dark:bg-black">
        <main className="flex flex-1 w-full max-w-3xl flex-col items-center justify-between py-32 px-16 bg-white dark:bg-black sm:items-start">

            <div className="flex flex-col items-center gap-6 text-center sm:items-start sm:text-left">
            <h1 className="max-w-xs text-3xl font-semibold leading-10 tracking-tight text-black dark:text-zinc-50">
                投稿
            </h1>

            {/* {posts && 
                <Suspense fallback={<Loading />}>
                    <ul>
                        {posts.map((post:Post) => (
                            <li key={post.id}>{post.title}</li>
                        ))}
                    </ul>
                </Suspense>           
            } */}

            {posts && 
                    <ul>
                        {posts.map((post:Post) => (
                            <li key={post.id}>{post.title}</li>
                        ))}
                    </ul>
            }


            </div>
        </main>
        </div>
    );
}
