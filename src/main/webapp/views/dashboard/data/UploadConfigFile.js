import React, { useState, useEffect } from 'react';
import {
    Form, FormFeedback,
    Row, Col, Card, CardBody, FormGroup, Table,
    FormControl
} from 'react-bootstrap';
import Modal from 'react-bootstrap/Modal';
import Button from '@material-ui/core/Button'
import { makeStyles } from '@material-ui/core/styles'
import { Spinner } from 'react-bootstrap';
import axios from "axios";
import { toast } from 'react-toastify';
import 'react-toastify/dist/ReactToastify.css';
import { url } from '../../../api';
import { apiHelper } from '../../../apiHelpers/apiHelper';


const useStyles = makeStyles(theme => ({
    card: {
        margin: theme.spacing(20),
        display: 'flex',
        flexDirection: 'column',
        alignItems: 'center'
    },
    form: {
        width: '100%', // Fix IE 11 issue.
        marginTop: theme.spacing(3)
    },
    submit: {
        margin: theme.spacing(3, 0, 2)
    },
    cardBottom: {
        marginBottom: 20
    },
    Select: {
        height: 45,
        width: 350
    },
    button: {
        margin: theme.spacing(1)
    },

    root: {
        '& > *': {
            margin: theme.spacing(1)
        }
    },
    input: {
        display: 'none'
    },
    error: {
        color: "#f85032",
        fontSize: "11px",
    },
    success: {
        color: "#4BB543 ",
        fontSize: "11px",
    },
    header: {
        fontWeight: 600
    }
}))



