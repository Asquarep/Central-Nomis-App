import { useEffect, useState } from "react";
import Button from "react-bootstrap/Button";
import Modal from "react-bootstrap/Modal";
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";
import { FormControl, MenuItem, Select } from "@mui/material";

const CreateMenuManagementModal = ({
  showModal,
  toggleModal,
  editModal,
  refetch,
}) => {
  const CloseModal = () => {
    toggleModal();
  };

  return (
    <>
      <Modal
        show={showModal}
        size="lg"
        onHide={() => CloseModal()}
        dialogClassName="modal-90w"
        aria-labelledby="custom-modal-styling-title"
        enforceFocus={true}
      >
        <Modal.Header closeButton>
          <Modal.Title id="custom-modal-styling-title">
            {"Create Menu"}
          </Modal.Title>
        </Modal.Header>
        <Modal.Body>
          <Form>
            <div>
              <Card>
                <CardBody>
                  <Row>
                    <Col md={6}>
                      <Form.Group>
                        <FormControl sx={{ m: 0, width: "100%" }}>
                          <Form.Label>
                            Parent Menu{" "}
                            <span
                              style={{ fontWeight: "bold", color: "#DC143C" }}
                            >
                              *
                            </span>
                          </Form.Label>
                          <Select
                            labelId="demo-multiple-name-label"
                            id="parentName"
                            name="parentName"
                            multiple
                            value={"parentName" || []}
                            // input={<OutlinedInput label="Name" />}
                            placeholder="Parent Name"
                            sx={{ height: "40px", width: "100%" }}
                            //   disabled={disabled}
                          >
                          </Select>

                        </FormControl>
                      </Form.Group>
                    </Col>

                    <Col md={6}>
                      <Form.Group>
                        <Form.Label>
                          Menu Name{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <select
                          sx={{ height: "40px", border: ".1px solid #eee" }}
                            value={"menu name"}
                          name="menuName"
                          id="menuName"
                          className="selectpicker form-control"
                          data-style="py-0"
                        >
                        </select>
                      </Form.Group>
                    </Col>
                    <Col md={6}>
                      <Form.Group>
                        <Form.Label>
                          Menu Code{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <select
                          sx={{ height: "40px", border: ".1px solid #eee" }}
                            value={"code"}
                          name="menuCode"
                          id="menuCode"
                          className="selectpicker form-control"
                          data-style="py-0"
                        >
                        </select>
                      </Form.Group>
                    </Col>
                    <Col md={6}>
                      <Form.Group>
                        <Form.Label>
                        Menu Link/Url{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <select
                          sx={{ height: "40px", border: ".1px solid #eee" }}
                            value={"menuLink"}
                          name="menuLink"
                          id="menuLink"
                          className="selectpicker form-control"
                          data-style="py-0"
                        >
                        </select>
                      </Form.Group>
                    </Col>
                    <Col md={6}>
                      <Form.Group>
                        <Form.Label>
                          Icon{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <select
                          sx={{ height: "40px", border: ".1px solid #eee" }}
                            value={"menuIcon"}
                          name="menuIcon"
                          id="menuIcon"
                          className="selectpicker form-control"
                          data-style="py-0"
                        >
                        </select>
                      </Form.Group>
                    </Col>
                  </Row>
                </CardBody>
              </Card>
            </div>
            <div
              style={{
                display: "flex",
                justifyContent: "space-between",
                alignItems: "center",
              }}
            >
              <Button
                style={{ backgroundColor: "#eee", color: "#000" }}
                id="cancelButton"
                onClick={() => CloseModal()}
              >{`Cancel`}</Button>
              <Button
                type="button"
                // onClick={() => handleSubmit()}
                style={{ backgroundColor: "#0B795F" }}
                id="successButton"
              >{`Confirm`}</Button>
            </div>
          </Form>
        </Modal.Body>
      </Modal>
    </>
  );
};

export default CreateMenuManagementModal;
