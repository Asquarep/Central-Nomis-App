import { useNavigate } from "react-router-dom";

const useCustomNavigate = (url) => {
    const navigate = useNavigate()
    const confirmAccess = true;

    const customNavigate = (path) => {
      if (confirmAccess) {
        navigate(path);
      } else {
        navigate('/dashboard');
      }
    }
  
    return customNavigate;
  };

  export default useCustomNavigate;