import React, { useEffect, useMemo, useState } from 'react'
import { Row, Col } from 'react-bootstrap'
import Card from '../../../components/Card'

// img
import shap1 from '../../../assets/images/shapes/01.png'
import shap2 from '../../../assets/images/shapes/02.png'
import shap3 from '../../../assets/images/shapes/03.png'
import shap4 from '../../../assets/images/shapes/04.png'
import shap5 from '../../../assets/images/shapes/05.png'
import shap6 from '../../../assets/images/shapes/06.png'
import { Box, Typography } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MoreVertOutlinedIcon from '@mui/icons-material/MoreVertOutlined';
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import { apiHelper } from '../../../apiHelpers/apiHelper'
import { url } from '../../../api'


const userlist = [
   {
      img: `${shap1}`,
      firstName: 'Anna',
      lastName: 'Sthesia',
      phone: '(760) 756 7568',
      username: 'annasthesia@gmail.com',
      role: 'Administrator',
      status: 'Enabled',
      company: 'Acme Corporation',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap2}`,
      firstName: 'Brock',
      lastName: 'Lee',
      phone: '+62 5689 458 658',
      username: 'brocklee@gmail.com',
      role: 'Data.Fi',
      status: 'Enabled',
      company: 'Soylent Corp',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap3}`,
      firstName: 'Dan',
      lastName: 'Druff',
      phone: '+55 6523 456 856',
      username: 'dandruff@gmail.com',
      role: 'USAID',
      status: 'Disabled',
      company: 'Acme Corporation',
      joindate: '2019/12/01',
      color: 'bg-danger'
   },
   {
      img: `${shap4}`,
      firstName: 'Hans',
      lastName: 'Olo',
      phone: '+91 2586 253 125',
      username: 'hansolo@gmail.com',
      role: 'CDC',
      status: 'Enabled',
      company: 'Vehement Capital',
      joindate: '2019/12/01',
      color: 'bg-danger'
   },
   {
      img: `${shap5}`,
      firstName: 'Lynn Guini',
      lastName: 'Sthesia',
      phone: '+27 2563 456 589',
      username: 'lynnguini@gmail.com',
      role: 'FMWA',
      status: 'Enabled',
      company: 'Massive Dynamic',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap6}`,
      firstName: 'Eric',
      lastName: 'Shun',
      phone: '+55 25685 256 589',
      username: 'ericshun@gmail.com',
      role: 'Implementing Partner',
      status: 'Disabled',
      company: 'Globex Corporation',
      joindate: '2019/12/01',
      color: 'bg-danger'
   },
   {
      img: `${shap3}`,
      firstName: 'aaron',
      lastName: 'ottix',
      phone: '(760) 756 7568',
      username: 'budwiser@ymail.com',
      role: 'CBO',
      status: 'Enabled',
      company: 'Acme Corporation',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap5}`,
      firstName: 'Marge',
      lastName: 'Arita',
      phone: '+27 5625 456 589',
      username: 'margearita@gmail.com',
      role: 'CBO',
      status: 'Enabled',
      company: 'Vehement Capital',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap2}`,
      firstName: 'Bill',
      lastName: 'Dabear',
      phone: '+55 2563 456 589',
      username: 'billdabear@gmail.com',
      role: 'USAID',
      status: 'Enabled',
      company: 'Massive Dynamic',
      joindate: '2019/12/01',
      color: 'bg-primary'
   }
]


const UserList = () => {
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   const [fetchedUserList, setFetchedUserList] = useState([])
   useEffect(()=> {
      FetchUserList()
   },[])

   const FetchUserList = () => {
      apiHelper.getResource(`${url}users`)
      .then((response) => {
         setFetchedUserList(response)
      })
      .catch((err) => {
         console.log(err);
      })
   }
   // console.log("fetchedUserList", fetchedUserList);

   const columns = useMemo(
      () => [
         {
            accessorKey: 'firstName', //access nested data with dot notation
            header: 'First Name',
            size: 150,
         },
         {
            accessorKey: 'lastName',
            header: 'Last Name',
            size: 150,
         },
         {
            accessorKey: 'username', //normal accessorKey
            header: 'UserName',
            size: 200,
         },
         {
            accessorKey: 'role',
            header: 'User Group',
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
               // data={userlist}
               data={fetchedUserList}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonText={'Add User'}
               tableHeader={'User Management'}
               customRightButtonCallBackFunction={(e)=>doNavigate('../system-configuration/createUser')}
               extraComponents={false}
            />
         </Box>
      </>
   )

}

export default UserList;