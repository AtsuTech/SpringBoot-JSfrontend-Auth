"use server"

    type Post = {
        id:number,
        title:string,
    }

// const fetchAllPosts = async()=>{
//     const data = await fetch('http://localhost:8080/posts')

    
//     const posts = await data.json()
//     return posts;
// }

// export default fetchAllPosts;



const fetchAllPosts = async () => {
    const response = await fetch(`http://localhost:8080/posts`, {
        method: "GET",
        headers: {
            "Content-Type": "application/json",
            //"Authorization": `JWT ${access_token}`,
        },
    });
  
    if (!response.ok) {
      return null;
    }
    const categories = await response.json();
    return categories;
}
export default fetchAllPosts;