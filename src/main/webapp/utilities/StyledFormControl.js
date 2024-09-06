import { Form } from "react-bootstrap";
import styled from "styled-components";

export const StyledFormControl = styled(Form.Control)`
  ::placeholder { 
      color: grey; 
      font-size: 10px
  }
  
`;