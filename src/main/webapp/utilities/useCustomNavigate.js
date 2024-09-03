import { useNavigate } from "react-router-dom";
import { IndexRouters } from "../router";
import { DefaultRouter } from "../router/default-router";
// import { SimpleRouter } from "../router/simple-router";
import { useSelector } from "react-redux";
import { useEffect, useState } from "react";
import { toast } from "react-toastify";

// This file does custom navigation logic on the application. 
// It takes the path and checks the current logged in user's 
// permissions against the path's required permissions, and compares, before allowing the user to navigate
const useCustomNavigate = () => {
  const loggedInUser = useSelector(state => state.user)
    const navigate = useNavigate()
    const [allAvailableRoutes, setAllAvailableRoutes] = useState([])
    const allRoutes = [...DefaultRouter[0].children, ...IndexRouters];
    // const simpleRoutes = [...SimpleRouter];
    const simpleRoutes = [];

    useEffect(()=> {
      if (allRoutes !== null && allRoutes !== undefined && allRoutes.length > 0){
        const collectedChildren = allRoutes.map((each) => {
            return each
          }
        )
        setAllAvailableRoutes(collectedChildren)
      }
    },[])

    
    
    const confirmAccess = (path) => {
      if (path.startsWith("../")){
        path = path.substring(3, path.length)
      }
      let route;

      route = simpleRoutes.find((one) => one.path === path)
      if (route !== null && route !== undefined) {
        return true;
      }

      route = allAvailableRoutes.find((one) => one.path === path);
      if (!route) {
        return false;
      }
      if (!route.permissions){
        return true;
      }
      const userPermissions = loggedInUser?.permissions || [];
      const routePermissions = route?.permissions || [];
    
      for(let i = 0; i < routePermissions.length; i++){
        if(userPermissions.includes(routePermissions[i])){
          return true
        }
      }
      return false
    };

    const customNavigate = (path, stateData) => {
      if (confirmAccess(path)) {
        navigate(path, {state: stateData});
      } else {
        toast.error("Sorry, you do not have the right permissions to access that resource. Kindly contact admin.")
        // navigate('dashboard');
      }
    }
  
    return customNavigate;
  };

  export default useCustomNavigate;
