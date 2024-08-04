import { useEffect, useState } from "react";
import Button from "react-bootstrap/Button";
import Modal from "react-bootstrap/Modal";
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";
import { FormControl, MenuItem, Select } from "@mui/material";
import { apiHelper } from "../../../apiHelpers/apiHelper";
import { url } from '../../../api';
import { MenuProps } from '../../../utilities/CustomValuesAndFunctions';

const CreateMenuManagementModal = ({
  showModal,
  toggleModal,
  parentMenuData,
  editData,
  refetch,
}) => {

    const classes = {}

    // const [parentValue,setParentValue] = useState([])
    // const [menuCode, setMenuCode] = useState([])
    // const [menuLink, setMenuLink] = useState([])
    // const [icon, setIcon] = useState([])

    const [data, setMenuData] = useState({
        name: '',
        code: '',
        url: '',
        icon: '',
        iconSource: '',
    })

    // const getAllParentNames = () => {
    //     apiHelper.getResource(`${url}menu/parent`)
    //         .then((res) => {
    //             console.log("this res", res)
    //             setParentValue(res);
    //         })    
      
    // }

    const handleSubmit = () => {
        console.log("submitting", data);
     
        if (validate()){
          console.log("Validated");
            apiHelper.postResource(`${url}menu/save`, data, {})
                .then((res) => {
                    CloseModal()
                })
        }
    }

    const handleChange = (e) => {
        setMenuData({ ...data, [e.target.name]: e.target.value })
    }

    const [errors, setErrors] = useState({})
    const validate = () => {
        let temp = { ...errors };
        temp.name = data.name
            ? ""
            : "name is required";
        temp.label = data.label
            ? ""
            : "display name is required";
        temp.url = data.url
            ? ""
            : "url is required";
        // temp.code = data.code
        //     ? ""
        //     : "code is required";
        temp.icon = data.icon
            ? ""
            : "icon is required";
        temp.iconSource = data.iconSource
            ? ""
            : "icon source is required";
        setErrors({
            ...temp,
        });
        return Object.values(temp).every((x) => x == "");
    }


    const CloseModal = () => {

        setMenuData(
            {
                name: '',
                code: '',
                url: '',
                icon: ''    
            }
        )

        refetch()
        toggleModal();
    };



    // useEffect(() => {
    //     getAllParentNames()
    // }, [])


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
                            {/* <span
                              style={{ fontWeight: "bold", color: "#DC143C" }}
                            >
                              *
                            </span> */}
                          </Form.Label>
                          <select
                            sx={{ height: "40px", border: '.1px solid #eee' }}
                            value={data.parentId} 
                            name='parentId' 
                            id='parentId' 
                            onChange={handleChange} 
                            className="selectpicker form-control" 
                            data-style="py-0">
                            <option value={''}>Select Parent Name</option>
                            {parentMenuData.map((each) => (
                                <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                            ))}
                        </select>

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
                        <Form.Control
                          type='text'
                          placeholder="menu Name"
                          as={'input'}
                            value={data.name}
                          name="name"
                          id="name"
                          onChange={(e) => handleChange(e)}
                      
                        />
                       {errors?.name !== "" ? (
                            <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.name}</span>
                        ) : ""}
                      </Form.Group>
                    </Col>
                    <Col md={6}>
                      <Form.Group>
                        <Form.Label>
                          Display Name{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <Form.Control
                          type='text'
                          placeholder="display Name"
                          as={'input'}
                          value={data.label}
                          name="label"
                          id="label"
                          onChange={(e) => handleChange(e)}
                      
                        />
                       {errors?.label !== "" ? (
                            <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.label}</span>
                        ) : ""}
                      </Form.Group>
                    </Col>
                    {/* <Col md={6}>
                      <Form.Group>
                        <Form.Label>
                          Menu Code{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <Form.Control
                          type='text'
                          placeholder="Menu Code"
                          as={'input'}
                            value={data.code}
                          name="code"
                          id="code"
                          onChange={(e) => handleChange(e)}
                         
                        />
                        {errors?.code !== "" ? (
                            <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.code}</span>
                        ) : ""}
                      </Form.Group>
                    </Col> */}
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
                        <Form.Control
                          type='text'
                          placeholder="menu url"
                          as={'input'}
                            value={data.url}
                          name="url"
                          id="url"
                          onChange={(e) => handleChange(e)}
                        />
                        {errors?.url !== "" ? (
                            <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.url}</span>
                        ) : ""}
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
                        <Form.Control
                          type='text'
                          placeholder="menu icon"
                          as={'input'}
                            value={data.icon}
                          name="icon"
                          id="icon"
                          onChange={(e) => handleChange(e)} 
                        />
                        {errors?.icon !== "" ? (
                            <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.icon}</span>
                        ) : ""}
                      </Form.Group>
                    </Col>
                    <Col md={6}>
                      <Form.Group>
                        <FormControl sx={{ m: 0, width: "100%" }}>
                          <Form.Label>
                            Icon Source{" "}
                            <span
                              style={{ fontWeight: "bold", color: "#DC143C" }}
                            >
                              *
                            </span>
                          </Form.Label>
                          <select
                            sx={{ height: "40px", border: '.1px solid #eee' }}
                            value={data.iconSource} 
                            name='iconSource' 
                            id='iconSource' 
                            onChange={handleChange} 
                            className="selectpicker form-control" 
                            data-style="py-0">
                            <option value={''}>Select Icon Source</option>
                            <option key={`bootstrap`} value={'bootstrap'}>Bootstrap Icons</option>
                            <option key={`material`} value={'material'}>Material Icons</option>
                        </select>

                        </FormControl>
                        {errors?.iconSource !== "" ? (
                            <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.iconSource}</span>
                        ) : ""}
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
                onClick={() => handleSubmit()}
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
