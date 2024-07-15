import { useNavigate } from "react-router-dom";

const useCustomNavigate = (url) => {
    const navigate = useNavigate()
    const confirmAccess = true;

    const customNavigate = (path, stateData) => {
      if (confirmAccess) {
        navigate(path, {state: stateData});
      } else {
        navigate('/dashboard');
      }
    }
  
    return customNavigate;
  };

  export default useCustomNavigate;