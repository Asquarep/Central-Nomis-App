import React, { useEffect, useState } from "react";
import { Row, Col, Form } from "react-bootstrap";
import Card from "../../../components/Card";
import {Box, Button, FormControl, MenuItem, Select, Typography} from '@mui/material'
import useCustomNavigate from "../../../utilities/useCustomNavigate";
import ArrowBackIosNewOutlinedIcon from "@mui/icons-material/ArrowBackIosNewOutlined";
import { token, url } from "../../../api";
import { apiHelper } from "../../../apiHelpers/apiHelper";
import { useLocation } from "react-router-dom";
import DualListBox from "react-dual-listbox";
import "react-dual-listbox/lib/react-dual-listbox.css";
import { toast } from "react-toastify";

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
  const { pathname, state } = location;
  const [showPassword, setShowPassword] = useState(false);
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
    roles : [],
    permissions : [],
    currentOrganisationUnitName : "",
    currentOrganisationUnitId : "",
    cboProjectIds: []
   }
);

  const classes = {};
  const [organisations, setOrganisations] = useState([]);
  const [cboProjects, setCboProjects] = useState([]);
  const [organisationsState, setOrganisationsState] = useState([]);
  const [cboProjectsState, setCboProjectsState] = useState([]);
  const [roles, setRoles] = useState([]);
  const [roleState, setRoleState] = useState([]);
  const [disabled, setDisabled] = useState(false)
  const [isViewPage, setIsViewPage] = useState(false)
  const [isUpdatePage, setIsUpdatePage] = useState(false)
  const [showConfirmPassword, setShowConfirmPassword] = useState(false);

  const handleChange = (e) => {
    setUserData({ ...userData, [e.target.name]: e.target.value })
  }


  const handlePhoneChange = (e) => {
    const { name, value } = e.target;
    setUserData({ ...userData, [name]: value });

    if (name === "phoneNumber") {
      if (!/^\d{11}$/.test(value)) {
        setErrors({
          ...errors,
          phoneNumber: "Phone number must be exactly 11 digits.",
        });
      } else {
        setErrors({ ...errors, phoneNumber: "" });
      }
    }
  };


