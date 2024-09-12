import { useMemo, useState } from "react";
import AddConfigFile from "./AddServerConfig";
import axios from "axios";
import { Box, Typography } from "@material-ui/core";
import { Modal, ModalHeader, ModalBody,Form,FormFeedback,
    Row,Col, Card,CardBody} from 'react-bootstrap';
import {toast} from "react-toastify";
import { useEffect } from "react";
import { url } from "../../../api";
import MatTable from "../../../utilities/MatTablePage";
import { FaPlus } from "react-icons/fa"
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import { Button } from "@mui/material";
import { apiHelper } from "../../../apiHelpers/apiHelper";
import CustomConfirmationModal from '../../../utilities/CustomConfirmationModal';

const ServerConfig = () => {
    const [loading, setLoading] = useState(false);
    const [addConfig, setAddConfig] = useState(false);
    const [configList, setConfigList] = useState([]);
    const [selectedConfig, setSelectedConfig] = useState(null);
    const [deleteModal, setDeleteModal] = useState(false);

    useEffect(() => {
        FetchAllConfig();
    }, [])

    const toggleDeleteModal = () => {
        setDeleteModal(!deleteModal);
    }

    const toggleAddModal = () => {
        setAddConfig(!deleteModal);
        // FetchAllConfig()
    }



    // const tableIcons = TableIcons();

    const createConfig = () => {
        setSelectedConfig(null);
        setAddConfig(true);
    }

    async function FetchAllConfig() {
        apiHelper
            .getResource(`${url}sync-server-config/all`
            )
            .then((response) => {
                setConfigList(response.data);
            })
            .catch((error) => {
            });
    }

    const updateConfig = (row) => {
        setSelectedConfig(row);
        setAddConfig(true);

    }

    const deleteConfig = (row) => {
        setSelectedConfig(row);
        toggleDeleteModal();

    }

    const deleteSelectedConfig = (e) => {
        e.preventDefault();
        if(selectedConfig.id){
            axios.delete(`${url}sync-server-config/${selectedConfig.id}`,
            // { headers: {"Authorization" : `Bearer ${token}`} } 
        )
            .then((response) => {
                toast.success("Config Deleted Successfully")
                FetchAllConfig();
                toggleDeleteModal();
            })
        }
    }

    const columns = useMemo(
        () => [
          {
            accessorKey: "serverName",
            header: "Server Name",
            size: 150,
          },
          {
            accessorKey: "url",
            header: "Server URL",
            size: 100,
          }
        ],
        []
      );
      const menuItems = [
        {
           display: "Edit",
           handleClick: updateConfig,
           icon: <EditOutlinedIcon/>
        },
        {
           display: "Delete",
           handleClick: deleteConfig,
           icon: <DeleteForeverOutlinedIcon/>
        },
  ]
    
    return (
        <>
        <div>Server Config</div>
        <CustomConfirmationModal showModal={deleteModal} toggleModal={toggleDeleteModal}
            showModalCancelButton={true} showModalSuccessButton={true} modalHeaderText={'Delete Server Config'}
            modalBodyText={`Are you sure you want to delete this server config '${selectedConfig?.serverName}' ?  \n
            This action cannot be undone once completed.`} successButtonText={`Delete Config`}
            cancelButtonText={'Cancel'} modalSuccessButtonCallBack={deleteSelectedConfig} modalCancelButtonCallBack={toggleDeleteModal}
            />
            
            <div>
                {!addConfig ? (<>
                <MatTable 
                    columns={columns} data={configList} 
                    actionMenuItems={menuItems}
                    showDownloadButton={false}
                    tableHeader={"Server URL"}
                    customRightButton={true}
                    customRightButtonText={"Add Url"}
                    customRightButtonCallBackFunction={createConfig}
                    customRightButtonIcon={<FaPlus />}
                />
                
                
                </>) : (
                    <AddConfigFile showModal={addConfig} toggleModal={toggleAddModal} refetch={FetchAllConfig} editData={selectedConfig} />
                )}


               
            </div>
        </>
    )
}
export default ServerConfig;