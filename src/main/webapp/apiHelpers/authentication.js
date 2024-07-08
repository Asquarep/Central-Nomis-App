import axios from "axios";
import { url, token } from "../api";
import { apiHelper } from "./apiHelper";
import useCustomNavigate from "../utilities/useCustomNavigate";

// const currentUserSubject = new BehaviorSubject(JSON.parse(localStorage.getItem('currentUser')));

//const currentUserPermissions = localStorage.getItem('currentUser_Permission') ? new BehaviorSubject(JSON.parse(localStorage.getItem('currentUser_Permission'))) : null;

export const authentication = {
    login,
    logout,
    getCurrentUserRole,
    getCurrentUser,
    getCurrentUserDetails,
    userHasRole,
    fetchMe
};


const getRequestOptions = (type) => {
    return  {
        method: type,
        headers: { 
            'Content-Type': 'application/json',
            'Authorization': `Bearer ${token}`
         },
        // body: requestBody
    };
}

async function login(body, remember) {
    // const requestOptions = getRequestOptions('POST')
    let user;
    await apiHelper
    .postUnauthenticatedResource(`${url}auth/authenticate`, body)
    .then(async (response) => {
        localStorage.setItem('jwt', response.token);
        await axios.get(`${url}users/account`, { 
            'Content-Type': 'application/json',
            headers: { Authorization: `Bearer ${response.token}` }
         }).then(async (res) => {
            user = res.data
            localStorage.setItem('currentUser_Permission', JSON.stringify(res.data.permissions));
            localStorage.setItem('currentUser_details', JSON.stringify(res.data));
         }).catch((error) => {
            console.log(error);
         })
        // user = await fetchMe();
        return user.enabled;
    }).catch((error) => {
        console.log(error);
    });
    
    return user?.enabled;
}

function logout(history) {

            localStorage.clear();
            // you can also like localStorage.removeItem('Token');
            window.location.href = "/auth/sign-in";
            // console.log(history)
            // history.push('/login');
             // remove user from local storage to log user out
}

function getCurrentUserRole() {

    const currentUserPermissions = localStorage.getItem('currentUser_Permission') != null ? JSON.parse(localStorage.getItem('currentUser_Permission')) : null;
    if(!currentUserPermissions){
        return [];
    }
    // fetch all the permissions of the logged in user
    const permissions = currentUserPermissions;
    if(!permissions || permissions.length < 1){
        return [];
    }
    return permissions;
}

function userHasRole(role){
    const userRoles = getCurrentUserRole();
    if(role && role.length > 0 && userRoles.find(one => one === role) !== null){
        return false;
    }
    return true;
}

function getCurrentUser(){
    return JSON.parse(localStorage.getItem('currentUser'));
}

async function fetchMe(){
    // const requestOptions = getRequestOptions("GET")
    const user = 

    apiHelper
        .getResource(`${url}users/account`, {})
        .then((response) => {
            console.log(response);
            localStorage.setItem('currentUser_Permission', JSON.stringify(response.permissions));
            localStorage.setItem('currentUser_details', JSON.stringify(response));
            return response.data;
        })
        .catch((error) => {
            // console.log("was error");
            return null;
        });

        return user;
}
async function getCurrentUserDetails(){
    const currentUser = JSON.parse(localStorage.getItem("currentUser_details"))

    if (currentUser !== null || currentUser !== undefined) {
        return currentUser
    } else {
    const user = await fetchMe()
    console.log(user);
        return user
    }
}

