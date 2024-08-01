import React, { useState, useContext, memo, Fragment } from "react";
import { Link, useLocation, useNavigate } from "react-router-dom";
import {
  Accordion,
  useAccordionButton,
  AccordionContext,
} from "react-bootstrap";
import { GoDatabase } from "react-icons/go";
import { HiOutlineChartBar } from "react-icons/hi";
import { BsPeople } from "react-icons/bs";
import { GiSettingsKnobs } from "react-icons/gi";
import { MdExpandMore, MdOutlineExpandLess } from "react-icons/md";
import { Collapse } from "@mui/material";
import useCustomNavigate from "../../../../utilities/useCustomNavigate";

function CustomToggle({ children, eventKey, onClick }) {
  const { activeEventKey } = useContext(AccordionContext);

  const decoratedOnClick = useAccordionButton(eventKey, (active) =>
    onClick({ state: !active, eventKey: eventKey })
  );

  const isCurrentEventKey = activeEventKey === eventKey;

  return (
    <Link
      to="#"
      aria-expanded={isCurrentEventKey ? "true" : "false"}
      className="nav-link"
      role="button"
      onClick={(e) => {
        decoratedOnClick(isCurrentEventKey);
      }}
      style={{ backgroundColor: "#0C795E", color: "#fff" }}
    >
      {children}
    </Link>
  );
}

