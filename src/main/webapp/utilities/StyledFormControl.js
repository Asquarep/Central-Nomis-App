import { Form } from "react-bootstrap";
import styled from "styled-components";

export const StyledFormControl = styled(Form.Control)`
  padding: 0.25em 1em;
  ::placeholder { 
      color: grey; 
      font-size: 10px
  }
  
`;