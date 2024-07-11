import React, { useEffect, useState } from 'react'
import { Row, Col, Form, InputGroup } from 'react-bootstrap'
import Card from '../../../components/Card'
import { Box, Button, Typography } from '@mui/material'
import { FaEye } from "react-icons/fa"
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined'
import axios from 'axios'
import { token, url } from '../../../api'
import { apiHelper } from '../../../apiHelpers/apiHelper'


const UserAdd = () => {

   const [userData, setUserData] = useState();
   const [organisations, setOrganisations] = useState([]);
   const [roles, setRoles] = useState([]);

   const handleChange = (e) => {
      console.log("is changing");
      setUserData({ ...userData, [e.target.name]: e.target.value })
   }
   const customNavigate = useCustomNavigate();

   const doNavigate = (link) => {
      customNavigate(link)
   }

   const getOrgs = () => {
      apiHelper.getResource(`${url}organizations`)
      .then((response) => {
         setOrganisations(response)
      })
      .catch((err) => {
         console.log(err);
      })
      // axios.get(`${url}organizations`
      // ).then((response) => {
      //    setOrganisations(response.data.data)
      // })
   }
   const getRoles = () => {
      apiHelper.getResource(`${url}roles`)
      .then((response) => {
         setRoles(response)
      })
      .catch((err) => {
         console.log(err);
      })
   }

   useEffect(() => {
      getOrgs()
      getRoles()
   }, [])

   const handleSubmit = () => {

      console.log(userData);
      axios.post(`${url}users/register`, userData

      ).then((response) => {
         console.log("response", response);
         doNavigate("../system-configuration/userList")
      }).catch((error) => {
         console.log(error);
      })
      doNavigate("../system-configuration/userList")
   }
   const goBack = () => {
      doNavigate("../system-configuration/userList")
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
                           <h4 className="card-title">Add New User</h4>
                           <p style={{ fontSize: "12", marginTop: '20px' }}>Enter new user details below</p>
                        </div>
                        <Box onClick={()=> goBack()} sx={{ boxShadow: 'none', display: "flex", justifyContent: "flex-start", marginX: "10px", cursor: 'pointer' }}>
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
                                    <Form.Control name='firstName' onChange={handleChange} type="text" id="firstName" placeholder="Enter First Name" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="lastName">Last Name:</Form.Label>
                                    <Form.Control name='lastName' onChange={handleChange} type="text" id="lastName" placeholder="Last Name" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="username">Username</Form.Label>
                                    <Form.Control name='username' onChange={handleChange} type="text" id="username" placeholder="username" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4 form-group">
                                    <Form.Label htmlFor="phoneNumber">Phone Number</Form.Label>
                                    <Form.Control name='phoneNumber' onChange={handleChange} type="text" id="phoneNumber" placeholder="Phone Number" />
                                 </Form.Group>
                                 <Form.Group className="col-md-4  form-group">
                                    <Form.Label htmlFor="email">Email:</Form.Label>
                                    <Form.Control name='email' onChange={handleChange} type="email" id="email" placeholder="Email" />
                                 </Form.Group>
                                 <Row className='col-md-12 row new-user-info' style={{ marginLeft: '0px', paddingLeft: '0px', paddingRight: '0px', marginRight: '0px' }}>
                                    <Form.Group className="col-md-4 form-group">
                                       <Form.Label htmlFor="password">Password</Form.Label>
                                       <Form.Control name='password' onChange={handleChange} type="password" id="password" placeholder="Password" />
                                    </Form.Group>
                                    <Form.Group className="col-md-4 form-group">
                                       <Form.Label htmlFor="confirmPassword">Confirm Password</Form.Label>
                                       <Form.Control name='confirmPassword' onChange={handleChange} type="password" id="confirmPassword" placeholder="Confirm Password" />
                                    </Form.Group>
                                 </Row>
                                 <Form.Group className="col-sm-7 form-group">
                                    <Form.Label>User Group</Form.Label>
                                    <select name='userGroup' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                       <option value={''}>Select USer Group</option>
                                       {roles.map((each) => (
                                          <option value={each.name}>{each.name}</option>
                                       ))}
                                       {/* <option value={'DEC'}>DEC</option>
                                       <option value={'USAID'}>USAID</option>
                                       <option value={'Data.Fi'}>Data.Fi</option>
                                       <option value={'Guest User'}>Guest User</option>
                                       <option value={'Super Admin'}>Super Admin</option> */}
                                    </select>
                                 </Form.Group>
                                 <Form.Group className="col-sm-7 form-group">
                                    <Form.Label>Organisation</Form.Label>
                                    <select name='organization' onChange={handleChange} className="selectpicker form-control" data-style="py-0">
                                       <option value={''}>Select Organisation</option>
                                       {organisations.map((each) => (
                                          <option value={each.name}>{each.name}</option>
                                       ))}
                                       {/* <option value={'USAID'}>USAID</option>
                                       <option value={'Data.Fi'}>Data.Fi</option>
                                       <option value={'Guest User'}>Guest User</option>
                                       <option value={'Super Admin'}>Super Admin</option> */}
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
                                 Add New User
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

export default UserAdd;