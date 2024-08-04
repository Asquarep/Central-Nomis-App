import { useEffect, useState } from 'react';
// import { Form } from 'react-bootstrap';
import Button from 'react-bootstrap/Button';
import Modal from 'react-bootstrap/Modal';
import { apiHelper } from "../../../../apiHelpers/apiHelper";
import { url } from "../../../../api";
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";
import { error } from 'highcharts';

const CreateCboModal = ({ showModal, editData, toggleModal }) => {
    const classes = {
        error:{
            color: 'red'
        }
    }

    const [data, setData] = useState({
        name: '',
        description: ''
    })

    useEffect(()=> {
        if (editData !== null && editData !== undefined){
            setData(editData)
        }
    })

    const [errors, setErrors] = useState({})
    const validate = () => {
        let temp = { ...errors };
        temp.name = data.name
            ? ""
            : "Name is required";
        temp.description = data.description
            ? ""
            : "Description  is required";
        temp.code = data.code
            ? ""
            : "Code  is required";
        setErrors({
            ...temp,
        });
        return Object.values(temp).every((x) => x == "");
    }

    const handleSubmit = () => {
        if (validate()) {
            apiHelper.postResource(`${url}cbos`, data, {})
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
                        {'Create CBO'}
                    </Modal.Title>
                </Modal.Header>
                <Modal.Body>
                    <Form>
                    {/* {modalComponents} */}
                    <div>
                <Card >
                    <CardBody>
                        <Row>
                            <Col md={12}>
                                <Form.Group>
                                    <Form.Label>Name <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                    <Form.Control
                                        type='text'
                                        as={'input'}
                                        name='name'
                                        id='name'
                                        placeholder='CBO Name'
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
                                    <Form.Label>CBO Code <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                    <Form.Control
                                        type='text'
                                        as={'input'}
                                        name='code'
                                        id='code'
                                        placeholder='CBO code'
                                        value={data?.code}
                                        onChange={(e) => handleChange(e)}
                                    />
                                    {errors?.code !== "" ? (
                                        <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.code}</span>
                                    ) : ""}
                                </Form.Group>
                            </Col>

                            <Col md={12}>
                                <Form.Group>
                                    <Form.Label>Description  (Address/Phone Number/Email) <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                    <Form.Control
                                        type='textarea'
                                        as={'textarea'}
                                        name='description'
                                        id='description'
                                        placeholder='Description'
                                        value={data?.description}
                                        onChange={handleChange}

                                    />
                                    {errors?.description !== "" ? (
                                        <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.description}</span>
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
            </Modal>

        </>
    )
}
export default CreateCboModal;