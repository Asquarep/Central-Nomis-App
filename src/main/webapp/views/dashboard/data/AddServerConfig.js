import { useEffect, useState } from 'react';
// import { Form } from 'react-bootstrap';
import Button from 'react-bootstrap/Button';
import Modal from 'react-bootstrap/Modal';
import { Card, CardBody, Col, Form, Row } from "react-bootstrap";
import { StyledFormControl } from '../../../utilities/StyledFormControl';
import { apiHelper } from '../../../apiHelpers/apiHelper';
import { url } from '../../../api';

const AddServerConfig = ({ showModal, toggleModal, editData, refetch}) => {
    const classes = {}

    const [data, setData] = useState({
        url: '',
        serverName: ''
    })

    const [errors, setErrors] = useState({})
    const validate = () => {
        let temp = { ...errors };
        temp.url = data.url
            ? ""
            : "Server URL is required";
        temp.serverName = data.serverName
            ? ""
            : "Server Name  is required";
        setErrors({
            ...temp,
        });
        return Object.values(temp).every((x) => x == "");
    }

    useEffect(()=> {
        if (editData !== null && editData !== undefined){
            setData(editData)
        }
    })

    const handleSubmit = () => {
        if (validate()) {
            apiHelper.postResource(`${url}sync-server-config`, data, {})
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
        refetch()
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
                        {'Create Server Config'}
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
                                    <Form.Label>Server Name <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                    <StyledFormControl
                                        type='text'
                                        as={'input'}
                                        name='serverName'
                                        id='serverName'
                                        placeholder='Server Name'
                                        value={data?.serverName}
                                        onChange={handleChange}

                                    />
                                    {errors?.description !== "" ? (
                                        <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.description}</span>
                                    ) : ""}
                                </Form.Group>
                            </Col>
                            <Col md={12}>
                                <Form.Group>
                                    <Form.Label>Server URL <span style={{ fontWeight: 'bold', color: '#DC143C' }}>*</span></Form.Label>
                                    <StyledFormControl
                                        type='text'
                                        as={'input'}
                                        name='url'
                                        id='url'
                                        placeholder='Server URL'
                                        value={data?.url}
                                        onChange={(e) => handleChange(e)}
                                    />
                                    {errors?.name !== "" ? (
                                        <span className={classes.error} style={{color: '#DC143C', fontSize: '13px'}}>{errors?.name}</span>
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
export default AddServerConfig;