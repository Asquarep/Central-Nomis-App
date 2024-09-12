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
import CustomConfirmationModal from '../../../utilities/CustomConfirmationModal';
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
      apiHelper.getResource(`${url}cbo-projects/page-query?page=0&size=10000`)
      .then((response) => {
         setFetchedCboProjectList(response.content)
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
         // {
         //    accessorKey: 'id', //access nested data with dot notation
         //    header: 'ID',
         //    size: 150,
         // },
         {
            accessorKey: 'description',
            header: 'Project',
            size: 150
         },
         {
            accessorKey: 'donorName', //normal accessorKey
            header: 'Donor Name',
            size: 200,
         },
         {
            accessorKey: 'implementerName',
            header: 'Implementer Name',
            size: 150,
            
         },
         {
            accessorKey: 'cboName',
            header: 'CBO Name',
            size: 150,
         },
      ],
      [],
   );

   const downloadAsJson = () => {
      apiHelper.getResource(`${url}cbo-projects/exportFile`)
      .then(
         // (response) => {
         // const responseData = response
         // let blob = new Blob([responseData], {type: "application/json"});
         // FileSaver.saveAs(blob, `Cbo-projects.json`);
         (response) => {
            try {
                const element = document.createElement("a");
                //create new json file
                const file = new Blob([JSON.stringify(response, null, 2)], {type: 'text/json'});
                element.href = URL.createObjectURL(file);
                element.download = `Cbo_Projects.json`;
                document.body.appendChild(element); // Required for this to work in FireFox
                element.click();
        
            } catch (err) {
                console.error('Unable to download:', err);
            }
     })
   }

   return (
      <>
         <CustomConfirmationModal showModal={openDeleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete CBO Project'}
            modalBodyText={`Are you sure you want to delete the CBO Project ${selectedRow?.description}. \n
            This action cannot be undone once completed.`} successButtonText={`Delete CBO Project`}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={handleDelete} modalCancelButtonCallBack={toggleDeleteModal}
            />
            <CreateCboProjectModal showModal={createModal} toggleModal={toggleCreateModal} refetch={FetchCboProjectList} />
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               // data={userlist}
               data={fetchedCboProjectList}
               downloadButtonCallBackFunction={() => downloadAsJson()}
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