import React, { useMemo } from 'react'
import { Row, Col } from 'react-bootstrap'
import Card from '../../../components/Card'


import { Box, Typography } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MoreVertOutlinedIcon from '@mui/icons-material/MoreVertOutlined';
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'


const usergroups = [
   {
     usergroup: 'Administrator',
     donoragency: 'CDC',
     description: 'users under the group shall be be assigned administrators privileges',
     noofusers: '4',
     status: 'Enabled',
     action: 'completed'
   },
   {
    usergroup: 'Administrator',
    donoragency: 'USAID',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '8',
    status: 'Enabled',
    action: 'completed'
  },
  {
    usergroup: 'Administrator',
    donoragency: 'CDC',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '5',
    status: 'Enabled',
    action: 'completed'
  },
  {
    usergroup: 'Guest user',
    donoragency: 'Other-APIN',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '2',
    status: 'Disabled',
    action: 'completed'
  },
  {
    usergroup: 'Administrator',
    donoragency: 'USAID',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '8',
    status: 'Enabled',
    action: 'completed'
  },
  {
    usergroup: 'Guest user',
    donoragency: 'CDC',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '7',
    status: 'Disabled',
    action: 'pending'
  },
  {
    usergroup: 'Administrator',
    donoragency: 'Other-APIN',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '4',
    status: 'Enabled',
    action: 'completed'
  },
  {
    usergroup: 'Guest user',
    donoragency: 'USAID',
    description: 'users under the group shall be be assigned administrators privileges',
    noofusers: '2',
    status: 'Disabled',
    action: 'pending'
  },
]


const UserGroups = () => {
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   const columns = useMemo(
      () => [
         {
            accessorKey: 'usergroup', 
            header: 'User Group',
            size: 150,
         },
         {
            accessorKey: 'donoragency',
            header: 'Donor Agency',
            size: 150,
         },
         {
            accessorKey: 'description', 
            header: 'Description',
            size: 200,
         },
         {
            accessorKey: 'noofusers',
            header: 'No. of users',
            size: 150,
         },
         {
            accessorKey: 'status',
            header: 'Status',
            size: 150,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={(theme) => ({
                     backgroundColor:
                        cell.getValue() === 'Enabled' ? 'rgb(100, 167, 11, 0.2)' : 'rgb(244, 91, 105, 0.2)',
                     borderRadius: '0.25rem',
                     color: cell.getValue() === 'Enabled' ? '#0B795F' : '#F45B69',
                     maxWidth: '9ch',
                     p: '0.25rem',
                  })}
               >
                  {cell.getValue()}
               </Box>
            ),
         },
         {
            accessorKey: 'action',
            header: 'Action',
            size: 150,
            Cell: ({ cell }) => (
               <MoreVertOutlinedIcon sx={{cursor: 'pointer'}} />
            ),
         },
      ],
      [],
   );
   return (
      <>
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               data={usergroups}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonText={'New Group'}
               tableHeader={'User Groups'}
               customRightButtonCallBackFunction={(e)=>doNavigate('../system-configuration/createUserGroup')}
               extraComponents={false}
            />
         </Box>
      </>
   )

}

export default UserGroups;