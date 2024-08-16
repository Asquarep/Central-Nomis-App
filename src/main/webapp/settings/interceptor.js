import axios from "axios";
// import useCustomToast from "../utilities/CustomToast";
import 'react-toastify/dist/ReactToastify.css';
import { toast } from "react-toastify";
// import showToast from "../utilities/CustomToast";
import { authentication } from '../apiHelpers/authentication';

const http = axios.create({
    // baseURL : url 
})

http.interceptors.response.use(
    (response) => {
        return response;
    },
    error => {
        console.log("error here", error);
        const { data: responseData, status } = error.response;
        if (status == 401) {
            console.log("it is not here");
            authentication.logout()
            toast.error(`Error: Invalid Token`);
        }
        if (responseData.error || responseData.errorDescription) {
            console.log("it came in here def");
            toast.error(`Error: ${responseData?.error || responseData?.errorDescription}`);
        } else {
            console.log("It is now here");
            const { message } = responseData
            toast.error(message || `Error: ${error.message}`);
        }
    }
);

export default http;
