import axios from "axios";
import { token } from "../api";


export const apiHelper = {
    getResource,
    postResource,
    postUnauthenticatedResource,
    putResource,
    deleteResource
};

const getRequestOptions = (type) => {
    return {
        method: type,
        headers: { 
            'Content-Type': 'application/json',
            "Authorization": `Bearer ${token}`
         },
        // body: requestBody
    };
}

async function getResource (url) {
    const requestOptions = getRequestOptions('GET');
    try {
        return axios.get(url, requestOptions).then((response) =>{
            return response.data;
        });
    } catch (error) {
        console.log(error);
    }
}

async function getResourceWithExtraOptions (url, extraOptions) {
    const requestOptions = getRequestOptions('GET');
    try {
        return axios.get(url, {...requestOptions, ...extraOptions}).then((response) =>{
            return response.data;
        });
    } catch (error) {
        console.log(error);
    }
}

async function postResource (url, body, extraOptions) {
    const requestOptions = getRequestOptions('POST');
    try {
        return axios.post(url, body, {...requestOptions, ...extraOptions}).then((response) =>{
            return response.data;
        });
    } catch (error) {
        console.log(error);
    }


}

async function postUnauthenticatedResource (url, body) {
    
    try {
        return axios.post(url, body).then((response) =>{
            return response.data;
        });
    } catch (error) {
        console.log(error);
    }


}

async function putResource (url, body, extraOptions) {
    const requestOptions = getRequestOptions('PUT');
    try {
        return axios.put(url, body, {...requestOptions, ...extraOptions}).then((response) =>{
            return response.data;
        });
    } catch (error) {
        console.log(error);
    }


}

async function deleteResource (url, extraOptions) {
    const requestOptions = getRequestOptions('DELETE');
    try {
        return axios.delete(url, {...requestOptions, ...extraOptions}).then((response) =>{
            return response.data;
        });
    } catch (error) {
        console.log(error);
    }
}