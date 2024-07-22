import React, { useEffect, useMemo, useState } from 'react'
import { Box } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import { FaEye } from "react-icons/fa"
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import { apiHelper } from '../../../apiHelpers/apiHelper'
import { url } from '../../../api'
import CustomDeleteModal from '../../../utilities/CustomDeleteModal';
import CreateCboProjectModal from './CreateCboProjectModal'


const CboProjects = () => {
    const [createModal, setCreateModal] = useState(false)
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   const toggleCreateModal = () => {
      setCreateModal(!createModal)
   }

   const [fetchedCboProjectList, setFetchedCboProjectList] = useState([]);
   const [selectedRow, setSelectedRow] = useState();
   const [openDeleteModal, setOpenDeleteModal] = useState();

   const toggleDeleteModal = () => {
      setOpenDeleteModal(!openDeleteModal)
   }
   useEffect(()=> {
      FetchCboProjectList()
   },[])

   const FetchCboProjectList = () => {
      apiHelper.getResource(`${url}cbo-projects`)
      .then((response) => {
         setFetchedCboProjectList(response.data)
      })
      .catch((err) => {
         console.log(err);
      })
   }

   const handleEdit = (data) => {
      customNavigate("../system-configuration/editUser", data)
   }

   const toggleDeleteModalForRow = (data) => {
      setSelectedRow(data)
      toggleDeleteModal()
      
   }

   const handleDelete = () => {
      apiHelper.deleteResource(`${url}cbo-projects/${selectedRow.id}`)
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
            accessorKey: 'enabled',
            header: 'Status',
            size: 150,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={(theme) => ({
                     backgroundColor:
                        cell.getValue() === true ? 'rgb(100, 167, 11, 0.2)' : 'rgb(244, 91, 105, 0.2)',
                     borderRadius: '0.25rem',
                     color: cell.getValue() === true ? '#0B795F' : '#F45B69',
                     maxWidth: '9ch',
                     p: '0.25rem',
                  })}
               >
                  {cell.getValue() === true ? 'Enabled' : 'Disabled'}
               </Box>
            ),
         }
      ],
      [],
   );

   return (
      <>
         <CustomDeleteModal showModal={openDeleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete CBO Project'}
            modalBodyText={`Are you sure you want to delete the CBO Project ${selectedRow?.name} ${selectedRow?.lastName}. \n
            This action cannot be undone once completed.`} successButtonText={`Delete User`}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={handleDelete} modalCancelButtonCallBack={toggleDeleteModal}
            />
            <CreateCboProjectModal showModal={createModal} toggleModal={toggleCreateModal} refetch={FetchCboProjectList} />
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               // data={userlist}
               data={fetchedCboProjectList}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonText={'Add Cbo Project'}
               tableHeader={'CBO Projects'}
               customRightButtonCallBackFunction={(e)=>toggleCreateModal()}
               extraComponents={false}
               actionMenuItems={menuItems}
            />
         </Box>
      </>
   )

}

export default CboProjects;