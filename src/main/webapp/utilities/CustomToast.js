import { toast, Slide } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

const useCustomToast = () => {

    const showToast = ({ message, position = "top-right", delay = 3000, isStatic = false }) => {
        toast(message,{
            position: position,
            autoClose: delay,
            hideProgressBar: isStatic,
            closeOnClick: !isStatic,
            pauseOnHover: true,
            transition: Slide
        })
    }

    return showToast

}

export default useCustomToast;