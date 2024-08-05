import React, { useState, useContext, memo, Fragment, useEffect } from "react";
import { Link, useLocation, useNavigate } from "react-router-dom";
import { Accordion, useAccordionButton, AccordionContext } from "react-bootstrap";
import { MdExpandMore, MdOutlineExpandLess } from "react-icons/md";
import { Collapse, Icon } from "@mui/material";
import useCustomNavigate from "../../../../utilities/useCustomNavigate";
import { toSnakeCase } from "../../../../utilities/CustomMethods";
import 'bootstrap-icons/font/bootstrap-icons.css';
import { apiHelper } from "../../../../apiHelpers/apiHelper";
import { RichTreeView as TreeView } from '@mui/x-tree-view/RichTreeView';
import ExpandMoreIcon from '@mui/icons-material/ExpandMore';
import ChevronRightIcon from '@mui/icons-material/ChevronRight';
import { url } from "../../../../api";
import clsx from 'clsx';
import { animated, useSpring } from '@react-spring/web';
import { styled, alpha } from '@mui/material/styles';
import Typography from '@mui/material/Typography';
import { treeItemClasses } from '@mui/x-tree-view/TreeItem';
import { unstable_useTreeItem2 as useTreeItem2 } from '@mui/x-tree-view/useTreeItem2';
import { TreeItem2Content, TreeItem2IconContainer, TreeItem2Label, TreeItem2Root } from '@mui/x-tree-view/TreeItem2';
import { TreeItem2Icon } from '@mui/x-tree-view/TreeItem2Icon';
import { TreeItem2Provider } from '@mui/x-tree-view/TreeItem2Provider';


const StyledTreeItemRoot = styled(TreeItem2Root)(({ theme }) => ({
  color:
    theme.palette.mode === 'light'
      ? theme.palette.grey[800]
      : theme.palette.grey[400],
  position: 'relative',
  [`& .${treeItemClasses.groupTransition}`]: {
    marginLeft: theme.spacing(3.5),
  },
}));

const CustomTreeItemContent = styled(TreeItem2Content)(({ theme }) => ({
  flexDirection: 'row-reverse',
  borderRadius: theme.spacing(0.7),
  marginBottom: theme.spacing(0.5),
  marginTop: theme.spacing(0.5),
  padding: theme.spacing(0.5),
  paddingRight: theme.spacing(1),
  fontWeight: 500,
  [`&.Mui-expanded `]: {
    '&:not(.Mui-focused, .Mui-selected, .Mui-selected.Mui-focused) .labelIcon': {
      color:
        theme.palette.mode === 'light'
          ? theme.palette.primary.main
          : theme.palette.primary.dark,
    },
    '&::before': {
      content: '""',
      display: 'block',
      position: 'absolute',
      left: '16px',
      top: '44px',
      height: 'calc(100% - 48px)',
      width: '1.5px',
      backgroundColor:
        theme.palette.mode === 'light'
          ? theme.palette.grey[300]
          : theme.palette.grey[700],
    },
  },
  '&:hover': {
    backgroundColor: alpha(theme.palette.primary.main, 0.1),
    color: theme.palette.mode === 'light' ? theme.palette.primary.main : 'white',
  },
  [`&.Mui-focused, &.Mui-selected, &.Mui-selected.Mui-focused`]: {
    backgroundColor:
      theme.palette.mode === 'light'
        ? theme.palette.primary.main
        : theme.palette.primary.dark,
    color: theme.palette.primary.contrastText,
  },
}));

const AnimatedCollapse = animated(Collapse);

function TransitionComponent(props) {
  const style = useSpring({
    to: {
      opacity: props.in ? 1 : 0,
      transform: `translate3d(0,${props.in ? 0 : 20}px,0)`,
    },
  });

  return <AnimatedCollapse style={style} {...props} />;
}

const StyledTreeItemLabelText = styled(Typography)({
  textTransform: 'capitalize',
  fontWeight: 500,
  color: "white", 
  marginLeft: "7px"
});

function CustomLabel({ icon: Icon, url, expandable, children, ...other }) {
  const customNavigate = useCustomNavigate();

  const doNavigate = (link, state) => {
    if (link !== null && link !== undefined && link !== ""){
      customNavigate(link);
    }
  };
  return (
    <TreeItem2Label 
    onClick={(e) =>
        doNavigate(`${url}`, null)}
      {...other}
      sx={{
        display: 'flex',
        alignItems: 'center',
        justifyContent: "flex-start"
      }}
    >
      {Icon}
      <StyledTreeItemLabelText variant="body2">{children}</StyledTreeItemLabelText>
    </TreeItem2Label>
  );
}

const isExpandable = (reactChildren) => {
  if (Array.isArray(reactChildren)) {
    return reactChildren.length > 0 && reactChildren.some(isExpandable);
  }
  return Boolean(reactChildren);
};


