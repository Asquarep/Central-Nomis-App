import { useNavigate } from "react-router-dom";
import { DefaultRouter } from "./main/webapp/router/default-router";

const useCustomNavigate = () => {
  // get logged in user details, check permission
    const navigate = useNavigate()
    const confirmAccess = true;
    const allRoutes = [...DefaultRouter];


    const confirmAccessMethod = () => {
      // take the path, get it's route, compare logged in user's permissions with route permissions
      // if logged in user has route permission, navigate

    }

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