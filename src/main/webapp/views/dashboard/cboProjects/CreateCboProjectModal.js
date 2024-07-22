import { useEffect, useState } from 'react';
// import { Form } from 'react-bootstrap';
import Button from 'react-bootstrap/Button';
import Modal from 'react-bootstrap/Modal';
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";
import { url } from '../../../api';
import { apiHelper } from '../../../apiHelpers/apiHelper';

const CreateCboProjectModal = ({ showModal, toggleModal, editData}) => {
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

    useEffect(() => {
        if (editData !== null && editData !== undefined) {
            setData(editData)
        }
    })

    //Get States from selected country
    const  GetStateByCountryId=() =>{
        async function getStateByCountryId() {
            apiHelper.getResource(`${url}organisation-units/hierarchy/1/2`)
            .then((response)=> {
                const stateList = response;
                setStates(stateList);       
            })
        }
        getStateByCountryId();
    }


    const GetLGAs = e => {
        setData ({...data,  [e.target.name]: e.target.value});
        const stateId = e.target.value ;
        async function getCharacters() {
            apiHelper.getResource(`${url}organisation-units/hierarchy/`+stateId+"/3")
            .then((response) =>{
                setLgas(
                    Object.entries(response).map(([key, value]) => ({
                        label: value.name,
                        value: value.id,
                    }))
                    // response.data
    
                );
            })
        }
        getCharacters();

    }

    const FetchStates = () => {
        // apiHelper.getResource(`${url}organizations/hierarchy/1/2`)
        // .then((res) => {
        //    setStates(res);
        // })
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
        temp.lgaId = data.lgaId
            ? ""
            : "LGA is required";
        setErrors({
            ...temp,
        });
        return Object.values(temp).every((x) => x == "");
    }

    const handleSubmit = () => {
        console.log("submitting", data);
        if (validate()) {
            console.log("validation passed");
            apiHelper.postResource(`${url}schools`, data, {})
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
                description: ''
            }
        )

        toggleModal()
    }

    useEffect(() => {
        FetchCbos()
        FetchDonors()
        FetchIps()
        FetchStates()
    },[])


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
                                            <Form.Label>Project Name</Form.Label>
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
                                                <span className={classes.error}>{errors?.description}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>

                                    <Col md={6}>
                                        <Form.Group>
                                            <Form.Label>Donor</Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                 value={data.donorId} name='donorId' id='donorId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select Donor</option>
                                                {donorList.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.donorId !== "" ? (
                                                <span className={classes.error}>{errors?.donorId}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group>
                                            <Form.Label>Implementing Partner</Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                 value={data.implementerId} name='implementerId' id='implementerId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select Implementing Partner</option>
                                                {ipList.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.implementerId !== "" ? (
                                                <span className={classes.error}>{errors?.implementerId}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group>
                                            <Form.Label>CBO</Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                 value={data.cboId} name='cboId' id='cboId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select CBO</option>
                                                {cboList.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.donorId !== "" ? (
                                                <span className={classes.error}>{errors?.donorId}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Form.Label>Location</Form.Label>
                                    
                                    <Col md={6}>
                                        <Form.Group>
                                            <Form.Label>State</Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                 value={data.stateId} name='stateId' id='stateId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select State</option>
                                                {states.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.stateId !== "" ? (
                                                <span className={classes.error}>{errors?.stateId}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group>
                                            <Form.Label>State</Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                value={data.stateId} name='lgaId' id='lgaId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select LGA</option>
                                                {lgas.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.lgaId !== "" ? (
                                                <span className={classes.error}>{errors?.lgaId}</span>
                                            ) : ""}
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