const handlePasswordChange = (e) => {
  const { name, value } = e.target;
  setUserData({ ...userData, [name]: value });

  const passwordRegex =
    /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d)(?=.*[!@#$%^&*()_+\-=\[\]{};':"\\|,.<>/?]).{8,16}$/;
  if (!passwordRegex.test(value)) {
    setErrors({
      ...errors,
      password:
        "Password must be 8-16 characters and include uppercase, lowercase, number, and special character.",
    });
  } else {
    setErrors({ ...errors, password: "" });
  }

  // Check confirm password
  if (userData.confirmPassword && value !== userData.confirmPassword) {
    setErrors({ ...errors, confirmPassword: "Passwords do not match." });
  } else if (userData.confirmPassword && value === userData.confirmPassword) {
    setErrors({ ...errors, confirmPassword: "" });
  }
};

  const checkPasswordStrength = (password) => {
    let strength = 0;
    if (password.match(/[a-z]+/)) strength += 1;
    if (password.match(/[A-Z]+/)) strength += 1;
    if (password.match(/[0-9]+/)) strength += 1;
    if (password.match(/[$@#&!]+/)) strength += 1;

    switch (strength) {
      case 0:
        return "Very Weak";
      case 1:
        return "Weak";
      case 2:
        return "Fair";
      case 3:
        return "Good";
      case 4:
        return "Strong";
      default:
        return "Very Weak";
    }
  };


  const handleConfirmPasswordChange = (e) => {
    const { name, value } = e.target;
    setUserData({ ...userData, [name]: value });

    if (value !== userData.password) {
      setErrors({ ...errors, confirmPassword: "Passwords do not match." });
    } else {
      setErrors({ ...errors, confirmPassword: "" });
    }
  };


  const customNavigate = useCustomNavigate();

  const handleChangeRoles = (e) => {
    const value = e.target.value
    setRoleState(typeof value === 'string' ? value.split(',') : value)
  }

  const handleChangeOrgUnits = (e) => {
    const value = e.target.value
    setOrganisationsState(typeof value === 'string' ? value.split(',') : value)
  }
  const handleChangeCboProjects = (e) => {
    // const value = e.target.value
    // setCboProjectsState(typeof value === 'string' ? value.split(',') : value)
    setCboProjectsState(e)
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
  const getCboProjects = () => {
    apiHelper.getResource(`${url}cbo-projects/page-query?page=0&size=10000`)
      .then((response) => {
        // setCboProjects(response.content)
        setCboProjects(Object.entries(response.content).map(([key, value]) => ({
            label: value.description,
            value: value.id,
          })))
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
    setCboProjectsState(state?.cboProjectIds || [])
  }
  useEffect(() => {
    getOrgs()
    getRoles()
    getCboProjects()
    if (pathname === '/system-configuration/editUser') {
      setCurrentState()
      setIsUpdatePage(true);
    }else if (pathname === '/system-configuration/viewUser') {
      setCurrentState()
      setDisabled(true)
      setIsViewPage(true)
    }
  }, [])

  const [errors, setErrors] = useState([]);
  const validate = () => {
    let temp = { ...errors };
    temp.firstName = userData.firstName ? "" : "First name field required";
    temp.lastName = userData.lastName ? "" : "Last name field required";
    temp.phoneNumber = userData.phoneNumber
      ? ""
      : "Phone number field required";
    temp.email = userData.email ? "" : "Email field required";
    if (!isUpdatePage){
      temp.confirmPassword = userData.confirmPassword
      ? ""
      : "Confirm password field required";}
    temp.roles = roleState.length === 0 ? "Select at least one user role"
      : "";
    setErrors({
      ...temp,
    });
    return Object.values(temp).every((x) => x == "");
  };

  const handleSubmit = () => {
    const data = { ...userData, roles: roleState, cboProjectIds: cboProjectsState }

    if (validate()) {
      if (isUpdatePage) {
        apiHelper.putResource(`${url}users/${state.userUuid}`, data, {}
        ).then((response) => {
            toast.success(response.message || "User Updated Successfully")
            goBack()
          }).catch((error) => {
            console.log(error);
          })
      } else {
        apiHelper.postResource(`${url}users/register`, data, {}
         ).then((response) => {
            toast.success(response.message || "User Created Successfully")
            goBack()
          }).catch((error) => {
            console.log(error);
          })
      }
    }
  }

  const handleKeyPress = (e) => {
    const charCode = e.which ? e.which : e.keyCode;
    if (charCode > 31 && (charCode < 48 || charCode > 57)) {
      e.preventDefault();
    }
  };

  const goBack = () => {
    doNavigate("../system-configuration/userList")
  }

  return (
    <>
      <div>
        <Row style={{ color: "black" }}>
          <Col xl="12" lg="12">
            <Card>
              <Card.Header className="d-flex justify-content-between">
                <div className="header-title">
                  {isUpdatePage && (
                    <h4 className="card-title">Edit User Details</h4>
                  )}
                  {isViewPage && (
                    <h4 className="card-title">View User Details</h4>
                  )}
                  {!isUpdatePage && !isViewPage && (
                    <h4 className="card-title">Add New User</h4>
                  )}
                  {!isViewPage && (
                    <p style={{ fontSize: "12", marginTop: "20px" }}>
                      Enter user details below
                    </p>
                  )}
                </div>
                <Box
                  onClick={() => goBack()}
                  sx={{
                    boxShadow: "none",
                    display: "flex",
                    justifyContent: "flex-start",
                    marginX: "10px",
                    cursor: "pointer",
                  }}
                >
                  <ArrowBackIosNewOutlinedIcon />
                  <Typography fontWeight={600}>Back</Typography>
                </Box>
              </Card.Header>
              <Card.Body>
                <div className="new-user-info">
                  <form>
                    <div className="row">
                      <Form.Group className="col-md-4 form-group">
                        <Form.Label htmlFor="firstName">
                          First Name:{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <Form.Control
                          disabled={disabled}
                          value={userData?.firstName}
                          name="firstName"
                          onChange={handleChange}
                          type="text"
                          id="firstName"
                          placeholder="Enter First Name"
                        />
                        {errors?.firstName !== "" ? (
                          <span
                            className={`${classes.error}`}
                            style={{ color: "#DC143C", fontSize: "13px" }}
                          >
                            {errors?.firstName}
                          </span>
                        ) : (
                          ""
                        )}
                      </Form.Group>
                      <Form.Group className="col-md-4 form-group">
                        <Form.Label htmlFor="lastName">
                          Last Name:{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <Form.Control
                          disabled={disabled}
                          value={userData?.lastName}
                          name="lastName"
                          onChange={handleChange}
                          type="text"
                          id="lastName"
                          placeholder="Last Name"
                        />
                        {errors?.lastName !== "" ? (
                          <span
                            className={`${classes.error}`}
                            style={{ color: "#DC143C", fontSize: "13px" }}
                          >
                            {errors?.lastName}
                          </span>
                        ) : (
                          ""
                        )}
                      </Form.Group>
                      <Form.Group className="col-md-4 form-group">
                        <Form.Label htmlFor="username">Username</Form.Label>
                        <Form.Control
                          disabled={disabled}
                          value={userData.username}
                          name="username"
                          onChange={handleChange}
                          type="text"
                          id="username"
                          placeholder="username"
                        />
                      </Form.Group>
                      <Form.Group className="col-md-4 form-group">
                        <Form.Label htmlFor="phoneNumber">
                          Phone Number{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <Form.Control
                          disabled={disabled}
                          value={userData?.phoneNumber}
                          name="phoneNumber"
                          onChange={handlePhoneChange}
                          onBlur={handlePhoneChange}
                          type="text"
                          id="phoneNumber"
                          placeholder="Phone Number"
                          pattern="\d{11}"
                          onKeyDown={handleKeyPress}
                        />
                        {errors?.phoneNumber !== "" ? (
                          <span
                            className={`${classes.error}`}
                            style={{ color: "#DC143C", fontSize: "13px" }}
                          >
                            {errors?.phoneNumber}
                          </span>
                        ) : (
                          ""
                        )}
                      </Form.Group>
                      <Form.Group className="col-md-4  form-group">
                        <Form.Label htmlFor="email">
                          Email:{" "}
                          <span
                            style={{ fontWeight: "bold", color: "#DC143C" }}
                          >
                            *
                          </span>
                        </Form.Label>
                        <Form.Control
                          disabled={disabled}
                          value={userData?.email}
                          name="email"
                          onChange={handleChange}
                          type="email"
                          id="email"
                          placeholder="Email"
                        />
                        {errors?.email !== "" ? (
                          <span
                            className={`${classes.error}`}
                            style={{ color: "#DC143C", fontSize: "13px" }}
                          >
                            {errors?.email}
                          </span>
                        ) : (
                          ""
                        )}
                      </Form.Group>
                      {!isViewPage && (
                        <Row
                          className="col-md-12 row new-user-info"
                          style={{
                            marginLeft: "0px",
                            paddingLeft: "0px",
                            paddingRight: "0px",
                            marginRight: "0px",
                          }}
                        >
                          <Form.Group className="col-md-4 form-group">
                            <Form.Label htmlFor="password">
                              Password{" "}
                              <span
                                style={{ fontWeight: "bold", color: "#DC143C" }}
                              >
                                *
                              </span>
                            </Form.Label>
                            <div className="input-group">
                              <Form.Control
                                disabled={disabled}
                                value={userData.password}
                                name="password"
                                onChange={handlePasswordChange}
                                type={showPassword ? "text" : "password"}
                                id="password"
                                placeholder="Password"
                                minLength="8"
                                maxLength="16"
                                required
                              />
                              <button
                                className="btn btn-outline-secondary"
                                type="button"
                                onClick={() => setShowPassword(!showPassword)}
                              >
                                {showPassword ? "Hide" : "Show"}
                              </button>
                            </div>
                            {errors?.password && (
                              <span
                                className={`${classes.error}`}
                                style={{ color: "#DC143C", fontSize: "13px" }}
                              >
                                {errors.password}
                              </span>
                            )}
                            {userData.password && (
                              <div>
                                Password Strength:{" "}
                                {checkPasswordStrength(userData.password)}
                              </div>
                            )}
                          </Form.Group>

                          <Form.Group className="col-md-4 form-group">
                            <Form.Label htmlFor="confirmPassword">
                              Confirm Password{" "}
                              <span
                                style={{ fontWeight: "bold", color: "#DC143C" }}
                              >
                                *
                              </span>
                            </Form.Label>
                            <div className="input-group">
                              <Form.Control
                                disabled={disabled}
                                value={userData?.confirmPassword}
                                name="confirmPassword"
                                onChange={handleConfirmPasswordChange}
                                type={showConfirmPassword ? "text" : "password"}
                                id="confirmPassword"
                                placeholder="Confirm Password"
                                required
                              />
                              <button
                                className="btn btn-outline-secondary"
                                type="button"
                                onClick={() =>
                                  setShowConfirmPassword(!showConfirmPassword)
                                }
                              >
                                {showConfirmPassword ? "Hide" : "Show"}
                              </button>
                            </div>
                            {errors?.confirmPassword && (
                              <span
                                className={`${classes.error}`}
                                style={{ color: "#DC143C", fontSize: "13px" }}
                              >
                                {errors.confirmPassword}
                              </span>
                            )}
                          </Form.Group>
                        </Row>
                      )}
                      <Form.Group className="col-sm-7 form-group">
                        <FormControl sx={{ m: 0, width: "100%" }}>
                          <Form.Label>User Groups</Form.Label>
                          <Select
                            labelId="demo-multiple-name-label"
                            id="roles"
                            name="roles"
                            multiple
                            value={roleState || []}
                            onChange={handleChangeRoles}
                            MenuProps={MenuProps}
                            placeholder="Select Roles"
                            sx={{ height: "40px" }}
                            disabled={disabled}
                          >
                            {roles.map((each) => (
                              <MenuItem key={each.name} value={each.code}>
                                {each.name}
                              </MenuItem>
                            ))}
                          </Select>
                          {errors?.roles !== "" ? (
                            <span
                              className={`${classes.error}`}
                              style={{ color: "#DC143C", fontSize: "13px" }}
                            >
                              {errors?.roles}
                            </span>
                          ) : (
                            ""
                          )}
                        </FormControl>
                      </Form.Group>

                      <Form.Group className="col-sm-12 form-group">
                        <FormControl sx={{ m: 0, width: "100%" }}>
                          <Form.Label>CBO Projects</Form.Label>
                          <DualListBox
                            canFilter
                            options={cboProjects}
                            onChange={handleChangeCboProjects}
                            selected={cboProjectsState}
                            style={{
                              border: "solid 1px #014d88",
                              borderRadius: "5px",
                            }}
                          />
                        </FormControl>
                      </Form.Group>
                    </div>

                    <br />
                    <br />
                    <br />

                    <Button
                      //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                      startIcon={null}
                      sx={{
                        bgcolor: "#fff",
                        color: "#0B795F",
                        marginX: "20px",
                        border: "2px solid #0B795F",
                      }}
                      onClick={() => goBack()}
                    >
                      Cancel
                    </Button>
                    {!isViewPage && (
                      <Button
                        //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                        startIcon={null}
                        sx={{
                          bgcolor: "#0B795F",
                          color: "#fff",
                          marginX: "20px",
                        }}
                        onClick={handleSubmit}
                        disabled={disabled}
                      >
                        {isUpdatePage ? "Update User" : "Add New User"}
                      </Button>
                    )}
                  </form>
                </div>
              </Card.Body>
            </Card>
          </Col>
        </Row>
      </div>
    </>
  );
}

export default UserAdd;
