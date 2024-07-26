import React, { useEffect, useMemo, useState } from 'react'
import { Box } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import { FaEye } from "react-icons/fa"
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import { apiHelper } from '../../../apiHelpers/apiHelper'
import { getToken, token, url } from '../../../api'
import CustomConfirmationModal from '../../../utilities/CustomConfirmationModal';
import { toast } from 'react-toastify';
import CheckOutlinedIcon from '@mui/icons-material/CheckOutlined';


const UserList = () => {
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   const [fetchedUserList, setFetchedUserList] = useState([]);
   const [selectedRow, setSelectedRow] = useState();
   const [openDeleteModal, setOpenDeleteModal] = useState(false);
   const [openActivateModal, setOpenActivateModal] = useState(false);

   const toggleDeleteModal = () => {
      setOpenDeleteModal(!openDeleteModal)
      FetchUserList()
   }
   const toggleActivateModal = () => {
      setOpenActivateModal(!openActivateModal)
      FetchUserList()
   }
   useEffect(()=> {
      console.log("token", token);
      console.log("tokenFromCookie", getToken());
      FetchUserList()
   },[])

   const FetchUserList = () => {
      apiHelper.getResource(`${url}users`)
      .then((response) => {
         setFetchedUserList(response.data)
      })
      .catch((err) => {
         console.log(err);
      })
   }

   const handleEdit = (data) => {
      customNavigate("../system-configuration/editUser", data)
   }
   const handleAssignCboProjects = (data) => {
      customNavigate("../system-configuration/editUser", data)
   }
   const handleActivateDeactivateUser = (data) => {
      apiHelper.putResource(`${url}users/activation/${selectedRow.userUuid}`)
      .then((res) => {
         toast.success(res.message || `Successfully Activated User`)
         toggleActivateModal()
      })
   }

   const toggleDeleteModalForRow = (data) => {
      setSelectedRow(data)
      toggleDeleteModal()
      
   }
   const toggleActivateModalForRow = (data) => {
      setSelectedRow(data)
      toggleActivateModal()
      
   }

   const handleDelete = () => {
      apiHelper.deleteResource(`${url}users/${selectedRow.userUuid}`)
      .then((res) => {
         toast.success(res.message || `Successfully Deleted User`)
         toggleDeleteModal()
      })
   }

   const handleView = (data) => {
      customNavigate("../system-configuration/viewUser", data)
   }

   const menuItems = [
      {
         display: "View",
         handleClick: handleView,
         icon: <FaEye/>
      },
      {
         display: "Edit",
         handleClick: handleEdit,
         icon: <EditOutlinedIcon/>
      },
      {
         display: "Activate / Deactivate User",
         handleClick: toggleActivateModalForRow,
         icon: <CheckOutlinedIcon/>
      },
      {
         display: "Delete",
         handleClick: toggleDeleteModalForRow,
         icon: <DeleteForeverOutlinedIcon/>
      },
]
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
            accessorKey: 'roles',
            header: 'User Group',
            size: 150,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={(theme) => ({
                     p: '0.25rem',
                  })}
               >
                  {cell.getValue()?.map((each) => (<Box key={each}>{each}</Box>))}
               </Box>
            ),
         },
         {
            accessorKey: 'archived',
            header: 'Status',
            size: 150,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={(theme) => ({
                     backgroundColor:
                        cell.getValue() === 0 ? 'rgb(100, 167, 11, 0.2)' : 'rgb(244, 91, 105, 0.2)',
                     borderRadius: '0.25rem',
                     color: cell.getValue() === 0 ? '#0B795F' : '#F45B69',
                     maxWidth: '9ch',
                     p: '0.25rem',
                  })}
               >
                  {cell.getValue() === 0 ? 'Enabled' : 'Disabled'}
               </Box>
            ),
         }
      ],
      [],
   );

   return (
      <>
         <CustomConfirmationModal showModal={openDeleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete User'}
            modalBodyText={`Are you sure you want to delete the user ${selectedRow?.firstName} ${selectedRow?.lastName}. \n
            This action cannot be undone once completed.`} successButtonText={`Delete User`}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={handleDelete} modalCancelButtonCallBack={toggleDeleteModal}
            />
         <CustomConfirmationModal showModal={openActivateModal} toggleModal={toggleActivateModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={`${selectedRow?.archived === 0 ? "Deactivate User" : "Activate User"} `}
            modalBodyText={`Are you sure you want to ${selectedRow?.archived === 0 ? "deactivate" : "activate"} the user ${selectedRow?.firstName} ${selectedRow?.lastName} ?`} 
            successButtonText={`${selectedRow?.archived === 0 ? "Deactivate User" : "Activate User"} `}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={handleActivateDeactivateUser} modalCancelButtonCallBack={toggleActivateModal}
            />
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
               actionMenuItems={menuItems}
            />
         </Box>
      </>
   )

}

export default UserList;