import axios from "axios";
// import useCustomToast from "../utilities/CustomToast";
import 'react-toastify/dist/ReactToastify.css';
import { url } from "../api";
import { toast } from "react-toastify";
// import showToast from "../utilities/CustomToast";


const http = axios.create({
    // baseURL : url 
})

http.interceptors.response.use(
    (response) => {
        return response;
    },
    error => {
        const { data: responseData, status = 400 } = error.response;
        if (responseData.error || responseData.errorDescription) {
            toast.error(`Error: ${responseData.error}` || `Error: ${responseData?.errorDescription}`);
        } else {
            const { message } = responseData
            toast.error(message || `Error: ${error.message}`);
        }
    }
);

export default http;
