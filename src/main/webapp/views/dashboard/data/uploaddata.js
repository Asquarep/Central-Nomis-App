import React, { useState, useRef, useEffect } from "react";
import {
  Box,
  TextField,
  Typography,
  Input,
  Select,
  InputLabel,
  FormControl,
  MenuItem,
  IconButton,
  makeStyles,
} from "@mui/material";
import CloudUploadIcon from "@mui/icons-material/CloudUpload";
import { Row, Col, FormGroup, Form, Button, Spinner } from 'react-bootstrap';
import Stack from "@mui/material/Stack";
import FileCopyIcon from "@mui/icons-material/FileCopy";
import useCustomNavigate from "../../../utilities/useCustomNavigate";
import showToast from "../../../utilities/CustomToast";
import { apiHelper } from "../../../apiHelpers/apiHelper";
import { getToken, url } from "../../../api";
import CheckCircleOutlineIcon from '@mui/icons-material/CheckCircleOutline';
import CircularProgress from '@mui/material/CircularProgress';
import PendingOutlinedIcon from '@mui/icons-material/PendingOutlined';
import ProgressBar from "react-bootstrap/ProgressBar";
import { toast } from "react-toastify";
import JSZip from 'jszip';
import { Varient } from "../../../utilities/CustomMethods";
import { FileUploadOutlined } from "@mui/icons-material";
import styled from "@emotion/styled";
import axios from "axios";

// const useStyles = makeStyles(theme => ({
//   button: {
//       margin: theme.spacing(1),
      
//   }
// }))

const Wrapper = styled.input`
    width: 100%;
    height: 50px;
    border: 1.5px solid #ccc;
    border-radius: 5px;
    display: none;
    &:hover {
    border: 1.5px solid #000;
    }
    ::file-selector-button {
      display: none;
      }
  `;