const VerticalNav = memo((props) => {
  const [activeMenu, setActiveMenu] = useState(false);
  const [active, setActive] = useState("");
  const [userMgtOpen, setUserMgtOpen] = useState(false);
  const toggleUserMgtOpen = () => {
    setUserMgtOpen(!userMgtOpen);
  };
  const customNavigate = useCustomNavigate();

  const doNavigate = (link, state) => {
    // NavigateHelper.useCustomNavigate(link, state)
    // console.log("navigator", navigator)
    customNavigate(link);
  };

  //location
  let location = useLocation();
  const navigate = useNavigate();
  return (
    <Fragment>
      <Accordion
        as="ul"
        className="navbar-nav iq-main-menu"
        style={{ color: "#fff" }}
      >
        <li
          className={`${
            location.pathname === "/dashboard" ? "active" : ""
          } nav-item `}
          style={{ color: "#fff" }}
        >
          <a
            className={`${
              location.pathname === "/dashboard" ? "active" : ""
            } nav-link `}
            aria-current="page"
            // href="/dashboard"
            onClick={() => {
              navigate("/dashboard");
            }}
            style={{ backgroundColor: "#0C795E", color: "#fff" }}
          >
            <i className="icon">
              <svg
                width="20"
                viewBox="0 0 24 24"
                fill="none"
                xmlns="http://www.w3.org/2000/svg"
              >
                <path
                  opacity="0.4"
                  d="M16.0756 2H19.4616C20.8639 2 22.0001 3.14585 22.0001 4.55996V7.97452C22.0001 9.38864 20.8639 10.5345 19.4616 10.5345H16.0756C14.6734 10.5345 13.5371 9.38864 13.5371 7.97452V4.55996C13.5371 3.14585 14.6734 2 16.0756 2Z"
                  fill="currentColor"
                ></path>
                <path
                  fillRule="evenodd"
                  clipRule="evenodd"
                  d="M4.53852 2H7.92449C9.32676 2 10.463 3.14585 10.463 4.55996V7.97452C10.463 9.38864 9.32676 10.5345 7.92449 10.5345H4.53852C3.13626 10.5345 2 9.38864 2 7.97452V4.55996C2 3.14585 3.13626 2 4.53852 2ZM4.53852 13.4655H7.92449C9.32676 13.4655 10.463 14.6114 10.463 16.0255V19.44C10.463 20.8532 9.32676 22 7.92449 22H4.53852C3.13626 22 2 20.8532 2 19.44V16.0255C2 14.6114 3.13626 13.4655 4.53852 13.4655ZM19.4615 13.4655H16.0755C14.6732 13.4655 13.537 14.6114 13.537 16.0255V19.44C13.537 20.8532 14.6732 22 16.0755 22H19.4615C20.8637 22 22 20.8532 22 19.44V16.0255C22 14.6114 20.8637 13.4655 19.4615 13.4655Z"
                  fill="currentColor"
                ></path>
              </svg>
            </i>
            <span className="item-name">Dashboard</span>
          </a>
        </li>

        {/* <Accordion.Item
            as="li"
            eventKey="sidebar-form"
            bsPrefix={`nav-item ${active === "form" ? "active" : ""} `}
            onClick={() => setActive("form")}
          >
            <CustomToggle
              eventKey="sidebar-form"
              active={activeMenu === "sidebar-form" ? true : false}
              onClick={(activeKey) => setActiveMenu(activeKey)}
              style={{ color: "#fff" }}
            >
              <i className="icon" style={{ color: "#fff" }}>
                <svg
                  width="20"
                  viewBox="0 0 24 24"
                  fill="none"
                  xmlns="http://www.w3.org/2000/svg"
                >
                  <path
                    opacity="0.4"
                    d="M16.191 2H7.81C4.77 2 3 3.78 3 6.83V17.16C3 20.26 4.77 22 7.81 22H16.191C19.28 22 21 20.26 21 17.16V6.83C21 3.78 19.28 2 16.191 2Z"
                    fill="currentColor"
                  ></path>
                  <path
                    fillRule="evenodd"
                    clipRule="evenodd"
                    d="M8.07996 6.6499V6.6599C7.64896 6.6599 7.29996 7.0099 7.29996 7.4399C7.29996 7.8699 7.64896 8.2199 8.07996 8.2199H11.069C11.5 8.2199 11.85 7.8699 11.85 7.4289C11.85 6.9999 11.5 6.6499 11.069 6.6499H8.07996ZM15.92 12.7399H8.07996C7.64896 12.7399 7.29996 12.3899 7.29996 11.9599C7.29996 11.5299 7.64896 11.1789 8.07996 11.1789H15.92C16.35 11.1789 16.7 11.5299 16.7 11.9599C16.7 12.3899 16.35 12.7399 15.92 12.7399ZM15.92 17.3099H8.07996C7.77996 17.3499 7.48996 17.1999 7.32996 16.9499C7.16996 16.6899 7.16996 16.3599 7.32996 16.1099C7.48996 15.8499 7.77996 15.7099 8.07996 15.7399H15.92C16.319 15.7799 16.62 16.1199 16.62 16.5299C16.62 16.9289 16.319 17.2699 15.92 17.3099Z"
                    fill="currentColor"
                  ></path>
                </svg>
              </i>
              <span className="item-name" style={{ color: "#fff" }}>
                Report
              </span>
              <i className="right-icon" style={{ color: "#fff" }}>
                <svg
                  xmlns="http://www.w3.org/2000/svg"
                  width="18"
                  fill="none"
                  viewBox="0 0 24 24"
                  stroke="currentColor"
                >
                  <path
                    strokeLinecap="round"
                    strokeLinejoin="round"
                    strokeWidth="2"
                    d="M9 5l7 7-7 7"
                  />
                </svg>
              </i>
            </CustomToggle>
            <Accordion.Collapse eventKey="sidebar-form">
              <ul className="sub-nav">
                <li className="nav-item">
                  <Link
                    className={`${
                      location.pathname === "/dashboard/form/form-element"
                        ? "active"
                        : ""
                    } nav-link`}
                    to="/dashboard/form/form-element"
                    style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  >
                    <i className="icon">
                      <svg
                        xmlns="http://www.w3.org/2000/svg"
                        width="10"
                        viewBox="0 0 24 24"
                        fill="currentColor"
                      >
                        <g>
                          <circle
                            cx="12"
                            cy="12"
                            r="8"
                            fill="currentColor"
                          ></circle>
                        </g>
                      </svg>
                    </i>
                    <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                      {" "}
                      E{" "}
                    </i>
                    <span className="item-name" style={{ color: "#fff" }}>
                      Elements
                    </span>
                  </Link>
                </li>
                <li className="nav-item">
                  <Link
                    className={`${
                      location.pathname === "/dashboard/form/form-wizard"
                        ? "active"
                        : ""
                    } nav-link`}
                    to="/dashboard/form/form-wizard"
                    style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  >
                    <i className="icon">
                      <svg
                        xmlns="http://www.w3.org/2000/svg"
                        width="10"
                        viewBox="0 0 24 24"
                        fill="currentColor"
                      >
                        <g>
                          <circle
                            cx="12"
                            cy="12"
                            r="8"
                            fill="currentColor"
                          ></circle>
                        </g>
                      </svg>
                    </i>
                    <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                      {" "}
                      W{" "}
                    </i>
                    <span className="item-name" style={{ color: "#fff" }}>
                      Wizard
                    </span>
                  </Link>
                </li>
                <li className="nav-item">
                  <Link
                    className={`${
                      location.pathname === "/dashboard/form/form-validation"
                        ? "active"
                        : ""
                    } nav-link`}
                    to="/dashboard/form/form-validation"
                    style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  >
                    <i className="icon">
                      <svg
                        xmlns="http://www.w3.org/2000/svg"
                        width="10"
                        viewBox="0 0 24 24"
                        fill="currentColor"
                      >
                        <g>
                          <circle
                            cx="12"
                            cy="12"
                            r="8"
                            fill="currentColor"
                          ></circle>
                        </g>
                      </svg>
                    </i>
                    <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                      {" "}
                      V{" "}
                    </i>
                    <span className="item-name" style={{ color: "#fff" }}>
                      Validation
                    </span>
                  </Link>
                </li>
              </ul>
            </Accordion.Collapse>
          </Accordion.Item> */}

        {/* <li className="nav-item">
            <Link
              className={`${location.pathname === "" ? "active" : ""} nav-link`}
              to="#"
              style={{ backgroundColor: "#0C795E", color: "#fff" }}
            >
              <i className="icon" style={{ color: "#fff" }}>
                <svg
                  width="20"
                  viewBox="0 0 24 24"
                  fill="none"
                  xmlns="http://www.w3.org/2000/svg"
                >
                  <path
                    opacity="0.4"
                    d="M16.191 2H7.81C4.77 2 3 3.78 3 6.83V17.16C3 20.26 4.77 22 7.81 22H16.191C19.28 22 21 20.26 21 17.16V6.83C21 3.78 19.28 2 16.191 2Z"
                    fill="currentColor"
                  ></path>
                  <path
                    fillRule="evenodd"
                    clipRule="evenodd"
                    d="M8.07996 6.6499V6.6599C7.64896 6.6599 7.29996 7.0099 7.29996 7.4399C7.29996 7.8699 7.64896 8.2199 8.07996 8.2199H11.069C11.5 8.2199 11.85 7.8699 11.85 7.4289C11.85 6.9999 11.5 6.6499 11.069 6.6499H8.07996ZM15.92 12.7399H8.07996C7.64896 12.7399 7.29996 12.3899 7.29996 11.9599C7.29996 11.5299 7.64896 11.1789 8.07996 11.1789H15.92C16.35 11.1789 16.7 11.5299 16.7 11.9599C16.7 12.3899 16.35 12.7399 15.92 12.7399ZM15.92 17.3099H8.07996C7.77996 17.3499 7.48996 17.1999 7.32996 16.9499C7.16996 16.6899 7.16996 16.3599 7.32996 16.1099C7.48996 15.8499 7.77996 15.7099 8.07996 15.7399H15.92C16.319 15.7799 16.62 16.1199 16.62 16.5299C16.62 16.9289 16.319 17.2699 15.92 17.3099Z"
                    fill="currentColor"
                  ></path>
                </svg>
              </i>
              <span className="item-name" style={{ color: "#fff" }}>
                Upload Status
              </span>
            </Link>
          </li> */}

        {/* <li className="nav-item">
            <Link
              className={`${
                location.pathname === "/dashboard/admin/admin" ? "active" : ""
              } nav-link`}
              to="#"
              style={{ backgroundColor: "#0C795E", color: "#fff" }}
            >
              <i className="icon">
              <BsPeople/>
              </i>
              <span className="item-name" style={{ color: "#fff" }}>
                Beneficiary Management
              </span>
            </Link>
          </li> */}
        <Accordion.Item
          as="li"
          className={`${activeMenu === "0" ? "active" : ""}`}
          eventKey="sidebar-beneficiary"
          bsPrefix={`nav-item ${active === "auth" ? "active" : ""} `}
          onClick={() => setActive("auth")}
        >
          <CustomToggle
            eventKey="sidebar-beneficiary"
            onClick={(activeKey) => setActiveMenu(activeKey)}
          >
            <i className="icon">
              <BsPeople />
            </i>
            <span className="item-name" style={{ color: "#fff" }}>
              Beneficiary Management
            </span>
            <i className="right-icon" style={{ color: "#fff" }}>
              <svg
                xmlns="http://www.w3.org/2000/svg"
                width="18"
                fill="none"
                viewBox="0 0 24 24"
                stroke="currentColor"
              >
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth="2"
                  d="M9 5l7 7-7 7"
                />
              </svg>
            </i>
          </CustomToggle>
          <Accordion.Collapse eventKey="sidebar-beneficiary">
            <ul className="sub-nav">
              <li className="nav-item">
                <div
                  className={`${
                    location.pathname === "/auth/sign-in" ? "active" : ""
                  } nav-link`}
                  style={{
                    backgroundColor: "#0c795e",
                    // backgroundColor: "#000000",
                    color: "#fff",
                    cursor: "pointer",
                  }}
                  onClick={() => doNavigate("/beneficiaries/households")}
                >
                  <span className="item-name" style={{ color: "#fff" }}>
                    Households
                  </span>
                </div>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/sign-up" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={() => doNavigate("/beneficiaries/beneficiary")}
                >
                  <span className="item-name" style={{ color: "#fff" }}>
                    Beneficiaries
                  </span>
                </Link>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/lock-screen" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={() => doNavigate("/beneficiaries/caregiverinfo")}
                >
                  <span className="item-name" style={{ color: "#fff" }}>
                    Caregiver Info
                  </span>
                </Link>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/recoverpw" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={() => doNavigate("/beneficiaries/enrollment")}
                >
                  <span className="item-name" style={{ color: "#fff" }}>
                    Enrollments
                  </span>
                </Link>
              </li>
            </ul>
          </Accordion.Collapse>
        </Accordion.Item>
        <Accordion.Item
          as="li"
          className={`${activeMenu === "0" ? "active" : ""}`}
          eventKey="sidebar-data"
          bsPrefix={`nav-item ${active === "auth" ? "active" : ""} `}
          onClick={() => setActive("auth")}
        >
          <CustomToggle
            eventKey="sidebar-data"
            onClick={(activeKey) => setActiveMenu(activeKey)}
          >
            <i className="icon">
              <GoDatabase />
            </i>
            <span className="item-name" style={{ color: "#fff" }}>
              Data Management
            </span>
            <i className="right-icon" style={{ color: "#fff" }}>
              <svg
                xmlns="http://www.w3.org/2000/svg"
                width="18"
                fill="none"
                viewBox="0 0 24 24"
                stroke="currentColor"
              >
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth="2"
                  d="M9 5l7 7-7 7"
                />
              </svg>
            </i>
          </CustomToggle>
          <Accordion.Collapse eventKey="sidebar-data">
            <ul className="sub-nav">
              <li className="nav-item">
                <div
                  className={`${
                    location.pathname === "/auth/sign-in" ? "active" : ""
                  } nav-link`}
                  style={{
                    backgroundColor: "#0c795e",
                    // backgroundColor: "#000000",
                    color: "#fff",
                    cursor: "pointer",
                  }}
                  onClick={() => doNavigate("/data/uploadstatus")}
                >
                  <span className="item-name" style={{ color: "#fff" }}>
                    Uplaod Status Tracker
                  </span>
                </div>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/sign-up" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={() => doNavigate("/data/uploaddata")}
                >
                  <span className="item-name" style={{ color: "#fff" }}>
                    Upload Data
                  </span>
                </Link>
              </li>
            </ul>
          </Accordion.Collapse>
        </Accordion.Item>
        <Accordion.Item
          as="li"
          className={`${activeMenu === "0" ? "active" : ""}`}
          eventKey="sidebar-report"
          bsPrefix={`nav-item ${active === "auth" ? "active" : ""} `}
          // onClick={() => setActive("auth")}
          onClick={() => doNavigate("/reports/report")}
        >
          <CustomToggle
            eventKey="sidebar-report"
            onClick={(activeKey) => setActiveMenu(activeKey)}
          >
            <i className="icon">
              <HiOutlineChartBar />
              </i>
            <span className="item-name" style={{ color: "#fff" }}>
              Reports & Analytics
            </span>
          </CustomToggle>
        </Accordion.Item>
        <Accordion.Item
          as="li"
          className={`${activeMenu === "0" ? "active" : ""}`}
          eventKey="sidebar-auth"
          bsPrefix={`nav-item ${active === "auth" ? "active" : ""} `}
          onClick={() => setActive("auth")}
        >
          <CustomToggle
            eventKey="sidebar-auth"
            onClick={(activeKey) => setActiveMenu(activeKey)}
          >
            <i className="icon" style={{ color: "#fff" }}>
              {/* <svg
                  width="20"
                  viewBox="0 0 24 24"
                  fill="none"
                  xmlns="http://www.w3.org/2000/svg"
                >
                  <path
                    opacity="0.4"
                    d="M12.0865 22C11.9627 22 11.8388 21.9716 11.7271 21.9137L8.12599 20.0496C7.10415 19.5201 6.30481 18.9259 5.68063 18.2336C4.31449 16.7195 3.5544 14.776 3.54232 12.7599L3.50004 6.12426C3.495 5.35842 3.98931 4.67103 4.72826 4.41215L11.3405 2.10679C11.7331 1.96656 12.1711 1.9646 12.5707 2.09992L19.2081 4.32684C19.9511 4.57493 20.4535 5.25742 20.4575 6.02228L20.4998 12.6628C20.5129 14.676 19.779 16.6274 18.434 18.1581C17.8168 18.8602 17.0245 19.4632 16.0128 20.0025L12.4439 21.9088C12.3331 21.9686 12.2103 21.999 12.0865 22Z"
                    fill="currentColor"
                  ></path>
                  <path
                    d="M11.3194 14.3209C11.1261 14.3219 10.9328 14.2523 10.7838 14.1091L8.86695 12.2656C8.57097 11.9793 8.56795 11.5145 8.86091 11.2262C9.15387 10.9369 9.63207 10.934 9.92906 11.2193L11.3083 12.5451L14.6758 9.22479C14.9698 8.93552 15.448 8.93258 15.744 9.21793C16.041 9.50426 16.044 9.97004 15.751 10.2574L11.8519 14.1022C11.7049 14.2474 11.5127 14.3199 11.3194 14.3209Z"
                    fill="currentColor"
                  ></path>
                </svg> */}
              <GiSettingsKnobs style={{ transform: "rotate(90deg)" }} />
            </i>
            <span className="item-name" style={{ color: "#fff" }}>
              System Configurations
            </span>
            <i className="right-icon" style={{ color: "#fff" }}>
              <svg
                xmlns="http://www.w3.org/2000/svg"
                width="18"
                fill="none"
                viewBox="0 0 24 24"
                stroke="currentColor"
              >
                <path
                  strokeLinecap="round"
                  strokeLinejoin="round"
                  strokeWidth="2"
                  d="M9 5l7 7-7 7"
                />
              </svg>
            </i>
          </CustomToggle>
          <Accordion.Collapse eventKey="sidebar-auth">
            <ul className="sub-nav">
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/sign-up" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={(e) =>
                    navigate("../system-configuration/menu-managements")
                  }
                >
                  <i className="icon" style={{ color: "#fff" }}>
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      width="10"
                      viewBox="0 0 24 24"
                      fill="currentColor"
                    >
                      <g>
                        <circle
                          cx="12"
                          cy="12"
                          r="8"
                          fill="currentColor"
                        ></circle>
                      </g>
                    </svg>
                  </i>
                  <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                    {" "}
                    M{" "}
                  </i>
                  <span className="item-name" style={{ color: "#fff" }}>
                      Menu Management
                  </span>
                </Link>
              </li>
              <li className="nav-item">
                {/* <Link
                    className={`${
                      location.pathname === "/auth/sign-in" ? "active" : ""
                    } nav-link`}
                    to="#"
                    style={{ backgroundColor: "#0C795E", color: "#fff" }}
                    onClick={toggleUserMgtOpen}
                  > */}
                <div
                  className={`${
                    location.pathname === "/auth/sign-in" ? "active" : ""
                  } nav-link`}
                  style={{
                    backgroundColor: "#0c795e",
                    // backgroundColor: "#000000",
                    color: "#fff",
                    cursor: "pointer",
                  }}
                  onClick={toggleUserMgtOpen}
                >
                  <i className="icon">
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      width="10"
                      viewBox="0 0 24 24"
                      fill="currentColor"
                    >
                      <g>
                        <circle
                          cx="12"
                          cy="12"
                          r="8"
                          fill="currentColor"
                        ></circle>
                      </g>
                    </svg>
                  </i>
                  <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                    {" "}
                    L{" "}
                  </i>
                  <span className="item-name" style={{ color: "#fff" }}>
                    User Management
                  </span>
                  {userMgtOpen ? <MdOutlineExpandLess /> : <MdExpandMore />}
                  {/* </Link> */}
                </div>
                <Collapse
                  style={{ color: "#fff", marginLeft: "20px" }}
                  in={userMgtOpen}
                  timeout={"auto"}
                  unmountOnExit
                >
                  <ul>
                    <li
                      style={{ cursor: "pointer" }}
                      onClick={(e) =>
                        doNavigate("../system-configuration/userList", null)
                      }
                    >
                      List Of Users
                    </li>
                    <li
                      style={{ cursor: "pointer" }}
                      onClick={(e) =>
                        navigate("../system-configuration/createUser")
                      }
                    >
                      Create User
                    </li>
                    <li
                      style={{ cursor: "pointer" }}
                      onClick={(e) =>
                        navigate("../system-configuration/userGroups")
                      }
                    >
                      User Groups
                    </li>
                  </ul>
                </Collapse>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/sign-up" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={(e) =>
                    navigate("../system-configuration/organisations")
                  }
                >
                  <i className="icon" style={{ color: "#fff" }}>
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      width="10"
                      viewBox="0 0 24 24"
                      fill="currentColor"
                    >
                      <g>
                        <circle
                          cx="12"
                          cy="12"
                          r="8"
                          fill="currentColor"
                        ></circle>
                      </g>
                    </svg>
                  </i>
                  <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                    {" "}
                    R{" "}
                  </i>
                  <span className="item-name" style={{ color: "#fff" }}>
                    Organizations
                  </span>
                </Link>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/sign-up" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={(e) =>
                    navigate("../system-configuration/cbo-projects")
                  }
                >
                  <i className="icon" style={{ color: "#fff" }}>
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      width="10"
                      viewBox="0 0 24 24"
                      fill="currentColor"
                    >
                      <g>
                        <circle
                          cx="12"
                          cy="12"
                          r="8"
                          fill="currentColor"
                        ></circle>
                      </g>
                    </svg>
                  </i>
                  <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                    {" "}
                    C{" "}
                  </i>
                  <span className="item-name" style={{ color: "#fff" }}>
                    CBO Projects
                  </span>
                </Link>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/lock-screen" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={() => doNavigate('../system-configuration/setting')}
                >
                  <i className="icon" style={{ color: "#fff" }}>
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      width="10"
                      viewBox="0 0 24 24"
                      fill="currentColor"
                    >
                      <g>
                        <circle
                          cx="12"
                          cy="12"
                          r="8"
                          fill="currentColor"
                        ></circle>
                      </g>
                    </svg>
                  </i>
                  <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                    {" "}
                    L{" "}
                  </i>
                  <span className="item-name" style={{ color: "#fff" }}>
                    Settings
                  </span>
                </Link>
              </li>
              <li className="nav-item">
                <Link
                  className={`${
                    location.pathname === "/auth/recoverpw" ? "active" : ""
                  } nav-link`}
                  to="#"
                  style={{ backgroundColor: "#0C795E", color: "#fff" }}
                  onClick={() => doNavigate('../system-configuration/account')}
                >
                  <i className="icon" style={{ color: "#fff" }}>
                    <svg
                      xmlns="http://www.w3.org/2000/svg"
                      width="10"
                      viewBox="0 0 24 24"
                      fill="currentColor"
                    >
                      <g>
                        <circle
                          cx="12"
                          cy="12"
                          r="8"
                          fill="currentColor"
                        ></circle>
                      </g>
                    </svg>
                  </i>
                  <i className="sidenav-mini-icon" style={{ color: "#fff" }}>
                    {" "}
                    R{" "}
                  </i>
                  <span className="item-name" style={{ color: "#fff" }}>
                    Account Activity
                  </span>
                </Link>
              </li>
            </ul>
          </Accordion.Collapse>
        </Accordion.Item>
      </Accordion>
    </Fragment>
  );
});

export default VerticalNav;
