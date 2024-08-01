import React from "react";
import { TextField, InputAdornment, Box } from "@mui/material";
import SearchIcon from "@mui/icons-material/Search";

const SearchBar = ({ value, onChange }) => {
  return (
    <Box display="flex" justifyContent="center">
      <TextField
        variant="outlined"
        placeholder="Search..."
        value={value}
        onChange={onChange}
        InputProps={{
          startAdornment: (
            <InputAdornment position="start">
              <SearchIcon />
            </InputAdornment>
          ),
        }}
        sx={{ width: "96%", mt: 2, mb: 2 }}
      />
    </Box>
  );
};

export default SearchBar;
