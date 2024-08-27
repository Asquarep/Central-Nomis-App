import { createSlice } from "@reduxjs/toolkit";
import { SAVE_USER } from "../../utilities/ACTION_TYPES";


const initialState = JSON.parse(localStorage.getItem("currentUser_details")) || { id: "fake id" };

export const userSlice = createSlice({
  name: 'user',
  initialState,
  reducers: {},
  extraReducers: (builder) => {
    builder.addCase(SAVE_USER, (state, action) => {
      return action.payload; 
    });
  },
});

export const { reducer } = userSlice;
export default reducer;


// const initialState = {id:"fake id"}
// export const userSlice = createSlice({
//     name: 'user',
//     initialState,
//     reducers: {
//         saveUser: (state, action) =>{
//             state = action.payload
//         },
      
//     }
// })
// export const { actions, reducer } = userSlice
// export const { saveUser } = actions;

// export default reducer;












