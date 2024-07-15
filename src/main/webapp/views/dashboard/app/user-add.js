import React, { useEffect, useState } from 'react'
import { Row, Col, Form, InputGroup } from 'react-bootstrap'
import Card from '../../../components/Card'
import { Box, Button, FormControl, InputLabel, MenuItem, OutlinedInput, Select, Typography } from '@mui/material'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined'
import axios from 'axios'
import { token, url } from '../../../api'
import { apiHelper } from '../../../apiHelpers/apiHelper'
import { useLocation } from 'react-router-dom'

const ITEM_HEIGHT = 48;
const ITEM_PADDING_TOP = 8;
const MenuProps = {
   PaperProps: {
      style: {
         maxHeight: ITEM_HEIGHT * 4.5 + ITEM_PADDING_TOP,
         width: 250,
      },
   },
};

//  const roles2 = [{name: 'hello'},{name:'hey'}]
const UserAdd = (props) => {
   
   const location = useLocation();
   const {pathname, state} = location;
   const [userData, setUserData] = useState(
      {
         id : 0,
         firstName : "",
         lastName : "",
         username : "",
         email : "",
         phoneNumber : "",
         enabled : null,
         userUuid : "",
         roleNames : [],
         permissions : [],
         currentOrganisationUnitName : "",
         currentOrganisationUnitId : ""
     }
   );
   const [organisations, setOrganisations] = useState([]);
   const [organisationsState, setOrganisationsState] = useState([]);
   const [roles, setRoles] = useState([]);
   const [roleState, setRoleState] = useState([]);
   const [disabled, setDisabled] = useState(false)
   const [isViewPage, setIsViewPage] = useState(false)
   const [isUpdatePage, setIsUpdatePage] = useState(false)

   const handleChange = (e) => {
      setUserData({ ...userData, [e.target.name]: e.target.value })
   }
   const customNavigate = useCustomNavigate();

   const handleChangeRoles = (e) => {
      const value = e.target.value
      setRoleState(typeof value === 'string' ? value.split(',') : value)
   }


   const handleChangeOrgUnits = (e) => {
      const value = e.target.value
      setOrganisationsState(typeof value === 'string' ? value.split(',') : value)
   }

   const doNavigate = (link) => {
      customNavigate(link)
   }

   const getOrgs = () => {
      apiHelper.getResource(`${url}organizations`)
         .then((response) => {
            setOrganisations(response.data)
         })
         .catch((err) => {
            console.log(err);
         })
   }
   const getRoles = () => {
      apiHelper.getResource(`${url}roles`)
         .then((response) => {
            setRoles(response.data)
         })
         .catch((err) => {
            console.log(err);
         })
   }

   function setCurrentState() {
      setUserData({...state, organisationId: state.currentOrganisationUnitId})
      setRoleState(state?.roles  || [])
      setOrganisationsState(state?.organisationIds || [])
   }
   useEffect(() => {
      getOrgs()
      getRoles()
      if (pathname === '/system-configuration/editUser') {
         setCurrentState()
         setIsUpdatePage(true)
      }else if (pathname === '/system-configuration/viewUser') {
         setCurrentState()
         setDisabled(true)
         setIsViewPage(true)
      }

   }, [])
   
   const handleSubmit = () => {
      const data = { ...userData, roleNames: roleState, organisationIds: organisationsState }

      if (isUpdatePage) {
         apiHelper.putResource(`${url}users/${state.userUuid}`, data, {}
         ).then((response) => {
            goBack()
         }).catch((error) => {
            console.log(error);
         })
      } else {
         apiHelper.postResource(`${url}users/register`, data, {}
         ).then((response) => {
            goBack()
         }).catch((error) => {
            console.log(error);
         })
      }
   }

   const goBack = () => {
      doNavigate("../system-configuration/userList")
   }


   return (
      <>
         <div>
            <Row style={{ color: 'black' }}>
               <Col xl="12" lg="12">
                  <Card>
                     <Card.Header className="d-flex justify-content-between">
                        <div className="header-title">
                           {isUpdatePage && <h4 className="card-title">Edit User Details</h4>}
                           {isViewPage && <h4 className="card-title">View User Details</h4>}
                           {(!isUpdatePage && !isViewPage) && <h4 className="card-title">Add New User</h4>}
                           {!isViewPage && <p style={{ fontSize: "12", marginTop: '20px' }}>Enter user details below</p>}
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
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="firstName">First Name:</Form.Label>
                                    <Form.Control disabled={disabled} value={userData.firstName} name='firstName' onChange={handleChange} type="text" id="firstName" placeholder="Enter First Name" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="lastName">Last Name:</Form.Label>
                                    <Form.Control disabled={disabled} value={userData.lastName} name='lastName' onChange={handleChange} type="text" id="lastName" placeholder="Last Name" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="username">Username</Form.Label>
                                    <Form.Control disabled={disabled} value={userData.username} name='username' onChange={handleChange} type="text" id="username" placeholder="username" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="phoneNumber">Phone Number</Form.Label>
                                    <Form.Control disabled={disabled} value={userData.phoneNumber} name='phoneNumber' onChange={handleChange} type="text" id="phoneNumber" placeholder="Phone Number" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4  form-group">
                                    <Form.Label htmlFor="email">Email:</Form.Label>
                                    <Form.Control disabled={disabled} value={userData.email} name='email' onChange={handleChange} type="email" id="email" placeholder="Email" />
                                 </Form.Group>
                                 {!isViewPage && <Row className='col-md-12 row new-user-info' style={{ marginLeft: '0px', paddingLeft: '0px', paddingRight: '0px', marginRight: '0px' }}>
                                    <Form.Group className="col-md-4 form-group">
                                       <Form.Label htmlFor="password">Password</Form.Label>
                                       <Form.Control disabled={disabled} value={userData.password} name='password' onChange={handleChange} type="password" id="password" placeholder="Password" />
                                    </Form.Group>
                                    <Form.Group className="col-md-4 form-group">
                                       <Form.Label htmlFor="confirmPassword">Confirm Password</Form.Label>
                                       <Form.Control disabled={disabled} value={userData.confirmPassword} name='confirmPassword' onChange={handleChange} type="password" id="confirmPassword" placeholder="Confirm Password" />
                                    </Form.Group>
                                 </Row>}
                                 <Form.Group className="col-sm-7 form-group">
                                    <FormControl sx={{ m: 0, width: "100%" }}>
                                       <Form.Label>User Groups</Form.Label>
                                       {/* <InputLabel id="demo-multiple-name-label">Name</InputLabel> */}
                                       <Select
                                          labelId="demo-multiple-name-label"
                                          id="roles"
                                          name='roleNames'
                                          multiple
                                          value={roleState  || []}
                                          onChange={handleChangeRoles}
                                          // input={<OutlinedInput label="Name" />}
                                          MenuProps={MenuProps}
                                          placeholder="Select Roles"
                                          sx={{ height: "40px" }}
                                          disabled={disabled}
                                       >
                                          {roles.map((each) => (<MenuItem
                                             key={each.name}
                                             value={each.code}
                                          // style={getStyles(name, personName, theme)}
                                          >
                                             {each.name}
                                          </MenuItem>))}
                                       </Select>
                                    </FormControl>
                                 </Form.Group>
                                 <Form.Group className="col-sm-7 form-group">
                                    <Form.Label>Partner</Form.Label>
                                    <select
                                       sx={{ height: "40px", border:'.1px solid #eee' }}
                                       disabled={disabled} value={userData.organisationId} name='organisationId' id='organisationId' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                       <option value={''}>Select Partner</option>
                                       {organisations.map((each) => (
                                          <option key={`${each.name}: ${each.id}`} value={each.id}>{each.name}</option>
                                       ))}
                                    </select>
                                 </Form.Group>
                                 <Form.Group className="col-sm-7 form-group">
                                    <FormControl sx={{ m: 0, width: "100%" }}>
                                       <Form.Label>Organisations</Form.Label>
                                       {/* <InputLabel id="demo-multiple-name-label">Name</InputLabel> */}
                                       <Select
                                          labelId="demo-multiple-name-label"
                                          id="organisationIds"
                                          name='organisationIds'
                                          multiple
                                          value={organisationsState}
                                          onChange={handleChangeOrgUnits}
                                          // input={<OutlinedInput label="Name" />}
                                          MenuProps={MenuProps}
                                          placeholder="Select Organisations"
                                          sx={{ height: "40px", border:'.1px solid #eee'  }}
                                          disabled={disabled}
                                       >
                                          {organisations.map((each) => (<MenuItem
                                             key={`${each.id}: ${each.name}`}
                                             value={each.id}
                                          // style={getStyles(name, personName, theme)}
                                          >
                                             {each.name}
                                          </MenuItem>))}
                                       </Select>
                                    </FormControl>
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
                              {!isViewPage && <Button
                                 //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                                 startIcon={null}
                                 sx={{ bgcolor: '#0B795F', color: '#fff', marginX: '20px' }}
                                 onClick={handleSubmit}
                                 disabled={disabled}
                              >
                                 {isUpdatePage ? 'Update User' : 'Add New User'}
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

export default UserAdd;