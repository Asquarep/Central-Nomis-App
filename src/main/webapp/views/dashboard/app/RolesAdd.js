import React, { useState } from 'react'
import { Row, Col, Form, InputGroup } from 'react-bootstrap'
import Card from '../../../components/Card'
import { Button } from '@mui/material'
import { FaEye } from "react-icons/fa"
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import FileDownloadIcon from '@mui/icons-material/FileDownload';
import axios from 'axios'
import { token, url } from '../../../api'


const RolesAdd = () => {

    const [userData, setUserData] = useState();

    const handleChange = (e) => {
        console.log("is changing");
        setUserData({ ...userData, [e.target.name]: e.target.value })
    }

    const customNavigate = useCustomNavigate()
    const doNavigate = (link) => {
        customNavigate(link)
    }
    const handleSubmit = () => {
        console.log(userData);
        axios.post(`${url}notification/`, userData, 
            { headers: { "Authorization": `Bearer ${token}` } 
        }).then((response) => {
            console.log("response", response);
            doNavigate("../system-configuration/UserGroups")
        }).catch((error) => {
            console.log(error);
          })
        doNavigate("../system-configuration/UserGroups")
    }
    const goBack = () => {
        doNavigate("../system-configuration/UserGroups")
        console.log(userData);
    }

    // const [showPassword, setShowPassword] = useState(false);
    // const [passwordFieldShow, setPasswordFieldShow] = useState('password')

    // const toggleShowPassword = (value) => {
    //    setShowPassword(value);
    //    setPasswordFieldShow(value ? 'text' : 'password')
    // }

    return (
        <>
            <div>
                <Row style={{ color: 'black' }}>
                    <Col xl="12" lg="12">
                        <Card>
                            <Card.Header className="d-flex justify-content-between">
                                <div className="header-title">
                                    <h4 className="card-title">Create New User Role </h4>
                                    <p style={{ fontSize: "12", marginTop: '20px' }}>Enter user role details below</p>
                                </div>
                            </Card.Header>
                            <Card.Body>
                                <div className="new-user-info">
                                    <form>
                                        <div className="row">
                                            <Form.Group className="col-md-8 form-group">
                                                <Form.Label htmlFor="name">Name Of User Role</Form.Label>
                                                <Form.Control name='name' onChange={handleChange} type="text" id="name" placeholder="name of user role" />
                                            </Form.Group>
                                            <Form.Group className="col-md-8 form-group">
                                                <Form.Label htmlFor="description">Description</Form.Label>
                                                <Form.Control as="textarea" rows={3} name='description' onChange={handleChange} id="description" placeholder="enter brief description of the role" />
                                            </Form.Group>

                                            <Form.Group className="col-sm-8 form-group">
                                                <Form.Label>Implementing Partner</Form.Label>
                                                <select name='implementingPartner' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                    <option value={''}>Select Implementing Partner</option>
                                                    <option value={'DEC'}>DEC</option>
                                                    <option value={'USAID'}>USAID</option>
                                                    <option value={'Data.Fi'}>Data.Fi</option>
                                                    <option value={'Guest User'}>Guest User</option>
                                                    <option value={'Super Admin'}>Super Admin</option>
                                                </select>
                                            </Form.Group>
                                            <Form.Group className="col-sm-8 form-group">
                                                <Form.Label>User Privileges</Form.Label>
                                                <select name='permissionNames' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                                    <option value={''}>Select Implementing Partner</option>
                                                    <option value={'DEC'}>DEC</option>
                                                    <option value={'USAID'}>USAID</option>
                                                    <option value={'Data.Fi'}>Data.Fi</option>
                                                    <option value={'Guest User'}>Guest User</option>
                                                    <option value={'Super Admin'}>Super Admin</option>
                                                </select>
                                            </Form.Group>
                                        </div>

                                        <br />
                                        <br />
                                        <br />


                                        <Button
                                            //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                                            startIcon={null}
                                            sx={{ bgcolor: '#fff', color: '#0B795F', marginX: '20px', border: '2px solid #0B795F' }}
                                            onClick={() => goBack()}
                                        >
                                            Cancel
                                        </Button>
                                        <Button
                                            //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                                            startIcon={null}
                                            sx={{ bgcolor: '#0B795F', color: '#fff', marginX: '20px' }}
                                            onClick={handleSubmit}
                                        >
                                            Add New Role
                                        </Button>
                                    </form>
                                </div>
                            </Card.Body>
                        </Card>
                    </Col>
                </Row>
            </div>
        </>
    )

}

export default RolesAdd;