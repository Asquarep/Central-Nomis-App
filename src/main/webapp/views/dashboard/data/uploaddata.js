import React, { useState } from "react";
import {
  Box,
  //   Button,
  TextField,
  Typography,
  Grid,
  TextareaAutosize,
  FormControl,
  InputLabel,
  Input,
} from "@mui/material";
import CloudUploadIcon from "@mui/icons-material/CloudUpload";
import Stack from "@mui/material/Stack";
import FileCopyIcon from "@mui/icons-material/FileCopy";
import { Button, Form } from "react-bootstrap";
import useCustomNavigate from "../../../utilities/useCustomNavigate";
import showToast from "../../../utilities/CustomToast";

const UploadData = () => {


  // const handleConfirms = () => {
  //   showToast("Hello there now", "top-end");
  // }

  const [fileName, setFileName] = useState('');
  const [description, setDescription] = useState('');

  const handleFileChange = (event) => {
    const file = event.target.files[0];
    if(file){
        setFileName(file.name)
        const currentDate = new Date().toLocaleDateString()
        setDescription(`Latest upload for the OVC beneficiary data as at: ${currentDate}`);
    }
  };

  const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      customNavigate(link);
   }

    const handleConfirm = () => {
        doNavigate('/data/uploadstatus')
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
        <TextField
          id="filled-small"
          label="File name"
          placeholder="Enter file name"
          // variant="filled"
          size="small"
          value={fileName}
          fullWidth
        />
        <TextField
          id="filled-normal"
          label="Description"
          placeholder="Description of the data file to be uploaded"
          // variant="filled"
          value={description}
          fullWidth
          multiline
          rows={4}    
        />
      </Stack>
      <Box
        sx={{
          border: "2px dashed #ccc",
          borderRadius: 2,
          textAlign: "center",
          padding: 2,
          marginTop: 2,
          display: "flex",
          flexDirection: "column",
          alignItems: "center",
        }}
      >
        <div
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
                style={{ display: "none" }}
                onChange={handleFileChange}
              />
              Browse
            </label>{" "}
            Gallery to upload the template file to be initialized. CSV, XLS,
            XLSX files types are supported (max: 256MB)
          </Form.Text>
        </div>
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
          style={{ width: "150px", borderRadius: "8px", marginLeft: "8px", backgroundColor: "#0C795E"  }}
          onClick={handleConfirm}
        >
          Confirm
        </Button>
        {/* <Button
          variant="secondary"
          style={{ width: "150px", borderRadius: "8px", marginLeft: "8px", backgroundColor: "#0C795E"  }}
          onClick={handleConfirms}
        >
          Confirms
        </Button> */}
      </div>
    </Box>
  );
};

export default UploadData;
