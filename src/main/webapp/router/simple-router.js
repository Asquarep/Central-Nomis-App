import React from 'react'
import SignIn from '../views/dashboard/auth/sign-in'
// import SignUp from '../views/dashboard/auth/sign-up'
import VerifyEmailPage from '../views/dashboard/auth/VerifyEmailPage'
import VerifyMfaPage from '../views/dashboard/auth/VerifyMfaPage'


export const SimpleRouter = [
    {
        path: '/',
        element: <SignIn />
    },
    {
        path: 'auth/sign-in',
        element: <SignIn />
    },
    // {
    //     path: 'auth/sign-up',
    //     element: <SignUp />
    // },
    {
        path: 'verify-page',
        element: <VerifyEmailPage />
    }, 
    {
        path: 'mfa-verify',
        element: <VerifyMfaPage />
    },
]
