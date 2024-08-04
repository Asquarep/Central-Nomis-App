import { useEffect, useState } from 'react';
// import { Form } from 'react-bootstrap';
import Button from 'react-bootstrap/Button';
import Modal from 'react-bootstrap/Modal';
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";
import { url } from '../../../api';
import { apiHelper } from '../../../apiHelpers/apiHelper';
import { FormControl, MenuItem, Select } from '@mui/material';
import { MenuProps } from '../../../utilities/CustomValuesAndFunctions';

const CreateCboProjectModal = ({ showModal, toggleModal, editData, refetch }) => {
    const classes = {}

    const [data, setData] = useState({
        name: '',
        description: ''
    })

    const [donorList, setDonorList] = useState([])
    const [ipList, setIpList] = useState([])
    const [cboList, setCboList] = useState([])
    const [states, setStates] = useState([])
    const [lgas, setLgas] = useState([])
    const [organisationsState, setOrganisationsState] = useState([])

    const handleChangeOrgUnits = (e) => {
        const value = e.target.value
        setOrganisationsState(typeof value === 'string' ? value.split(',') : value)
        setData({ ...data, organisationUnitIds: value })
    }

    useEffect(() => {
        if (editData !== null && editData !== undefined) {
            setData(editData)
        }
    })

    // //Get States from selected country
    // const  GetStateByCountryId=() =>{
    //     async function getStateByCountryId() {
    //         apiHelper.getResource(`${url}organisation-units/hierarchy/1/2`)
    //         .then((response)=> {
    //             const stateList = response;
    //             setStates(stateList);       
    //         })
    //     }
    //     getStateByCountryId();
    // }


    const GetLGAs = e => {
        setData({ ...data, [e.target.name]: e.target.value });
        const stateId = e.target.value;
        async function getCharacters() {
            apiHelper.getResource(`${url}organizations/hierarchy/` + stateId + "/3?page=0&size=10000")
                .then((response) => {
                    console.log("response", response);
                    setLgas(response);
                })
        }
        getCharacters();

    }

    const FetchStates = () => {
        apiHelper.getResource(`${url}organizations/hierarchy/1/2?page=0&size=10000`)
            .then((res) => {
                setStates(res);
            })
    }
    const FetchDonors = () => {
        apiHelper.getResource(`${url}donors`)
            .then((res) => {
                setDonorList(res);
            })
    }
    const FetchIps = () => {
        apiHelper.getResource(`${url}implementers`)
            .then((res) => {
                setIpList(res);
            })
    }
    const FetchCbos = () => {
        apiHelper.getResource(`${url}cbos`)
            .then((res) => {
                setCboList(res);
            })
    }


    const [errors, setErrors] = useState({})
    const validate = () => {
        let temp = { ...errors };
        temp.description = data.description
            ? ""
            : "Project Name is required";
        temp.stateId = data.stateId
            ? ""
            : "State is required";
        temp.donorId = data.donorId
            ? ""
            : "Donor is required";
        temp.implementerId = data.implementerId
            ? ""
            : "Implementer is required";
        temp.cboId = data.cboId
            ? ""
            : "CBO is required";
        temp.organisationUnitIds = data.organisationUnitIds
            ? ""
            : "LGAs are required";
        setErrors({
            ...temp,
        });
        return Object.values(temp).every((x) => x == "");
    }

    const handleSubmit = () => {
        console.log("submitting", data);
        const toBeSent = { ...data, organisationUnitIds: organisationsState }
        if (validate()) {
            console.log("validation passed");
            apiHelper.postResource(`${url}cbo-projects`, toBeSent, {})
                .then((res) => {
                    CloseModal()
                })
        }
    }

    const handleChange = (e) => {
        setData({ ...data, [e.target.name]: e.target.value })
    }

    const CloseModal = () => {
        setData(
            {
                name: '',
                description: '',
                organisationUnitIds: [],
                donorId: "",
                stateId: "",
                implementerId: ""
                
            }
        )

        refetch()
        toggleModal()
    }

    useEffect(() => {
        FetchCbos()
        FetchDonors()
        FetchIps()
        FetchStates()
    }, [])


    return (
        <>
            <Modal

                show={showModal}
                size='lg'
                onHide={() => CloseModal()}
                dialogClassName="modal-90w"
                aria-labelledby="custom-modal-styling-title"
                enforceFocus={true}
            >
                <Modal.Header closeButton>
                    <Modal.Title id="custom-modal-styling-title">
                        {'Create CBO Project'}
                    </Modal.Title>
                </Modal.Header>
                <Modal.Body>
                    <Form>
                        {/* {modalComponents} */}
                        <div>
                            <Card >
                                <CardBody>
                                    <Row>

                                        <Col md={6}>
                                            <Form.Group>
                                                <Form.Label>Project Name <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                                <Form.Control
                                                    type='text'
                                                    as={'input'}
                                                    name='description'
                                                    id='description'
                                                    placeholder='Project Name'
                                                    value={data?.description}
                                                    onChange={(e) => handleChange(e)}
                                                />
                                                {errors?.description !== "" ? (
                                                    <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.description}</span>
                                                ) : ""}
                                            </Form.Group>
                                        </Col>

                                        <Col md={6}>
                                            <Form.Group>
                                                <Form.Label>Donor <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                                <select
                                                    sx={{ height: "40px", border: '.1px solid #eee' }}
                                                    value={data.donorId} name='donorId' id='donorId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                    <option value={''}>Select Donor</option>
                                                    {donorList.map((each) => (
                                                        <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                    ))}
                                                </select>
                                                {errors?.donorId !== "" ? (
                                                    <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.donorId}</span>
                                                ) : ""}
                                            </Form.Group>
                                        </Col>
                                        <Col md={6}>
                                            <Form.Group>
                                                <Form.Label>Implementing Partner <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                                <select
                                                    sx={{ height: "40px", border: '.1px solid #eee' }}
                                                    value={data.implementerId} name='implementerId' id='implementerId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                    <option value={''}>Select Implementing Partner</option>
                                                    {ipList.map((each) => (
                                                        <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                    ))}
                                                </select>
                                                {errors?.implementerId !== "" ? (
                                                    <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.implementerId}</span>
                                                ) : ""}
                                            </Form.Group>
                                        </Col>
                                        <Col md={6}>
                                            <Form.Group>
                                                <Form.Label>CBO <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                                <select
                                                    sx={{ height: "40px", border: '.1px solid #eee' }}
                                                    value={data.cboId} name='cboId' id='cboId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                    <option value={''}>Select CBO</option>
                                                    {cboList.map((each) => (
                                                        <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                    ))}
                                                </select>
                                                {errors?.donorId !== "" ? (
                                                    <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.donorId}</span>
                                                ) : ""}
                                            </Form.Group>
                                        </Col>
                                        <Form.Label>Location</Form.Label>

                                        <Col md={6}>
                                            <Form.Group>
                                                <Form.Label>State <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                                <select
                                                    sx={{ height: "40px", border: '.1px solid #eee' }}
                                                    value={data.stateId} name='stateId' id='stateId' onChange={GetLGAs} className="selectpicker form-control" data-style="py-0">
                                                    <option value={''}>Select State</option>
                                                    {states.map((each) => (
                                                        <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                    ))}
                                                </select>
                                                {errors?.stateId !== "" ? (
                                                    <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.stateId}</span>
                                                ) : ""}
                                            </Form.Group>
                                        </Col>
                                        <Col md={6}>
                                            <Form.Group>
                                            <FormControl sx={{ m: 0, width: "100%" }}>

                                                <Form.Label>LGA <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                                {/* <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                value={data.lgaId} name='lgaId' id='lgaId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select LGA</option>
                                                {lgas.map((each, index) => (
                                                    <option key={`${each.name}:-${each.id}:-${index}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select> */}
                                                <Select
                                                    labelId="demo-multiple-name-label"
                                                    id="organisationUnitIds"
                                                    name='organisationUnitIds'
                                                    multiple
                                                    value={organisationsState || []}
                                                    onChange={handleChangeOrgUnits}
                                                    // input={<OutlinedInput label="Name" />}
                                                    MenuProps={MenuProps}
                                                    placeholder="Select LGAs"
                                                    sx={{ height: "40px", width: "100%" }}
                                                //   disabled={disabled}
                                                >
                                                    {lgas.map((each) => (<MenuItem
                                                        key={each.name}
                                                        value={each.id}
                                                    // style={getStyles(name, personName, theme)}
                                                    >
                                                        {each.name}
                                                    </MenuItem>))}
                                                </Select>
                                                {errors?.organisationUnitIds !== "" ? (
                                                    <span className={`${classes.error}`} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.organisationUnitIds}</span>
                                                ) : ""}
                                            </FormControl>
                                            </Form.Group>
                                        </Col>
                                    </Row>
                                </CardBody>
                            </Card>
                        </div>
                        <div style={{ display: "flex", justifyContent: "space-between", alignItems: "center" }}>
                            <Button style={{ backgroundColor: '#eee', color: '#000' }} id='cancelButton' onClick={() => CloseModal()}>{`Cancel`}</Button>
                            <Button type='button' onClick={() => handleSubmit()} style={{ backgroundColor: '#0B795F' }} id='successButton'>{`Confirm`}</Button>
                        </div>
                    </Form>
                </Modal.Body>
            </Modal >

        </>
    )
}
export default CreateCboProjectModal;