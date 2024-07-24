import { useNavigate } from "react-router-dom";

const useCustomNavigate = () => {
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