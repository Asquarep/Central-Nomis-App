import React, { useMemo, useState } from 'react'
import { Box } from '@mui/material';
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import { FaEye } from 'react-icons/fa';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import CustomConfirmationModal from "../../../utilities/CustomConfirmationModal";
import CreateMenuManagementModal from './CreateMenuManagementModal';
 

const MenuManagements = () => {

   const [createModal, setCreateModal] = useState(false)
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   const toggleCreateModal = () => {
      setCreateModal(!createModal)
   }

   const [selectedRow, setSelectedRow] = useState();
   const [openDeleteModal, setOpenDeleteModal] = useState();

   const toggleDeleteModal = () => {
      setOpenDeleteModal(!openDeleteModal)
   }


   const menuItems = [
      {
         display: "View",
         // handleClick: handleView,
         icon: <FaEye/>
      },
      {
         display: "Edit",
         // handleClick: handleEdit,
         icon: <EditOutlinedIcon/>
      },
      {
         display: "Delete",
         // handleClick: toggleDeleteModalForRow,
         icon: <DeleteForeverOutlinedIcon/>
      },
]

   const columns = useMemo(
      () => [
         // {
         //    accessorKey: 'id', 
         //    header: 'ID',
         //    size: 150,
         // },
         {
            accessorKey: 'menuName',
            header: 'Name',
            size: 150,
         },
         {
            accessorKey: 'parentName', 
            header: 'Parent Name',
            size: 200,
         },
         {
            accessorKey: 'children',
            header: 'Children',
            size: 150,
            
         },
      ],
      [],
   );   

    return(
       <>
        <CustomConfirmationModal showModal={openDeleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete Menu Management'}
            modalBodyText={`Are you sure you want to delete Menu ${selectedRow?.name} ${selectedRow?.lastName}. \n
            This action cannot be undone once completed.`} successButtonText={`Delete User`}
            cancelButtonText={'Cancel'}  modalCancelButtonCallBack={toggleDeleteModal}
            />
            <CreateMenuManagementModal showModal={createModal} toggleModal={toggleCreateModal}  />
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               data={menuItems}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonCallBackFunction={(e)=>toggleCreateModal()}
               customRightButtonText={'Add Menu'}
               tableHeader={'Menu Management'}
            />
         </Box>
       </>
        
    )
}

export default MenuManagements;