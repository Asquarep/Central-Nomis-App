import { useNavigate } from "react-router-dom";
import { authentication } from "../apiHelpers/authentication";
import { IndexRouters } from "../router";
import { DefaultRouter } from "../router/default-router";
import { useSelector } from "react-redux";

const useCustomNavigate = () => {
  const loggedInUser = useSelector(state => state.user)

  // console.log("loggedInUser updated", loggedInUser);
  // get logged in user details, check permission
    const navigate = useNavigate()
    // const confirmAccess = true;
    const allRoutes = [...DefaultRouter, ...IndexRouters];

    // console.log(allRoutes);
  

    // const confirmAccess = (path) => {

    //   // take the path, get it's route, compare logged in user's permissions with route permissions
    //   // if logged in user has route permission, navigate

    //   const currentUser = authentication.getCurrentUserDetails();
    //   if (!currentUser) {
    //     console.log("No current user details available.");
    //     return false;
    //   }

    //   const identifiedRoute = allRoutes?.[0]?.children
    //   const route = identifiedRoute.find(route => route.path === path);

    //   if (!route) {
    //     console.log("Route not found.");
    //     return false;
    //   }

      
    //   // console.log('Route', route);   
      
    //   const userPermissions = currentUser.permissions || [];
    //   const routePermissions = route.permissions || [];
  
    //   console.log("User Permissions:", userPermissions);
    //   console.log("Route Permissions:", routePermissions);
  
    //   return routePermissions.every((permission) => userPermissions.includes(permission));
    // }

    const confirmAccess = async (path) => {
      // return false

      // const currentUser = await authentication.getCurrentUserDetails();
    
      const identifiedRoute = allRoutes?.[0]?.children;
      const route = identifiedRoute?.find((route) => route.path === path);

      console.log("route", route);
      console.log("path", path);
    
      if (!route) {
        console.log("Route not found.");
        return false;
      }
    
      const userPermissions = loggedInUser?.permissions || [];
      const routePermissions = route?.permissions || [];
    
      console.log("User Permissions:", userPermissions);
      console.log("Route Permissions:", routePermissions);
    
      for(let i = 0; i < userPermissions.length; i++){
        if(routePermissions.includes(userPermissions[i])){
          return true
        }
      }
      return false
    };

    // console.log("confirm acccess",confirmAccess('/menus'))
    

    const customNavigate = (path, stateData) => {
      if (confirmAccess(path)) {
        console.log("access")
        navigate(path, {state: stateData});
      } else {
        navigate('/dashboard');
      }
    }
  
    return customNavigate;
  };

  export default useCustomNavigate;
