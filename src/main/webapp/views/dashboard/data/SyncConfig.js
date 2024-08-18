import React, { useState, useEffect, useMemo } from "react";
import {
  Box,
  Typography,
} from "@mui/material";
import CloudUploadIcon from "@mui/icons-material/CloudUpload";
import { Button } from 'react-bootstrap';
import FileDownloadIcon from '@mui/icons-material/FileDownload';
import { apiHelper } from "../../../apiHelpers/apiHelper";
import UploadConfigFile from "./UploadConfigFile";
import { url } from "../../../api";
import MatTablePage from '../../../utilities/MatTablePage'
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import { FaEye } from "react-icons/fa"
import EditOutlinedIcon from '@mui/icons-material/EditOutlined';
import DeleteForeverOutlinedIcon from '@mui/icons-material/DeleteForeverOutlined';
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import moment from 'moment';
import { DownloadOutlined } from "@mui/icons-material";

const SyncConfig = (props) => {
  const [uploadConfigModal, setUploadConfigModal] = useState(false)
  const [loading, setLoading] = useState(false)
  const [downloading, setDownLoading] = useState(false)
  const [configList, setConfigList] = useState([])
  const [latestConfig, setLatestConfig] = useState([])


  const customNavigate = useCustomNavigate();
  const doNavigate = (link) => {
    customNavigate(link);
 }


  const toggleModal = () => {
    console.log("It is in here");
    setUploadConfigModal(!uploadConfigModal)
  }
  // console.log(uploadConfigModal);
  const GetLatestServerConfigFile = () => {
    setLoading(true)
    apiHelper
      .getResource(`${url}config-file`)
      .then((response) => {
        const latest = response.find((one) => (one.active === true || one.active === 'true'))
        setLatestConfig(latest)
        setConfigList(response)
      })
      .catch((error) => {
        console.log(error);
      })
    setLoading(false)
  }
  const DownloadLatestServerConfigFile = (row) => {
    setDownLoading(true)
    apiHelper
      .getResource(`${url}config-file/${row ? row.id : latestConfig.id}`)
      .then((response) => {
        const element = document.createElement("a");
        const file = new Blob([response], {type: 'text/plain'});
        element.href = URL.createObjectURL(file);
        element.download = `nomis_sync_config_version${row ? row.id : latestConfig.version}.json`;
        document.body.appendChild(element); // Required for this to work in FireFox
        element.click();
      })
      .catch((error) => {
        console.log(error);
      })
      setDownLoading(false)
  }

  useEffect(() => {
    GetLatestServerConfigFile()
  }, [])

  const columns = useMemo(
    () => [
       {
          accessorKey: 'version',
          header: 'Version',
          size: 150,
       },
       {
          accessorKey: 'active',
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
                {cell.getValue() === true ? 'Active' : 'Inactive'}
             </Box>
          ),
       }
    ],
    [],
 );

 const menuItems = [
  {
     display: "View",
    //  handleClick: handleView,
     icon: <FaEye/>
  },
  {
     display: "Edit",
    //  handleClick: handleEdit,
     icon: <EditOutlinedIcon/>
  },
  {
     display: "Download",
     handleClick: DownloadLatestServerConfigFile,
     icon: <DownloadOutlined/>
  },
  {
     display: "Delete",
    //  handleClick: toggleDeleteModalForRow,
     icon: <DeleteForeverOutlinedIcon/>
  },
]
const ExtraComponents = () => {
  return (
    <Box sx={{ display: "flex", justifyContent: "flex-end", alignItems: "center", flexWrap: "wrap" }}>
    <Button
      style={{
        border: 'none', backgroundColor: '#0B795F', color: '#fff', display: "flex", alignItems: "center",
        margin: "10px"
      }}
      loading={downloading}
      onClick={()=>DownloadLatestServerConfigFile()}
    >
      <FileDownloadIcon sx={{ marginRight: "10px" }} />
      Download Sync Config File
    </Button>
    <Button
      style={{
        border: 'none', backgroundColor: '#0B795F', color: '#fff', display: "flex", alignItems: "center",
        margin: "10px"
      }}
      onClick={() => toggleModal()}
    >
      <CloudUploadIcon sx={{ marginRight: "10px" }} />
      Upload Sync Config File
    </Button>

  </Box>
  )
 }

  return (
    <>
      {!loading && (<Box sx={{ borderRadius: 2, mt: 4 }}>
        <UploadConfigFile serverConfigFile={GetLatestServerConfigFile} toggleModal={toggleModal} showModal={uploadConfigModal} />
        <Box sx={{ mb: 2 }}>
          <Typography variant="h6" sx={{ fontSize: "24px", fontWeight: "500" }}>
            Sync Configuration
          </Typography>
          <Typography sx={{ fontSize: "14px" }}>
            Kindly click the button below to download the latest NOMIS-CENTRAL Sync Configuration .json file, then Upload to your NOMIS web user interface.
          </Typography>
        </Box>
        <Box sx={{ display: "flex", justifyContent: "flex-start", alignItems: "center" }}>
          <Typography sx={{ fontSize: "14px" }}>
            Current Version:
          </Typography>
          <Typography sx={{ fontSize: "14px", marginLeft: "10px" }}>
            1.3
          </Typography>
        </Box>
        
        <MatTablePage
          columns={columns}
          data={configList.sort((a, b) =>
            moment(a.createdAt).isBefore(moment(b.createdAt)) ? 1 : -1)}
          customRightButton={false}
          customRightButtonIcon={<AddOutlinedIcon />}
          customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
          customRightButtonText={'Add Config'}
          tableHeader={'User Management'}
          customRightButtonCallBackFunction={(e)=>doNavigate('../system-configuration/createUser')}
          actionMenuItems={menuItems}
          showDownloadButton={false}
          extraComponents={<ExtraComponents />}
        /> 
      </Box>)}
    </>
  );
};

export default SyncConfig;
