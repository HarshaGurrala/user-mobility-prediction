import axios from "axios";


const api = axios.create({

      baseURL:"https://user-mobility-prediction.onrender.com",

    headers:{

        "Content-Type":"application/json"

    }

});



// Attach JWT automatically

api.interceptors.request.use(

(config)=>{


const token = localStorage.getItem(
    "token"
);



if(token){

    config.headers.Authorization =
    `Bearer ${token}`;

}



return config;


},


(error)=>{


return Promise.reject(error);


}

);



export default api;