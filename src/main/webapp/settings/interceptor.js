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
        // alert("ERROR")
        if (error.response) {
            const { data: responseData, status } = error.response;
            if (status == 401) {
                toast.error(`Error: Unauthorized`);
                authentication.logout()
            }
            if (responseData.error || responseData.errorDescription) {
                toast.error(`Error: ${responseData?.error || responseData?.errorDescription}`);
            } else {
                const { message } = responseData
                toast.error(message || `Error: ${error.message}`);
            }
        } else if (error.message) {
            toast.error(`Error: ${error.message}`);
            
        } else if (error.code) {
            toast.error(`Error: ${error.code}`);
            
        }
    }
);

export default http;
