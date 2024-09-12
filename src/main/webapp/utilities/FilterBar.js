import { useState } from "react";
import {
  FormControl,
  InputLabel,
  MenuItem,
  Select,
  Box,
  Grid,
} from "@mui/material";

const Filter = () => {
  const [partner, setPartner] = useState("");
  const [fundingAgency, setFundingAgency] = useState("");
  const [state, setState] = useState("");
  const [lga, setLga] = useState("");
  const [cbo, setCbo] = useState("");

  const handlePartnerChange = (event) => {
    setPartner(event.target.value);
  };

  const handleFundingAgencyChange = (event) => {
    setFundingAgency(event.target.value);
  };

  const handleStateChange = (event) => {
    setState(event.target.value);
  };

  const handleLgaChange = (event) => {
    setLga(event.target.value);
  };

  const handleCboChange = (event) => {
    setCbo(event.target.value);
  };

  return (
    <Box
      sx={{
        width: "100%",
        display: "flex",
        alignItems: "center",
        justifyContent: "center",
        marginTop: "12px",
      }}
    >
      <Grid container spacing={2} alignItems="center" justifyContent="flex-start">
        <Grid item xs={12} sm={6} md={2.3}>
          <FormControl fullWidth style={{ backgroundColor: "white" }}>
            <InputLabel style={{ fontSize: "14px" }}>Funding Agency</InputLabel>
            <Select
              value={fundingAgency}
              onChange={handleFundingAgencyChange}
              label="Funding Agency"
            >
              <MenuItem value="USAID" style={{ fontSize: "14px" }}>
                USAID
              </MenuItem>
              <MenuItem value="CDC" style={{ fontSize: "14px" }}>
                CDC
              </MenuItem>
              <MenuItem value="DOD" style={{ fontSize: "14px" }}>
                DOD
              </MenuItem>
            </Select>
          </FormControl>
        </Grid>
        <Grid item xs={12} sm={6} md={2.3}>
          <FormControl fullWidth style={{ backgroundColor: "white" }}>
            <InputLabel style={{ fontSize: "14px" }}>
              Implementing Partner
            </InputLabel>
            <Select
              value={partner}
              onChange={handlePartnerChange}
              label="Implementing Partner"
            >
              <MenuItem value="ICHSSA 1" style={{ fontSize: "14px" }}>
                ICHSSA 1
              </MenuItem>
              <MenuItem value="ICHSSA 2" style={{ fontSize: "14px" }}>
                ICHSSA 2
              </MenuItem>
              <MenuItem value="ICHSSA 3" style={{ fontSize: "14px" }}>
                ICHSSA 3
              </MenuItem>
              <MenuItem value="ICHSSA 4" style={{ fontSize: "14px" }}>
                ICHSSA 4
              </MenuItem>
              <MenuItem value="CIHP" style={{ fontSize: "14px" }}>
                CIHP
              </MenuItem>
              <MenuItem value="APIN" style={{ fontSize: "14px" }}>
                APIN
              </MenuItem>
              <MenuItem value="CCFN" style={{ fontSize: "14px" }}>
                CCFN
              </MenuItem>
              <MenuItem value="ECEWS" style={{ fontSize: "14px" }}>
                ECEWS
              </MenuItem>
              <MenuItem value="IHVN" style={{ fontSize: "14px" }}>
                IHVN
              </MenuItem>
            </Select>
          </FormControl>
        </Grid>
        <Grid item xs={12} sm={6} md={2.3}>
          <FormControl fullWidth style={{ backgroundColor: "white" }}>
            <InputLabel style={{ fontSize: "14px" }}>State</InputLabel>
            <Select value={state} onChange={handleStateChange} label="State">
              <MenuItem value="ABIA" style={{ fontSize: "14px" }}>
                ABIA
              </MenuItem>
              <MenuItem value="ADAMAWA" style={{ fontSize: "14px" }}>
                ADAMAWA
              </MenuItem>
              <MenuItem value="AKWA IBOM" style={{ fontSize: "14px" }}>
                AKWA IBOM
              </MenuItem>
              <MenuItem value="ANAMBRA" style={{ fontSize: "14px" }}>
                ANAMBRA
              </MenuItem>
              <MenuItem value="BAUCHI" style={{ fontSize: "14px" }}>
                BAUCHI
              </MenuItem>
            </Select>
          </FormControl>
        </Grid>
        <Grid item xs={12} sm={6} md={2.3}>
          <FormControl fullWidth style={{ backgroundColor: "white" }}>
            <InputLabel style={{ fontSize: "14px" }}>LGA</InputLabel>
            <Select value={lga} onChange={handleLgaChange} label="LGA">
              <MenuItem value="LGA 1" style={{ fontSize: "14px" }}>
                LGA 1
              </MenuItem>
              <MenuItem value="LGA 2" style={{ fontSize: "14px" }}>
                LGA 2
              </MenuItem>
              <MenuItem value="LGA 3" style={{ fontSize: "14px" }}>
                LGA 3
              </MenuItem>
            </Select>
          </FormControl>
        </Grid>
        <Grid item xs={12} sm={6} md={2.3}>
          <FormControl fullWidth style={{ backgroundColor: "white" }}>
            <InputLabel style={{ fontSize: "14px" }}>CBO</InputLabel>
            <Select value={cbo} onChange={handleCboChange} label="CBO">
              <MenuItem value="CBO 1" style={{ fontSize: "14px" }}>
                CBO 1
              </MenuItem>
              <MenuItem value="CBO 2" style={{ fontSize: "14px" }}>
                CBO 2
              </MenuItem>
              <MenuItem value="CBO 3" style={{ fontSize: "14px" }}>
                CBO 3
              </MenuItem>
            </Select>
          </FormControl>
        </Grid>
      </Grid>
    </Box>
  );
};

export default Filter;
