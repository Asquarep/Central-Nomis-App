import React, { useState, useRef, useEffect } from "react";
import {
  Box,
  Icon,
  Typography,
} from "@mui/material";
import CloudUploadIcon from "@mui/icons-material/CloudUpload";
import { Button } from 'react-bootstrap';
import FileDownloadIcon from '@mui/icons-material/FileDownload';
import { apiHelper } from "../../../apiHelpers/apiHelper";
import UploadConfigFile from "./UploadConfigFile";
import { url } from "../../../api";

const SyncConfig = (props) => {
  const [uploadConfigModal, setUploadConfigModal] = useState(false)
  const [loading, setLoading] = useState(false)
  const [latestConfig, setLatestConfig] = useState(null)

  const toggleModal = () => {
    console.log("It is in here");
    setUploadConfigModal(!uploadConfigModal)
  }
  // console.log(uploadConfigModal);
  const GetLatestServerConfigFile = () => {
    setLoading(true)
    apiHelper
      .getResource(`${url}v1/config/all`)
      .then((response) => {
        setLatestConfig(response.data)
      })
      .catch((error) => {
        console.log(error);
      })
    setLoading(false)
  }

  useEffect(() => {
    GetLatestServerConfigFile()
  }, [])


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
        <Box sx={{ display: "flex", justifyContent: "flex-start", alignItems: "center", flexWrap: "wrap" }}>
          <Button
            style={{
              border: 'none', backgroundColor: '#0B795F', color: '#fff', display: "flex", alignItems: "center",
              margin: "10px"
            }}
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
      </Box>)}
    </>
  );
};

export default SyncConfig;