const UploadData = (props) => {

  const [cboProjects, setCboProjects] = useState([])
  const [errors, setErrors] = useState({});
  const [saving, setSaving] = useState(false);
  const [folderContainingFiles, setFolderContainingFiles] = useState([]);
  const fileInputRef = useRef(null);
  // const folderContainingFiles2 = useRef([]);
  const [currentlyUploading, setCurrentlyUploading] = useState('');
  const [alreadyUploaded, setAlreadyUploaded] = useState([]);
  const [selectedCboId, setSelectedCboId] = useState(null);
  const [selectedFacilityDatimId, setSelectedFacilityDatimId] = useState(null);
  const dataJsonFile2 = useRef(null);
  const [zipFile, setZipFile] = useState(null);
  const datimIdMatches = useRef(false);
  const [datimIdError, setDatimIdError] = useState("");


  const handleConfirms = () => {
    showToast("Hello there now", "top-end");
  }

  // const [fileName, setFileName] = useState('');
  // const [description, setDescription] = useState('');

  // const handleFileChange = (event) => {
  //   const file = event.target.files[0];
  //   if (file) {
  //     setFileName(file.name)
  //     const currentDate = new Date().toLocaleDateString()
  //     setDescription(`Latest upload for the OVC beneficiary data as at: ${currentDate}`);
  //   }
  // };

  const handleCboChange = (e) => {
    setSelectedCboId(e.target.value);
  }

  const customNavigate = useCustomNavigate();
  const doNavigate = (link) => {
    customNavigate(link);
  }

  const handleConfirm = () => {
    doNavigate('/data/uploadstatus')
  };
  const returnUploadStatus = (fileName) => {
    if (currentlyUploading === fileName) {
      return (
        <Box display={'flex'} justifyContent={'flex-start'}>
          <CircularProgress style={{ marginRight: "10px", width: "20px", height: "20px", color: "blue" }} />
          <Typography style={{ fontWeight: "600", color: "blue" }}>Uploading...</Typography>
        </Box>
      );
    }
    <div style={{ width: "100%", height: "100%", display: "flex", flexDirection: "column", alignItems: "center", justifyContent: "flex-start" }}>
      {saving && <Col md={12}>
        <Typography style={{ fontSize: "14px", color: "orange", fontWeight: "600" }}>
          Files are being uploaded. Please do not refresh this page.
        </Typography>
      </Col>}
      <ProgressBar
        now={getUploadPercentage()}
        variant={Varient(getUploadPercentage())}
        style={{ width: "100%", marginTop: "10px", marginBottom: "10px" }}
      // label={`${row.percentageSynced}%`}
      />
      <Typography>{`${getUploadPercentage().toFixed(0)}%`}</Typography>
    </div>

    if (alreadyUploaded.includes(fileName)) {
      return (
        <Box display={'flex'} justifyContent={'flex-start'}>
          <CheckCircleOutlineIcon style={{ marginRight: "10px", color: "green" }} />
          <Typography style={{ fontWeight: "600", color: "green" }}>Uploaded</Typography>
        </Box>
      );
    }
    else {
      return (
        <Box display={'flex'} justifyContent={'flex-start'}>
          <PendingOutlinedIcon style={{ marginRight: "10px", color: "gray" }} />
          <Typography style={{ fontWeight: "600", color: "grey" }}>Pending</Typography>
        </Box>
      );
    }
  }
  const getUploadPercentage = () => {
    return (alreadyUploaded.length / folderContainingFiles.length) * 100 || 0;
  }



  useEffect(() => {
    FetchCboProjects();

  }, [props]);

  const FetchCboProjects = () => {
    apiHelper.getResource(`${url}cbo-projects/page-query?page=0&size=10000`)
      .then((res) => {
        // setCboProjects(res.content);
        setCboProjects(Object.entries(res.content).map(([key, value]) => ({
          label: value.description,
          value: value.uid,
          // datimId: value?.datimId
      })));
      })
  }


  // const handleFacilitySelected = (e) => {
  //   clearFileInputs();
  //   const facilityId = e.target.value;
  //   setSelectedCboId(facilityId);
  //   const selectedFacilityFromList = cboProjects.find((facility) => facility.value === Number(facilityId));
  //   setSelectedFacilityDatimId(selectedFacilityFromList?.datimId);
  // }

  // useEffect(() => {
  //   if (selectedFacilityDatimId === null) {
  //     clearFileInputs();
  //   } else {
  //     if (datimIdError) {
  //       toast.error(datimIdError);
  //       clearFileInputs();
  //     }
  //   }
  // }, [datimIdError, selectedFacilityDatimId])

  const clearFileInputs = () => {
    setFolderContainingFiles([]);
    setZipFile(null);
    setDatimIdError("");
    // document.getElementById('zipFile').value = '';
  }

  
  const handleZipFileChange = async (event) => {
    setAlreadyUploaded([]);
    const inputZipFile = event.target.files[0];
    setZipFile(inputZipFile);
    const extractedFiles = [];
    
    if (inputZipFile && inputZipFile.name.endsWith('.zip')) {
      try {
        const zip = await JSZip.loadAsync(inputZipFile);
        zip.forEach((relativePath, zipEntry) => {
          // You can do more with each file, such as extracting its content
          if (zipEntry.name.startsWith('meta_data')) {
            zip.file(zipEntry.name).async('string').then(function (content) {
              const metaDataAsJson = JSON.parse(content);
              // console.log(metaDataAsJson);
              // if (metaDataAsJson.datimId === null || metaDataAsJson.datimId !== selectedFacilityDatimId) {
              //   setDatimIdError(`Datim Id error: Datim id in file ${metaDataAsJson.datimId} does not match the selected facility's datim id: ${selectedFacilityDatimId}.`);
              // } else {
              //   setDatimIdError("");
              //   // setDataJsonFile(metaDataAsJson);
              //   datimIdMatches.current = true;
              // }
              dataJsonFile2.current = metaDataAsJson;
              // apiHelper.postResource(`${url}sync/upload?cboProjectId=${selectedCboId}`, new FormData(),
              axios.post(`${url}sync/upload?cboProjectId=${selectedCboId}`, new FormData(),
                {
                  headers: {
                    "Authorization": `Bearer ${getToken()}`,
                    genKey: metaDataAsJson.genKey,
                    // appKey: metaDataAsJson.appKey,
                    version: metaDataAsJson.version
                  }
                }
              ).then(response => {
                setAlreadyUploaded(response.data);
              }).catch(error => {
                console.log("MAKING SURE 1", error);
              });

            });
          } else {
            extractedFiles.push(zipEntry);
          }
        })
        setFolderContainingFiles(extractedFiles);

      } catch (error) {
        console.error('Error unzipping file:', error);
      } finally {
        // setFolderContainingFiles(extractedFiles);
      }
    }
  };

  const handleSubmit = async () => {
    if (selectedCboId === null) {
      alert('Please select a CBO Project.');
      return;
    }

    if (dataJsonFile2.current === null) {
      alert('Please select a valid .zip file.');
      return;
    } else {
      setSaving(true);

      const zip = await JSZip.loadAsync(zipFile);
      const filesToUpload = [];
      const fileUploadErrors = new Set();
      let errorCount = 0;

      zip.forEach((relativePath, zipEntry) => {
        if (!alreadyUploaded.includes(zipEntry.name) && !zipEntry.name.startsWith('meta_data')) {
          filesToUpload.push(zipEntry);
        }

      });

      for (const file of Object.values(filesToUpload)) {
        setCurrentlyUploading(file.name);
        try {
          const content = await zip.file(file.name).async('blob');
          const formData = new FormData();
          formData.append('file', content, file.name);

          // apiHelper.postResource(
          axios.post(
            `${url}sync/upload?cboProjectId=${selectedCboId}`,
            formData,
            {
              headers: {
                "Authorization": `Bearer ${getToken()}`,
                "genKey": dataJsonFile2.current.genKey,
                // "appKey": dataJsonFile2.current.appKey,
                "version": dataJsonFile2.current.version ? dataJsonFile2.current.version : "0.0.0",
                "configVersion": dataJsonFile2.current.configVersion ? dataJsonFile2.current.configVersion : "0.0",
                "Accept": "application/json",
                "Content-Type": "multipart/form-data",
                "historyUuid": dataJsonFile2.current.history,
              },
              timeout: 600000
            }
          ).then((res) => {
            console.log("IT SHOCKINGLY CAME IN HERE");
            setAlreadyUploaded(prev => [...prev, file.name]);
          }).catch((error) =>{
            errorCount++;
          fileUploadErrors.add(getErrorMessage(error));

          });
          // Additional handling of the response if needed
        } catch (error) {
          console.log(error);
          toast.error(`${getErrorMessage(error)}`, { autoClose: 2000 });
          errorCount++;
          fileUploadErrors.add(getErrorMessage(error));
        } finally {
          setCurrentlyUploading('');
        }
      }

      if (errorCount > 0) {
        var errorText = "\n";
        fileUploadErrors.forEach((item) => {
          errorText += item + "\n";
        });
        toast.error(`Some files did not upload. ${errorText}`, { autoClose: false });
        setSaving(false);
      } else {
        setSaving(false);
        toast.success(`All files uploaded successfully`);
      }

    }

  };

  const getErrorMessage = (error) => {
    if (error.response && error.response.data && error.response.data.apierror) {
      return error.response.data.apierror.message;
    } else if (error.code === 'ECONNABORTED') {
      return 'Request Timed Out. Please check your internet connectivity and try again.';
    } else if (error.response && error.response.data && typeof error.response.data === 'string') {
      return error.response.data;
    } else if (error.response && error.response.data && error.response.data[0] !== null) {
      return error.response.data[0];
    } else {
      return error.message || "No error message found.";
    }
  }
  const handleTextFieldClick = () => {
    fileInputRef.current.click();
  };

  return (
    <Box sx={{ borderRadius: 2, mt: 4 }}>
      <Box sx={{ mb: 2 }}>
        <Typography variant="h6" sx={{ fontSize: "24px", fontWeight: "500" }}>
          Upload Data
        </Typography>
        <Typography sx={{ fontSize: "14px" }}>
          Select data file to upload
        </Typography>
      </Box>
      <Stack
        component="form"
        sx={{
          width: "50%",
        }}
        spacing={2}
        noValidate
        autoComplete="off"
      >
        <FormGroup>
          <FormControl fullWidth>
            <InputLabel id="cbo-select-label">Select CBO Project</InputLabel>
            <Select
              labelId="cbo-select-label"
              id="cbo-select-id"
              label="Select CBO Project"
              fullWidth
              size="large"
              placeholder="Select CBO Project"
              onChange={(e) => handleCboChange(e)}
            >
              {cboProjects.map((each) => (
                <MenuItem
                  key={each.value}
                  value={each.value}
                >
                  {each.label}
                </MenuItem>
              ))}
            </Select>
          </FormControl>
        </FormGroup>
        
        <FormGroup>
          <FormControl fullWidth>
            <TextField
              id="file-select-label"
              labelId="file-select-label"
              label="Zip File"
              placeholder="Click to select file"
              size="small"
              value={zipFile?.name}
              onClick={handleTextFieldClick}
              fullWidth
            />
            <Wrapper
              disabled={saving}
              ref={fileInputRef}
              type="file"
              labelId="file-select-label"
              id="zipFile"
              label="Select Zip File"
              fullWidth
              accept=".zip"
              size="large"
              placeholder="Select File"
              onChange={(e) => handleZipFileChange(e)}
            />
            
          </FormControl>
        </FormGroup>
        {/* <TextField
          id="filled-small"
          label="File name"
          placeholder="Enter file name"
          size="small"
          value={fileName}
          fullWidth
        /> */}
        {/* <TextField
          id="filled-normal"
          label="Description"
          placeholder="Description of the data file to be uploaded"
          value={description}
          fullWidth
          multiline
          rows={4}
        /> */}
      </Stack>

      <ProgressBar
        now={getUploadPercentage()}
        variant={Varient(getUploadPercentage())}
        style={{ width: "100%", marginTop: "10px", marginBottom: "10px" }}
      />
      <div style={{ width: "100%", height: "100%", display: "flex", flexDirection: "column", alignItems: "center", justifyContent: "flex-start" }}>
        {saving && <Col md={12}>
          <Typography style={{ fontSize: "14px", color: "orange", fontWeight: "600" }}>
            Files are being uploaded. Please do not refresh this page.
          </Typography>
        </Col>}
        <Typography>{`${getUploadPercentage().toFixed(0)}%`}</Typography>
      </div>
      <Box
        sx={{
          border: "2px dashed #ccc",
          borderRadius: 2,
          textAlign: "left",
          padding: 2,
          marginTop: 2,
          display: "flex",
          flexDirection: "column",
          alignItems: "center",
        }}
      >
        {folderContainingFiles.length > 0 ? (<Box width={'100%'} maxHeight={"200px"} marginTop={2} overflow={'auto'}>
              {folderContainingFiles.map((file, index) => (
                <Box key={index} display={'flex'} height={"40px"} justifyContent={'flex-start'} paddingX={2}>
                  <Typography style={{ width: "50%" }}>
                    {file.name}
                  </Typography>
                  {returnUploadStatus(file.name)}
                </Box>
              ))}
            </Box>) : (<div
          style={{
            display: "flex",
            flexDirection: "column",
            alignItems: "center",
            maxWidth: "400px",
            margin: "auto",
            textAlign: "center",
          }}
        >
              <FileCopyIcon style={{ fontSize: 60, marginBottom: "1rem" }} />
              <Form.Text
                variant="body2"
                className="text-secondary"
                style={{ marginBottom: "1rem" }}
              >
                Drag and Drop Files Here or{" "}
                <label style={{ color: "blue", textTransform: "lowercase" }}>
                  <input
                    type="file"
                    accept=".zip"
                    style={{ display: "none" }}
                    onChange={handleZipFileChange}
                  />
                  Browse
                </label>{" "}
                Gallery to upload the template file to be initialized. CSV, XLS,
                XLSX files types are supported (max: 256MB)
              </Form.Text>
        </div>)}
      </Box>

      <div
        className="mx-2"
        style={{ display: "flex", flexDirection: "row", marginTop: "2rem" }}
      >
        <Button
          variant="outline"
          style={{ width: "150px", borderRadius: "8px", borderColor: '#0C795E', color: '#0C795E' }}
        >
          Cancel
        </Button>
        <Button
          variant="secondary"
          style={{ width: "150px", borderRadius: "8px", marginLeft: "8px", backgroundColor: "#0C795E" }}
          onClick={handleSubmit}
          disabled={saving || alreadyUploaded.length === folderContainingFiles.length}
        >
          {saving ? <>
                        <Spinner size="sm"/>
                        <span style={{ textTransform: "capitalize ", color: "#fff", fontSize: "18px", height: "40px" }}>
                            {' '}Uploading...
                        </span>
                    </> : <>
                        {(alreadyUploaded.length !== 0 && alreadyUploaded.length === folderContainingFiles.length) ?
                            <span style={{ textTransform: "capitalize ", color: "#fff", fontSize: "18px" }}>Uploaded</span>
                            : <span style={{ textTransform: "capitalize ", color: "#fff", fontSize: "18px" }}>Upload</span>}

                    </>}
          {/* Upload */}
        </Button>
      </div>
    </Box>
  );
};

export default UploadData;
