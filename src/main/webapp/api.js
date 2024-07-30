import Cookies from 'js-cookie'


export const url = "/api/v1/";
// export const url = "http://localhost:8080/api/v1/";


export const getToken = () => {
  return Cookies.get("jwt")
  // return "eyJhbGciOiJIUzUxMiJ9.eyJzdWIiOiJndWVzdEBsYW1pc3BsdXMub3JnIiwiYXV0aCI6IlN1cGVyIEFkbWluIiwibmFtZSI6Ikd1ZXN0IEd1ZXN0IiwiZXhwIjoxNjg3OTM3MjYxfQ.nuYrhZGw4YQsMNiivx5IW4rpRO-OBowj-Ah1g1KHE_9vC0TpUn_8ICHOlMT-Gf3mfWbe4CsbYF4dv1zGVAo1MQ"
}
export const setToken = (token) => {
  Cookies.set("jwt", token, {secure: false})
  localStorage.setItem('jwt', token)
}

export const removeToken = () => {
  Cookies.remove('jwt')
}