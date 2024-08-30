import React, { useEffect, useMemo, useState } from 'react'
import { Box, Icon } from '@mui/material';
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import { FaEye } from 'react-icons/fa';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import CustomConfirmationModal from "../../../utilities/CustomConfirmationModal";
import CreateMenuModal from './CreateMenuModal';
import { apiHelper } from '../../../apiHelpers/apiHelper';
import { url } from '../../../api'
import { toSnakeCase } from '../../../utilities/CustomMethods';
 

const MenuManagements = () => {

   const [createModal, setCreateModal] = useState(false)
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   useEffect(() => {
      fetchAllMenuList()
   },[])

   const toggleCreateModal = () => {
      setSelectedRow(null)
      setCreateModal(!createModal)
   }

   const [allMenu, setAllMenu] = useState([])
   const [selectedRow, setSelectedRow] = useState();
   const [openDeleteModal, setOpenDeleteModal] = useState();

   const toggleDeleteModal = () => {
      setOpenDeleteModal(!openDeleteModal)
   }

   const fetchAllMenuList = () => {
      apiHelper.getResource(`${url}menu/all?withChild=true`)
      .then((response) => {
         setAllMenu(response)
      })
      .catch((error) => {
         console.log(error)
      })
   }


   const handleEdit = (data) => {
      const row = {...data, isUpdate: true};
      setSelectedRow(row)
      setCreateModal(true)
   }

   const handleDelete = () => {
      apiHelper.deleteResource(`${url}menu/${selectedRow.id}`)
      .then((res) => {
         fetchAllMenuList()
         toggleDeleteModal()
      }).catch((error) => {
         console.log(error);
      })
   }

   const handleView = (data) => {
      const row = {...data, isUpdate: false};
      setSelectedRow(row)
      setCreateModal(true)
   }

   const toggleDeleteModalForRow = (data) => {
      setSelectedRow(data)
      toggleDeleteModal()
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


   const columns = useMemo(
      () => [
         // {
         //    accessorKey: 'id', 
         //    header: 'ID',
         //    size: 150,
         // },
         {
            accessorKey: 'name',
            header: 'Name',
            size: 150,
         },
         {
            accessorKey: 'position',
            header: 'Position',
            size: 150,
         },
         {
            accessorKey: 'parentName', 
            header: 'Parent Name',
            size: 200,
         },
         {
            accessorKey: 'icon',
            header: 'Icon',
            size: 150,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={{display: 'flex', justifyContent:'flex-start', alignItems:'center'}}
               >
                  {cell.row.original.iconSource === 'material' && <div style={{ width: "24px", height: "24px", marginLeft: "1px" }}>
                     <Icon style={{ fontSize: 20, color: "#0B795F" }}>{toSnakeCase(cell.getValue())}</Icon>
                  </div>}
                  {cell.row.original.iconSource === 'bootstrap' && <div style={{ width: "24px", height: "24px", marginLeft: "1px" }}>
                     <i style={{ color: "#0B795F", marginLeft: "2px", width: "24px", height: "24px" }} className={`bi-${cell.getValue()}`}></i>
                  </div>}
                  {cell.getValue()}
               </Box>
            ),
            
         },
         {
            accessorKey: 'iconSource',
            header: 'Icon Source',
            size: 150,
         },
      ],
      [],
   );   

    return(
       <>
        <CustomConfirmationModal showModal={openDeleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete Menu Management'}
            modalBodyText={`Are you sure you want to delete Menu ${selectedRow?.label}? \n
            This action cannot be undone once completed.`} successButtonText={`Delete Menu`}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={handleDelete}  modalCancelButtonCallBack={toggleDeleteModal}
            />
            <CreateMenuModal parentMenuData={allMenu} showModal={createModal} editData={selectedRow} toggleModal={toggleCreateModal} refetch={fetchAllMenuList} />
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               data={allMenu}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonCallBackFunction={(e)=>toggleCreateModal()}
               customRightButtonText={'Add Menu'}
               tableHeader={'Menu Management'}
               actionMenuItems={menuItems}
            />
         </Box>
       </>
        
    )
}

export default MenuManagements;