const CustomTreeItem = React.forwardRef(function CustomTreeItem(props, ref) {
  const { id, itemId, label, disabled, children, url, ...other } = props;

  const {
    getRootProps,
    getContentProps,
    getIconContainerProps,
    getCheckboxProps,
    getLabelProps,
    getGroupTransitionProps,
    status,
    publicAPI,
  } = useTreeItem2({ id, itemId, children, label, disabled, rootRef: ref });

  const item = publicAPI.getItem(itemId);
  const expandable = isExpandable(children);
  let icon;
  if (item.iconSource === 'material') {
    icon = 
    (<div style={{width: "24px", height:"24px",marginLeft:"1px"}}>
      <Icon style={{fontSize:20, color:"white"}}>{toSnakeCase(item.icon)}</Icon>
      </div>)
  } else if (item.iconSource === 'bootstrap') {
    icon =     
    (<div style={{width: "24px", height:"24px",marginLeft:"1px"}}>
      <i style={{color:"white",marginLeft:"2px",width: "24px", height:"24px"}} className={`bi-${item.icon}`}></i>
      </div>)
  }

  return (
    <TreeItem2Provider itemId={itemId}>
      <StyledTreeItemRoot {...getRootProps(other)}>
        <CustomTreeItemContent
          {...getContentProps({
            className: clsx('content', {
              // 'Mui-expanded': status.expanded,
              // 'Mui-selected': status.selected,
              // 'Mui-focused': status.focused,
              // 'Mui-disabled': status.disabled,
            }),
          })}
        >
          <TreeItem2IconContainer sx={{color:'white'}} {...getIconContainerProps()}>
            <TreeItem2Icon  status={status} />
          </TreeItem2IconContainer>
          {/* <TreeItem2Checkbox {...getCheckboxProps()} /> */}
          <CustomLabel
            {...getLabelProps({ icon, url: item.url, expandable: expandable && status.expanded })}
          />
        </CustomTreeItemContent>
        {children && <TransitionComponent {...getGroupTransitionProps()} />}
      </StyledTreeItemRoot>
    </TreeItem2Provider>
  );
});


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
  const [menuTree, setMenuTree] = useState([]);
  
  const GetMenusWithChildren = (menu) => {
    apiHelper.getResource(`${url}menu/all?withChild=false`, {})
    .then((res)=> {
      const sorted = sortMenuItems(res)
      setMenuTree(sorted);
    })
  }

  const sortMenuItems = (menuItems) => {
    // Base case: If the menuItems array is empty or null, return it as is.
  if (!menuItems || menuItems.length === 0) {
    return menuItems;
  }
  // Sort the menu items based on the 'position' field, and 'id' as a secondary sort key.
  menuItems.sort((a, b) => {
    if (a.position === b.position) {
      return a.id - b.id; // Since 'id' is a number
    }
    return a.position - b.position;
  });
  // Recursively sort the 'children' of each menu item, if any.
  menuItems.forEach(item => {
    if (item.children && item.children.length > 0) {
      item.children = sortMenuItems(item.children);
    }
  });

    return menuItems;
  }

  useEffect(()=> {
    GetMenusWithChildren()
  },[])

  const toggleUserMgtOpen = () => {
    setUserMgtOpen(!userMgtOpen);
  };
  const customNavigate = useCustomNavigate();

  const doNavigate = (link, state) => {
    customNavigate(link);
  };

  //location
  let location = useLocation();
  const navigate = useNavigate();
  const menus = []

  return (
    <Fragment>
      <TreeView id="Hello"
        items={menuTree}
        defaultCollapseIcon={<ExpandMoreIcon />}
        defaultExpanded={['root']}
        defaultExpandIcon={<ChevronRightIcon />}
        sx={{ height: 'fit-content', flexGrow: 1, maxWidth: 400, overflowY: 'auto' }}
        slots={{ item: CustomTreeItem }}
      >
      </TreeView>
      <Accordion
        as="ul"
        className="navbar-nav iq-main-menu"
        style={{ color: "#fff" }}
      >
      {/* <li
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
      </li> */}
        {menus.map((each, index)=> (
        <Accordion.Item
          as="li"
          className={`${activeMenu === "0" ? "active" : ""}`}
          eventKey="sidebar-auth"
          bsPrefix={`nav-item ${active === each.name ? "active" : ""} `}
          onClick={() => setActive(each.name)}
        >
          <CustomToggle
            eventKey="sidebar-auth"
            onClick={(activeKey) => setActiveMenu(activeKey)}
          >
            {each.iconSource === 'bootstrap' && <i className={`bi-${each.icon}`}></i>}
            {each.iconSource === 'material' && <Icon>{toSnakeCase(each.icon)}</Icon>}
            <span className="item-name" style={{ color: "#fff" }}>
              {each.name}
            </span>
          </CustomToggle>
          <Accordion.Collapse eventKey="sidebar-auth">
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
        ))}

        
      </Accordion>
    </Fragment>
  );
});

export default VerticalNav;
