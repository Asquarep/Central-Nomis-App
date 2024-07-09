import React, { useState } from "react";
import {
  Box,
  Typography,
  MenuItem,
  Select,
  Switch,
  FormControlLabel,
} from "@mui/material";

const Setting = () => {
  const [language, setLanguage] = useState("english");
  const [enabledAuth, setEnabledAuth] = useState(false);
  const [enabledEmail, setEnabledEmail] = useState(false);

  const handleChange = (event) => {
    console.log("language chosen");
    setLanguage(event.target.value);
  };

  const handleClickAuth = () => {
    setEnabledAuth(prev => (!prev));
  };
  const handleClickEmail = () => {
    setEnabledEmail(prev => (!prev));
  };
  return (
    <Box sx={{ borderRadius: 2, mt: 4 }}>
      <Box sx={{ mb: 2 }}>
        <Typography variant="h6" sx={{ fontSize: "24px", fontWeight: "500" }}>
          Settings
        </Typography>
      </Box>
      <Box
        display="flex"
        alignItems="center"
        justifyContent="space-between"
        width="100%"
        marginTop="20px"
        borderBottom="1px solid #cfd8dc"
      >
        <Box>
          <Typography variant="h6" style={{ fontSize: "16px" }}>
            Language
          </Typography>
          <Typography variant="body2" className="mt-1 mb-2">
            Select your preferred language
          </Typography>
        </Box>
        <Select
          value={language}
          onChange={handleChange}
          //   variant="outlined"
          sx={{ minWidth: 130, height: 40, borderRadius: 2 }}
        >
          <MenuItem value="english">English</MenuItem>
          <MenuItem value="french">French</MenuItem>
          <MenuItem value="spanish">Spanish</MenuItem>
        </Select>
      </Box>
      <Box
        display="flex"
        alignItems="center"
        justifyContent="space-between"
        width="100%"
        marginTop="20px"
        borderBottom="1px solid #cfd8dc"
      >
        <Box>
          <Typography variant="h6" style={{ fontSize: "16px" }}>
            Two-Factor Authentication
          </Typography>
          <Typography variant="body2" className="mb-2">
            Keep your account secure by enabling 2FA via your registered email
            address
          </Typography>
        </Box>
        <FormControlLabel
          control={
            <Switch
              checked={enabledAuth}
              onChange={handleClickAuth}
              name="twoFactorAuth"
              color="primary"
              sx={{
                '& .MuiSwitch-switchBase.Mui-checked': {
                  color: 'white',
                },
                '& .MuiSwitch-switchBase.Mui-checked + .MuiSwitch-track': {
                  backgroundColor: 'green',
                },
              }}
            />
          }
          label=""
        />
      </Box>
      <Box
        display="flex"
        alignItems="center"
        justifyContent="space-between"
        width="100%"
        marginTop="20px"
      >
        <Box>
          <Typography variant="h6" style={{ fontSize: "16px" }}>
            Email Notifications
          </Typography>
          <Typography variant="body2">
            Receive email Notifications
          </Typography>
        </Box>
        <FormControlLabel
          control={
            <Switch
              checked={enabledEmail}
              onChange={handleClickEmail}
              name="emailNotifications"
              color="primary"
              sx={{
                '& .MuiSwitch-switchBase.Mui-checked': {
                  color: 'white',
                },
                '& .MuiSwitch-switchBase.Mui-checked + .MuiSwitch-track': {
                  backgroundColor: 'green',
                },
              }}
            />
          }
          label=""
        />
      </Box>
    </Box>
  );
};

export default Setting;
