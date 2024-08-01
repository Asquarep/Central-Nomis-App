import { useEffect, useState } from 'react';
// import { Form } from 'react-bootstrap';
import Button from 'react-bootstrap/Button';
import Modal from 'react-bootstrap/Modal';
import { apiHelper } from "../../../../apiHelpers/apiHelper";
import { url } from "../../../../api";
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";

const CreateSchoolModal = ({ showModal, editData, toggleModal }) => {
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
            apiHelper.getResource(`${url}organizations/hierarchy/1/2?page=0&size=10000`)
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


    const [errors, setErrors] = useState({})
    const validate = () => {
        let temp = { ...errors };
        temp.name = data.name
            ? ""
            : "Name is required";
        temp.stateId = data.stateId
            ? ""
            : "State is required";
        temp.lgaId = data.lgaId
            ? ""
            : "LGA is required";
        temp.address = data.address
            ? ""
            : "Address  is required";
        temp.type = data.type
            ? ""
            : "Type  is required";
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

    useEffect(()=> {
        GetStateByCountryId()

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
                        {'Create School'}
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
                                            <Form.Label>State <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                 value={data.stateId} name='stateId' id='stateId' onChange={GetLGAs} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select State</option>
                                                {states.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.stateId !== "" ? (
                                                <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.stateId}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Col md={6}>
                                        <Form.Group>
                                            <Form.Label>LGA <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                            <select
                                                sx={{ height: "40px", border:'.1px solid #eee' }}
                                                value={data.lgaId} name='lgaId' id='lgaId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                <option value={''}>Select LGA</option>
                                                {lgas.map((each) => (
                                                    <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                                ))}
                                            </select>
                                            {errors?.lgaId !== "" ? (
                                                <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.lgaId}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Col md={12}>
                                        <Form.Group>
                                            <Form.Label>School Name <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                            <Form.Control
                                                type='text'
                                                as={'input'}
                                                name='name'
                                                id='name'
                                                placeholder='School Name'
                                                value={data?.name}
                                                onChange={(e) => handleChange(e)}
                                            />
                                            {errors?.name !== "" ? (
                                                <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.name}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>

                                    <Col md={12}>
                                        <Form.Group>
                                            <Form.Label>School Address <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                            <Form.Control
                                                type='textarea'
                                                as={'textarea'}
                                                name='address'
                                                id='address'
                                                placeholder='Address'
                                                value={data?.address}
                                                onChange={handleChange}

                                            />
                                            {errors?.address !== "" ? (
                                                <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.address}</span>
                                            ) : ""}
                                        </Form.Group>
                                    </Col>
                                    <Col md={12}>
                                        <Form.Group>
                                            <Form.Label>School Type <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                            <Form.Control
                                                type='text'
                                                as={'input'}
                                                name='type'
                                                id='type'
                                                placeholder='School Type'
                                                value={data?.type}
                                                onChange={handleChange}

                                            />
                                            {errors?.type !== "" ? (
                                                <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.type}</span>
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
export default CreateSchoolModal;