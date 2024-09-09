import React from 'react'
import SignIn from '../views/dashboard/auth/sign-in'
import SignUp from '../views/dashboard/auth/sign-up'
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
    {
        path: 'auth/sign-up',
        element: <SignUp />
    },
    // {
    //     path: 'auth/confirm-mail',
    //     element: <ConfirmMail />
    // },
    // {
    //     path: 'auth/lock-screen',
    //     element: <LockScreen />
    // },
    // {
    //     path: 'auth/recoverpw',
    //     element: <Recoverpw />
    // },
    // {
    //     path: 'errors/error404',
    //     element: <Error404 />
    // },
    // {
    //     path: 'errors/error500',
    //     element: <Error500 />
    // },
    // {
    //     path: 'errors/maintenance',
    //     element: <Maintenance />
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
