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
    userHasRole,
    fetchMe
};


const getRequestOptions = (type) => {
    return  {
        method: type,
        headers: { 'Content-Type': 'application/json' },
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
        user = await fetchMe();
        console.log("user", user);
        return user.enabled;
    });
    
    return user.enabled;
}

function logout(history) {

            localStorage.clear();
            // you can also like localStorage.removeItem('Token');
            // window.location.href = "/login";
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

    apiHelper
        .getResource(`${url}account`)
        .then((response) => {
            localStorage.setItem('currentUser_Permission', response.data.permissions);
            localStorage.setItem('currentUser_details', response.data);
            return response.data;
        })
        .catch((error) => {
            // console.log("was error");
            return null;
        });
}
async function getCurrentUserDetails(){
    const currentUser = JSON.parse(localStorage.getItem("currentUser_details"))

    if (currentUser !== null || currentUser !== undefined) {
        return currentUser
    } else {
        return fetchMe()
    }
}