const UploadConfigFile = (props) => {
    const classes = useStyles()
    const defaultValues = { file: "", }
    const [patDetails, setPatDetails] = useState(defaultValues);
    const [serverUrl, setServerUrl] = useState('');
    const [saving, setSaving] = useState(false);

    const [errors, setErrors] = useState({});
    const [fileToUpload, setFileToUpload] = useState(null)
    const [dataJSONFile, setDataJSONFile] = useState(null)
    const [dataJSONFileContent, setDataJSONFileContent] = useState(null)

    const handleInputChange = e => {
        setPatDetails({ ...patDetails, [e.target.name]: e.target.value });
    }
    const handleUrlChange = (e) => {
        setServerUrl(e.target.value)

    }
    /*****  Validation */
    const validate = () => {
        let temp = { ...errors };
        temp.file = patDetails.file
            ? ""
            : "File is required";

        setErrors({
            ...temp,
        });
        return Object.values(temp).every((x) => x === "");
    };

    const handleSubmit = (e) => {
        e.preventDefault();
        setSaving(true);
        const formData = new FormData();
        formData.append('file', fileToUpload);
        
        // formData.append('url', serverUrl);
        apiHelper.postResource(`${url}config-file`, dataJSONFile, {
            // headers: {
            //     'Content-Type': 'multipart/form-data'
            // }
        })
            .then(response => {
                setSaving(false);
                toast.success("Config File Uploaded Successful");
                setDataJSONFile(null);
                setDataJSONFileContent(null)
                setFileToUpload(null)
                setServerUrl(null)
                props.serverConfigFile();
                props.toggleModal()

            })
            .catch(error => {
                setSaving(false);
                toast.error(error);
                // props.toggleModal();
            });
        props.toggleModal()
    }

    const readFileOnUpload = (uploadedFile) => {
        setFileToUpload(uploadedFile);
        const fileReader = new FileReader();
        fileReader.onloadend = () => {
            try {
                const asJson = JSON.parse(fileReader.result);
                setDataJSONFile(asJson);
                setDataJSONFileContent(fileReader.result)
                setServerUrl(asJson.configServerUrl)
            } catch (e) {
                setDataJSONFile("**Not valid JSON file!**");
            }
        }
        if (uploadedFile !== undefined)
            fileReader.readAsText(uploadedFile);
    }


    return (
        <div >
            <Modal
                show={props.showModal}
                size='lg'
                onHide={() => props.toggleModal()}
                dialogClassName="modal-90w"
                aria-labelledby="custom-modal-styling-title"
                enforceFocus={true}
            >
                <Modal.Header closeButton>
                    <Modal.Title id="custom-modal-styling-title">
                        {'Uplaod Configuration File'}
                    </Modal.Title>
                </Modal.Header>
                <Modal.Body>
                    <Card >
                        <CardBody>
                            <Row >
                                <Col md={12}>
                                    <FormGroup>
                                        <Form.Label>Config File</Form.Label>
                                        <FormControl
                                            type="file"
                                            name="file"
                                            id="file"
                                            accept=".json"
                                            onChange={(e) => readFileOnUpload(e.target.files[0])}
                                            style={{ border: "1px solid #014D88", borderRadius: "0.2rem" }}
                                            required
                                        />
                                        {errors.file !== "" ? (
                                            <span className={classes.error}>{errors.file}</span>
                                        ) : ""}

                                    </FormGroup>
                                </Col>
                                <Col md={12}>
                                    <FormGroup>
                                        <Form.Label >Server Url</Form.Label>
                                        <FormControl
                                            type="text"
                                            name="url"
                                            cols="15"
                                            rows="25"
                                            value={serverUrl}
                                            // onChange={(e) => handleUrlChange(e)}
                                            disabled
                                        />

                                    </FormGroup>
                                </Col>
                                <Col md={12}>
                                    <FormGroup>
                                        <Form.Label >App Key</Form.Label>
                                        <FormControl
                                            type="text"
                                            name="appKey"
                                            cols="15"
                                            rows="25"
                                            value={dataJSONFile ? dataJSONFile.appKey : ''}
                                            disabled
                                        />

                                    </FormGroup>
                                </Col>
                                {dataJSONFileContent !== null && (
                                    <>
                                        <Col md={12}>
                                            <FormGroup>
                                                <Form.Label >Config File</Form.Label>
                                                <FormControl
                                                    as="textarea"
                                                    name="file"
                                                    cols="15"
                                                    rows="25"
                                                    disabled
                                                    value={dataJSONFileContent}
                                                />

                                            </FormGroup>
                                        </Col>
                                    </>
                                )}
                            </Row>
                            {saving ? <Spinner /> : ""}
                            <br />
                            <Button
                                type='submit'
                                variant='contained'
                                style={{ backgroundColor: '#0b795f', fontWeight: "bolder" }}
                                onClick={handleSubmit}
                            >
                                <span style={{ textTransform: "capitalize ", color: "#fff" }}>Upload Config File</span>
                            </Button>
                        </CardBody>
                    </Card>

                </Modal.Body>
            </Modal>

            {/* <Modal isOpen={props.showModal} toggle={props.toggleModal} className={props.className} size="lg" backdrop="static">
                <Form >
                    <ModalHeader className={classes.header} toggle={props.toggleModal}>UPLOAD CONFIG FILE</ModalHeader>
                    <ModalBody>
                        <Card >
                            <CardBody>
                                <Row >
                                    <Col md={12}>
                                        <FormGroup>
                                            <Form.Label>Config File</Form.Label>
                                            <FormControl
                                                type="file"
                                                name="file"
                                                id="file"
                                                accept=".json"
                                                onChange={(e) => readFileOnUpload(e.target.files[0])}
                                                style={{ border: "1px solid #014D88", borderRadius: "0.2rem" }}
                                                required
                                            />
                                            {errors.file !== "" ? (
                                                <span className={classes.error}>{errors.file}</span>
                                            ) : ""}

                                        </FormGroup>
                                    </Col>
                                    <Col md={12}>
                                        <FormGroup>
                                            <Form.Label >Server Url</Form.Label>
                                            <FormControl
                                                type="text"
                                                name="url"
                                                cols="15"
                                                rows="25"
                                                value={serverUrl}
                                                // onChange={(e) => handleUrlChange(e)}
                                                disabled
                                            />

                                        </FormGroup>
                                    </Col>
                                    <Col md={12}>
                                        <FormGroup>
                                            <Form.Label >App Key</Form.Label>
                                            <FormControl
                                                type="text"
                                                name="appKey"
                                                cols="15"
                                                rows="25"
                                                value={dataJSONFile ? dataJSONFile.appKey : ''}
                                                disabled
                                            />

                                        </FormGroup>
                                    </Col>
                                    {dataJSONFileContent !== null && (
                                        <>
                                            <Col md={12}>
                                                <FormGroup>
                                                    <Form.Label >Config File</Form.Label>
                                                    <FormControl
                                                        type="textarea"
                                                        name="file"
                                                        cols="15"
                                                        rows="25"
                                                        value={dataJSONFileContent}
                                                    />

                                                </FormGroup>
                                            </Col>
                                        </>
                                    )}
                                </Row>
                                {saving ? <Spinner /> : ""}
                                <br />
                                <Button
                                    type='submit'
                                    variant='contained'
                                    style={{ backgroundColor: '#0b795f', fontWeight: "bolder" }}
                                    onClick={handleSubmit}
                                >
                                    <span style={{ textTransform: "capitalize ", color: "#fff" }}>Upload Config File</span>
                                </Button>
                            </CardBody>
                        </Card>
                    </ModalBody>
                </Form>
            </Modal> */}
        </div>
    );
}

export default UploadConfigFile;
