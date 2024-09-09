import { Form, } from "react-bootstrap";
import {
  FormControl as MuiFormControl,
} from "@mui/material";
import styled from "styled-components";
import Select from "@mui/material/Select";
import MenuItem from "@mui/material/MenuItem";
import FormControl from "@mui/material/FormControl";

export const StyledFormControl = styled(Form.Control)`
  ::placeholder {
    color: #b3c8cf;

    font-size: 12px;
  }
  border-radius: 2px;
  border: 1px solid #b3c8cf;
`;

export const StyledSelect = styled(Select)`
  ::placeholder {
    color: #b3c8cf;
    font-size: 12px;
  }
  border-radius: 0px;
  border: 0.5px solid #b3c8cf;
`;