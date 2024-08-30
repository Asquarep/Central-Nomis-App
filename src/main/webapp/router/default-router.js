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



export const DefaultRouter = [
    {
        path: '/',
        element: <Default />,
        children: [
            {
                path: 'dashboard',
                element: <Index />
            },
            // {
            //     path: 'dashboard/special-pages/billing',
            //     element: <Billing />
            // },
            // {
            //     path: 'dashboard/special-pages/calender',
            //     element: <Calender />
            // },
            // {
            //     path: 'dashboard/special-pages/kanban',
            //     element: <Kanban />
            // },
            // {
            //     path: 'dashboard/special-pages/pricing',
            //     element: <Pricing />
            // },
            // {
            //     path: 'dashboard/special-pages/timeline',
            //     element: <Timeline />
            // },
            // {
            //     path: 'dashboard/special-pages/rtl-support',
            //     element: <RtlSupport/>,
            // },
            // {
            //     path: 'dashboard/app/user-profile',
            //     element: <UserProfile />
            // },
            {
                path: 'dashboard/app/user-add',
                element: <UserAdd />
            },
            {
                path: 'dashboard/app/user-list',
                element: <UserList />
            },
            // {
            //     path: 'dashboard/admin/admin',
            //     element: <Admin />
            // },
            // Widget
            // {
            //     path: 'dashboard/widget/widgetbasic',
            //     element: <Widgetbasic />
            // },
            // {
            //     path: 'dashboard/widget/widgetchart',
            //     element: <Widgetchart />
            // },
            // {
            //     path: 'dashboard/widget/widgetcard',
            //     element: <Widgetcard />
            // },
            // Map
            // {
            //     path: 'dashboard/map/google',
            //     element: <Google />
            // },
            // {
            //     path: 'dashboard/map/vector',
            //     element: <Vector />
            // },
            // // Form
            // {
            //     path: 'dashboard/form/form-element',
            //     element: <FormElement />
            // },
            // {
            //     path: 'dashboard/form/form-wizard',
            //     element: <FormWizard />
            // },
            // {
            //     path: 'dashboard/form/form-validation',
            //     element: <FormValidation />
            // },
            // // Table
            // {
            //     path: 'dashboard/table/bootstrap-table',
            //     element: <BootstrapTable />
            // },
            // {
            //     path: 'dashboard/table/table-data',
            //     element: <TableData />
            // },
            // // Icon
            // {
            //     path: 'dashboard/icon/solid',
            //     element: <Solid />
            // },
            // {
            //     path: 'dashboard/icon/outline',
            //     element: <Outline />
            // },
            // {
            //     path: 'dashboard/icon/dual-tone',
            //     element: <DualTone />
            // },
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
                element: <Account />,
                permissions: ["admin_route"]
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
