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
import Stack from "@mui/material/Stack";
import useCustomNavigate from "../../../utilities/useCustomNavigate";
import { Row, Col, Form , Button} from "react-bootstrap";
import Card from "../../../components/Card";

const NewOrganization = () => {
  const [fileName, setFileName] = useState("");
  const [description, setDescription] = useState("");

  const handleFileChange = (event) => {
    const file = event.target.files[0];
    if (file) {
      setFileName(file.name);
      const currentDate = new Date().toLocaleDateString();
      setDescription(
        `Latest upload for the OVC beneficiary data as at: ${currentDate}`
      );
    }
  };

  // const customNavigate = useCustomNavigate();
  //  const doNavigate = (link) => {
  //     customNavigate(link);
  //  }

  // const handleConfirm = () => {
  //     doNavigate('//organizations/new-organization')
  // };

  return (
    <Row className="mt-4">
      <Col xl="12" lg="4">
        <Card>
          <Card.Header className="d-flex justify-content-between">
            <div className="header-title">
              <h4 className="card-title mb-2">Create New Organization</h4>
              <p className="card-subtitle">Enter organization details below:</p>
            </div>
          </Card.Header>
          <Card.Body>
            <Form style={{ color: 'black' }}>
              <Form.Group className="form-group" style={{ width: "50%" }}>
                <Form.Label htmlFor="furl">Name of Organization</Form.Label>
                <Form.Control
                  type="text"
                  id="furl"
                  placeholder="name of organization"
                />
              </Form.Group>
              <Form.Group className="form-group" style={{ width: "50%" }}>
                <Form.Label htmlFor="turl">Description</Form.Label>
                <Form.Control
                  type="text"
                  id="turl"
                  as="textarea"
                  rows={4}
                  placeholder="enter brief descripion of the organization"
                />
              </Form.Group>
              <Form.Group className="form-group mt-3">
                <Form.Label>Type of Organization</Form.Label>
                <Row>
                  <Col xs={6}>
                    <Form.Check
                      type="radio"
                      id="type1"
                      name="organizationType"
                      label="Implementing Partners (IP)"
                    />
                  </Col>
                  <Col xs={6}>
                    <Form.Check
                      type="radio"
                      id="type2"
                      name="organizationType"
                      label="Donor"
                    />
                  </Col>
                  <Col xs={6}>
                    <Form.Check
                      type="radio"
                      id="type3"
                      name="organizationType"
                      label="Community Based Organization (CBO)"
                    />
                  </Col>
                  <Col xs={6}>
                    <Form.Check
                      type="radio"
                      id="type4"
                      name="organizationType"
                      label="Other"
                    />
                  </Col>
                </Row>
              </Form.Group>
            </Form>
            <div
                className="mx-2"
                style={{
                  display: "flex",
                  flexDirection: "row",
                  marginTop: "6rem",
                  marginBottom: "6rem",
                }}
              >
                <Button
                  variant="outline"
                  style={{
                    width: "150px",
                    borderRadius: "8px",
                    borderColor: "#0C795E",
                    color: "#0C795E",
                  }}
                >
                  Cancel
                </Button>
                <Button
                  variant="secondary"
                  style={{
                    width: "150px",
                    borderRadius: "8px",
                    marginLeft: "8px",
                    backgroundColor: "#0C795E",
                  }}
                  // onClick={handleConfirm}
                >
                  Save
                </Button>
              </div>
          </Card.Body>
        </Card>
      </Col>
    </Row>
  );
};

export default NewOrganization;
