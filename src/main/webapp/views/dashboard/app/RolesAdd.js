import React, { useEffect, useState } from 'react'
import { Row, Col, Form, InputGroup } from 'react-bootstrap'
import Card from '../../../components/Card'
import { Box, Button, FormControl, MenuItem, Select, Typography } from '@mui/material'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined'
import axios from 'axios'
import { token, url } from '../../../api'
import { MenuProps } from '../../../utilities/CustomValuesAndFunctions'
import { apiHelper } from '../../../apiHelpers/apiHelper'
import { useLocation } from 'react-router-dom'
import DualListBox from "react-dual-listbox";


const RolesAdd = () => {
    const [userData, setUserData] = useState({
        name: "",
        description: "",
        code: "",
        permissions: []
    });
    const [permissions, setPermissions] = useState([]);
    const [permissionsState, setPermissionsState] = useState([]);
    const [menus, setMenus] = useState([]);
    const [menusState, setMenusState] = useState([]);  
    const [disabled, setDisabled] = useState(false);
    const [isUpdatePage, setIsUpdatePage] = useState(false);
    const [isViewPage, setIsViewPage] = useState(false);
    const location = useLocation();
    const {pathname, state} = location;

    const handleChange = (e) => {
        setUserData({ ...userData, [e.target.name]: e.target.value })
    }

    const GetMenusWithChildren = (menu) => {
        apiHelper.getResource(`${url}menu/all?withChild=true`, {})
        .then((res)=> {
          setMenus(Object.entries(res).map(([key, value]) => ({
            label: value.label,
            value: value.id,
          })));
        })
    }
    const handleChangeMenus = (e) => {
      setMenusState(e)
    }

    const getPermissions = () => {
        apiHelper.getResource(`${url}permissions`)
        .then((response) => {
            setPermissions(Object.entries(response.data).map(([key, value]) => ({
                label: value.name,
                value: value.code,
              })))
           })
           .catch((err) => {
              console.log(err);
           })
     }
  
     function setCurrentState() {
        setUserData(state)
        setPermissionsState(state.permissions ? 
            state.permissions.map((each) => (each.code)) : []
        )
        setMenusState(state.menus ? state.menus.map((each) => (each.id)) : [])
     }
     useEffect(() => {
        GetMenusWithChildren()
        getPermissions()
        if (pathname === '/system-configuration/editUserGroup') {
           setCurrentState()
           setIsUpdatePage(true)
        } else if (pathname === '/system-configuration/viewUserGroup') {
           setCurrentState()
           setDisabled(true)
           setIsViewPage(true)
        }
  
     }, [])

    const customNavigate = useCustomNavigate()
    const doNavigate = (link) => {
        customNavigate(link)
    }
    const handleSubmit = () => {
        const data = {...userData, permissions: permissionsState, menuIds: menusState}
        if (isUpdatePage) {
            apiHelper.putResource(`${url}roles/${state.code}`, data, {}
            ).then((response) => {
               goBack()
            }).catch((error) => {
               console.log(error);
            })
         } else {
            apiHelper.postResource(`${url}roles`, data, {})
            .then((response) => {
                doNavigate("../system-configuration/UserGroups")
            }).catch((error) => {
                console.log(error);
            })
        }
        // doNavigate("../system-configuration/UserGroups")
    }
    const goBack = () => {
        doNavigate("../system-configuration/UserGroups")
    }

    const handleChangePrivileges = (e) => {
        
        // setPermissionsState(typeof value === 'string' ? value.split(',') : value)
        setPermissionsState(e)
     }


    return (
        <>
            <div>
                <Row style={{ color: 'black' }}>
                    <Col xl="12" lg="12">
                        <Card>
                            <Card.Header className="d-flex justify-content-between">
                                <div className="header-title">
                                    {isUpdatePage && <h4 className="card-title">Edit User Role</h4>}
                                    {isViewPage && <h4 className="card-title">View Role Details</h4>}
                                    {(!isUpdatePage && !isViewPage) && <h4 className="card-title">Create New User Role</h4>}
                                    {!isViewPage && <p style={{ fontSize: "12", marginTop: '20px' }}>Enter user role details below</p>}
                                </div>
                                <Box onClick={() => goBack()} sx={{ boxShadow: 'none', display: "flex", justifyContent: "flex-start", marginX: "10px", cursor: 'pointer' }}>
                                    <ArrowBackIosNewOutlinedIcon />
                                    <Typography fontWeight={600}>
                                        Back
                                    </Typography>
                                </Box>
                            </Card.Header>
                            <Card.Body>
                                <div className="new-user-info">
                                    <form>
                                        <div className="row">
                                            <Form.Group className="col-md-8 form-group">
                                                <Form.Label htmlFor="name">Name Of User Role</Form.Label>
                                                <Form.Control value={userData.name} disabled={disabled} name='name' onChange={handleChange} type="text" id="name" placeholder="name of user role" />
                                            </Form.Group>
                                            <Form.Group className="col-md-8 form-group">
                                                <Form.Label htmlFor="description">Description</Form.Label>
                                                <Form.Control value={userData.description} disabled={disabled} as="textarea" rows={3} name='description' onChange={handleChange} id="description" placeholder="enter brief description of the role" />
                                            </Form.Group>
                                            {/* <Form.Group className="col-sm-8 form-group">
                                                <FormControl sx={{ m: 0, width: "100%" }}>
                                                    <Form.Label>User Privileges</Form.Label>
                                                    <Select
                                                        labelId="demo-multiple-name-label"
                                                        id="permissions"
                                                        name='permissions'
                                                        multiple
                                                        value={permissionsState}
                                                        onChange={handleChangePrivileges}
                                                        MenuProps={MenuProps}
                                                        placeholder="Select Permissions"
                                                        sx={{ height: "40px", border: '.1px solid #eee' }}
                                                        disabled={disabled}
                                                    >
                                                        {permissions.map((each) => (<MenuItem
                                                            key={`${each.code}: ${each.name}`}
                                                            value={each.code}
                                                        >
                                                            {each.name}
                                                        </MenuItem>))}
                                                    </Select>
                                                </FormControl>
                                            </Form.Group> */}
                                            <Form.Group className="col-sm-12 form-group">
                                                <FormControl sx={{ m: 0, width: "100%" }}>
                                                    <Form.Label>User Privileges</Form.Label>
                                                    <DualListBox
                                                        canFilter
                                                        options={permissions}
                                                        onChange={handleChangePrivileges}
                                                        selected={permissionsState}
                                                        style={{ border: 'solid 1px #014d88', borderRadius: '5px' }}
                                                    />
                                                </FormControl>
                                            </Form.Group>
                                            <Form.Group className="col-sm-12 form-group">
                                                <FormControl sx={{ m: 0, width: "100%" }}>
                                                    <Form.Label>Menus</Form.Label>
                                                    <DualListBox
                                                        canFilter
                                                        options={menus}
                                                        onChange={handleChangeMenus}
                                                        selected={menusState}
                                                        style={{ border: 'solid 1px #014d88', borderRadius: '5px' }}
                                                    />
                                                </FormControl>
                                            </Form.Group>
                                        </div>
                                        <br /> <br /> <br />
                                        {!isViewPage && <Button
                                            startIcon={null}
                                            sx={{ bgcolor: '#fff', color: '#0B795F', marginX: '20px', border: '2px solid #0B795F' }}
                                            onClick={() => goBack()}
                                        >
                                            Cancel
                                        </Button>}
                                        {!isViewPage && <Button
                                            startIcon={null}
                                            sx={{ bgcolor: '#0B795F', color: '#fff', marginX: '20px' }}
                                            onClick={handleSubmit}
                                        >
                                            {isUpdatePage ? 'Update Role': 'Add New Role'}
                                        </Button>}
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