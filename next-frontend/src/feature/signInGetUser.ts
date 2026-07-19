'use server'

interface Credentials{
    //username: string|unknown; 
    email: string|unknown; 
    password: string|unknown; 
}

//ログイン関数
const signInGetUser = async ({ email, password }: Credentials) => {

    // ログインしてレスポンスからトークンを取得
    const response = await fetch(`${process.env.API_BASE_URL}/login-email`, {
      method: "POST",
      headers: {
        "Content-Type": "application/json",
      },
      body:JSON.stringify({ 
          email:email,
          password:password,         
      }),
    });

    const jwtToken :string|null = response.headers.get('Authorization')
    //console.log(jwtToken)

  
    //トークンを使ってユーザー情報を取得
    const userResponse = await fetch(`${process.env.API_BASE_URL}/auth/user/get-function`, {
      method: "GET",
      headers: {
        "Content-Type": "application/json",
        "Authorization": jwtToken ? jwtToken.replace("Bearer","") : "",
      },
    });
    const userdata = await userResponse.json();
    //console.log(userdata)

  
    return {
        //id: userdata.user_id,
        email: userdata.email,

        // access_token: data.access,//カスタムで追加
        // user_id: userdata.id,//カスタムで追加
        // points: userdata.points,//カスタムで追加

        image: "",
        name: userdata.username,
    };
};
 
export default signInGetUser;