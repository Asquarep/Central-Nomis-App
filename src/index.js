import React from "react";
import ReactDOM from "react-dom/client";
import App from "./App";


//router
import { createBrowserRouter, RouterProvider } from "react-router-dom";
//store
import { Provider } from "react-redux";
//reducer
import { store } from "./main/webapp/store";

import Index from "./main/webapp/views/dashboard/auth/sign-in";
import { IndexRouters } from "./main/webapp/router";
import { SimpleRouter } from "./main/webapp/router/simple-router";
import { DefaultRouter } from "./main/webapp/router/default-router";
import { ToastContainer, toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';

const router = createBrowserRouter(
  [
    {
      path: "/",
      element: <Index />,
    },
    ...DefaultRouter,
    ...IndexRouters,
    ...SimpleRouter,
  ],
  { basename: process.env.PUBLIC_URL }
);

ReactDOM.createRoot(document.getElementById("root")).render(
  <React.StrictMode>
    <Provider store={store}>
      <App>
        <RouterProvider router={router}></RouterProvider>
        <ToastContainer />
      </App>
    </Provider>
  </React.StrictMode>
);


