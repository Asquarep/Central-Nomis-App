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
  const [menuTree, setMenuTree] = useState([]);
  
  const GetMenusWithChildren = (menu) => {
    apiHelper.getResource(`${url}menu/all?withChild=false`, {})
    .then((res)=> {
      const sorted = sortMenuItems(res)
      setMenuTree(sorted);
    }).catch((error) => {
      console.log(error);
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



  return (
    <Fragment>
      <div>
      <TreeView id="Hello"
        items={menuTree}
        defaultCollapseIcon={<ExpandMoreIcon />}
        defaultExpanded={['root']}
        defaultExpandIcon={<ChevronRightIcon />}
        sx={{ height: 'fit-content', flexGrow: 1, maxWidth: 400, overflowY: '', paddingBottom:"30px" }}
        slots={{ item: CustomTreeItem }}
      >
      </TreeView>
      </div>
    </Fragment>
  );
});

export default VerticalNav;
