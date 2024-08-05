import React, { useEffect, useMemo, useState } from 'react'
import { Box } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import { FaEye } from "react-icons/fa"
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import { url } from '../../../api';
import { apiHelper } from '../../../apiHelpers/apiHelper';
import CustomConfirmationModal from "../../../utilities/CustomConfirmationModal";


const UserGroups = () => {
   const [userRolesList, setUserRolesList] = useState([])
   const [selectedRow, setSelectedRow] = useState();
   const [openDeleteModal, setOpenDeleteModal] = useState(false);

   const toggleDeleteModal = () => {
      console.log("DELETING");
      setOpenDeleteModal(!openDeleteModal)
   }
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      customNavigate(link);
   }

   const FetchRolesList = () => {
      apiHelper.getResource(`${url}roles`)
         .then((response) => {
            setUserRolesList(response.data)
         })
         .catch((err) => {
            console.log(err);
         })
   }

   useEffect(() => {
      FetchRolesList();
   }, [])

   const columns = useMemo(
      () => [
         {
            accessorKey: 'name',
            header: 'User Group',
            size: 150,
         },
         {
            accessorKey: 'description',
            header: 'Description',
            size: 200,
         },
         {
            accessorKey: 'permissions',
            header: 'Permissions',
            size: 150,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={(theme) => ({
                     p: '0.25rem',
                  })}
               >
                  {cell.getValue()?.map((each) => (<Box key={each.code}>{each.name}</Box>))}
               </Box>
            ),
         },
         // {
         //    accessorKey: 'status',
         //    header: 'Status',
         //    size: 150,
         //    Cell: ({ cell }) => (
         //       <Box
         //          component="span"
         //          sx={(theme) => ({
         //             backgroundColor:
         //                cell.getValue() === 'Enabled' ? 'rgb(100, 167, 11, 0.2)' : 'rgb(244, 91, 105, 0.2)',
         //             borderRadius: '0.25rem',
         //             color: cell.getValue() === 'Enabled' ? '#0B795F' : '#F45B69',
         //             maxWidth: '9ch',
         //             p: '0.25rem',
         //          })}
         //       >
         //          {cell.getValue()}
         //       </Box>
         //    ),
         // },

      ],
      [],
   );

   const handleEdit = (data) => {
      customNavigate("../system-configuration/editUserGroup", data)
   }

   const toggleDeleteModalForRow = (data) => {
      setSelectedRow(data)
      toggleDeleteModal()

   }

   const handleDelete = () => {
      apiHelper.deleteResource(`${url}roles/${selectedRow.code}`)
   }

   const handleView = (data) => {
      customNavigate("../system-configuration/viewUserGroup", data)
   }

   const menuItems = [
      {
         display: "View",
         handleClick: handleView,
         icon: <FaEye />
      },
      {
         display: "Edit",
         handleClick: handleEdit,
         icon: <EditOutlinedIcon />
      },
      {
         display: "Delete",
         handleClick: toggleDeleteModalForRow,
         icon: <DeleteForeverOutlinedIcon />
      },
   ]

   return (
      <>
         <CustomConfirmationModal showModal={openDeleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete Role'}
            modalBodyText={`Are you sure you want to delete Role ${selectedRow?.name}? \n
            This action cannot be undone once completed.`} successButtonText={`Delete Role`}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={handleDelete}  modalCancelButtonCallBack={toggleDeleteModal}
            />
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               data={userRolesList}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonText={'New Role'}
               tableHeader={'User Groups'}
               customRightButtonCallBackFunction={(e) => doNavigate('../system-configuration/createUserGroup')}
               actionMenuItems={menuItems}
            />
         </Box>
      </>
   )

}

export default UserGroups;