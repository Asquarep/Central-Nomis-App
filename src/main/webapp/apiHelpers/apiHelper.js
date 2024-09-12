import { getToken, token } from "../api";
import http from "../settings/interceptor";


export const apiHelper = {
    getResource,
    postResource,
    postUnauthenticatedResource,
    putResource,
    deleteResource
};

const getRequestOptions = async (type) => {
    const jwtToken = getToken()
    return {
        method: type,
        headers: { 
            'Content-Type': 'application/json',
            "Authorization": `Bearer ${jwtToken}`
         },
    };
}

async function getResource (url) {
    // const requestOptions = await getRequestOptions('GET');
    // try {
    //     return http.get(url, requestOptions).then((response) =>{
    //         return response.data;
    //     }).catch((error) => {
    //     });
    // } catch (error) {
    //     console.log(error.message);
    // }
    try {
        const requestOptions = await getRequestOptions("GET");
        const response = await http.get(url, {
          ...requestOptions
        });
        return response.data;
      } catch (error) {
        // throw new Error(`Failed to get resource to ${url}`);
      }
}

async function getResourceWithExtraOptions(url, extraOptions) {
    const requestOptions = getRequestOptions('GET');
    try {
        return http.get(url, {...requestOptions, ...extraOptions}).then((response) =>{
            return response.data;
        }).catch((error) => {
        });
    } catch (error) {
        console.log(error);
    }
}

async function postResource(url, body, extraOptions = {}) {
  try {
    const requestOptions = await getRequestOptions("POST");
    const response = await http.post(url, body, {
      ...requestOptions,
      ...extraOptions,
    });
    return response.data;
  } catch (error) {
    // throw new Error(`Failed to post resource to ${url}`);
  }
}

async function postUnauthenticatedResource (url, body) {
    
    try {
        return http.post(url, body).then((response) =>{
            return response.data;
        }).catch((error) => {
        });
    } catch (error) {
    }


}

async function putResource (url, body, extraOptions) {
    const requestOptions = await getRequestOptions('PUT');
    try {
        return http.put(url, body, {...requestOptions, ...extraOptions}).then((response) =>{
            return response.data;
        }).catch((error) => {
        });
    } catch (error) {
    }


}

async function deleteResource (url, extraOptions) {
    const requestOptions = await getRequestOptions('DELETE');
    try {
        return http.delete(url, {...requestOptions, ...extraOptions}).then((response) =>{
            return response?.data;
        }).catch((error) => {
        });
    } catch (error) {
    }
}