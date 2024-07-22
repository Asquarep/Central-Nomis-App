import axios from "axios";
// import useCustomToast from "../utilities/CustomToast";
// import 'react-toastify/dist/ReactToastify.css';
import { url } from "../api";
import { toast } from "react-toastify";


const http = axios.create({
    baseURL : url 
})

// const toast = useCustomToast();

console.log("HELLO FROM INTERCEPTOR");

// Add authentication headers to requests
// http.interceptors.request.use(function (config) {
//     const authenticationHeader = authHeader();
//     if (authenticationHeader) {
//         config.headers = authenticationHeader;
//     } else {
//         console.log('There is not token yet...');
//     }
//     return config;
// });


http.interceptors.response.use(
    (response) => {
        // if (response?.config?.method.toUpperCase() !== "GET") {
        //     console.log(response.data.message)
        // }
        toast(response.data.message || " success ");
        return response;
    },
    error => {
        const { data: responseData, status = 400 } = error.response;
        const { message } = responseData

        toast(message || " no response ");
    }
);

export default http;
