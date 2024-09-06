import React from 'react'
import Index from '../views/dashboard/index'
import UserAdd from '../views/dashboard/app/user-add';
import UserList from '../views/dashboard/app/user-list';
import Default from '../layouts/dashboard/default';
import Households from '../views/dashboard/beneficiaries/household';
import CaregiverInfo from '../views/dashboard/beneficiaries/caregiverinfo';
import Enrollment from '../views/dashboard/beneficiaries/enrollment';
import Beneficiary from '../views/dashboard/beneficiaries/beneficiary';
import UploadStatus from '../views/dashboard/data/uploadstatus';
import UploadData from '../views/dashboard/data/uploaddata';
import UserGroups from '../views/dashboard/app/RolesList';
import Report from '../views/dashboard/reports/report';
import Organization from '../views/dashboard/organizations/organization';
import CboProjects from '../views/dashboard/cboProjects/CboProjects';
import NewOrganization from '../views/dashboard/organizations/new-organization';
import Account from '../views/dashboard/accounts/account';
import Setting from '../views/dashboard/settings/setting';
import RolesAdd from '../views/dashboard/app/RolesAdd';
import MenuManagements from '../views/dashboard/menuManagements/MenuManagements';
import SyncConfig from '../views/dashboard/data/SyncConfig';
import ServerConfig from '../views/dashboard/data/ServerConfig';
import SignIn from '../views/dashboard/auth/sign-in';
import SignUp from '../views/dashboard/auth/sign-up';
import VerifyEmailPage from '../views/dashboard/auth/VerifyEmailPage';
import VerifyMfaPage from '../views/dashboard/auth/VerifyMfaPage';



export const DefaultRouter = [
    {
        path: '/',
        element: <Default />,
        children: [
            {
                path: 'dashboard',
                element: <Index />
            },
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
            {
                path: 'verify-page',
                element: <VerifyEmailPage />
            }, 
            {
                path: 'mfa-verify',
                element: <VerifyMfaPage />
            },
            {
                path: 'dashboard/app/user-add',
                element: <UserAdd />
            },
            {
                path: 'dashboard/app/user-list',
                element: <UserList />
            },
            {
                path: 'system-configuration/userList',
                element: <UserList />
            },
            {
                path: 'system-configuration/createUser',
                element: <UserAdd />
            },
            {
                path: 'system-configuration/editUser',
                element: <UserAdd />
            },
            {
                path: 'system-configuration/viewUser',
                element: <UserAdd />
            },
            {
                path: 'system-configuration/createUserGroup',
                element: <RolesAdd />
            },
            {
                path: 'system-configuration/viewUserGroup',
                element: <RolesAdd />
            },
            {
                path: 'system-configuration/editUserGroup',
                element: <RolesAdd />
            },
            {
                path: 'beneficiaries/households',
                element: <Households />
            },
            {
                path: 'beneficiaries/beneficiary',
                element: <Beneficiary />
            },
            {
                path: 'beneficiaries/caregiverinfo',
                element: <CaregiverInfo />
            },
            {
                path: 'beneficiaries/enrollment',
                element: <Enrollment />
            },
            {
                path: 'data/uploadstatus',
                element: <UploadStatus />
            },
            {
                path: 'data/uploaddata',
                element: <UploadData />
            },
            {
                path: 'data/sync-config',
                element: <SyncConfig />
            },
            {
                path: 'data/server-config',
                element: <ServerConfig />
            },
            {
                path: 'system-configuration/userGroups',
                element: <UserGroups />
            },
            {
                path: 'reports/report',
                element: <Report />
            },
            {
                path: 'system-configuration/organisations',
                element: <Organization />
            },
            {
                path: 'system-configuration/cbo-projects',
                element: <CboProjects />
            },
            {
                path: 'new-organization',
                element: <NewOrganization />
            },
            {
                path: 'system-configuration/account',
                element: <Account />
            },
            {
                path: 'system-configuration/setting',
                element: <Setting />,
                permissions: ["admin_read"]
            },
            // {
            //     path: 'system-configuration/menus',
            //     element: <MenuManagements />
            // },
            {
                path: 'system-configuration/menus',
                element: <MenuManagements />,
                permissions: ["admin_read"]
            },
        ]
    }
]
