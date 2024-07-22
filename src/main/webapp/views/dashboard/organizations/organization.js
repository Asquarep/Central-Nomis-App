import React, { useEffect, useMemo, useState } from 'react'


import { Box, Typography } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MoreVertOutlinedIcon from '@mui/icons-material/MoreVertOutlined';
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import PropTypes from "prop-types";
// import { Tab, Tabs } from 'react-bootstrap';
import Tabs from "@material-ui/core/Tabs";
import Tab from "@material-ui/core/Tab";
import SettingsIcon from '@mui/icons-material/Settings';
import CloudSyncIcon from '@mui/icons-material/CloudSync';
import { UploadFile } from "@mui/icons-material";
import CreateDonorModal from './createOrganisation/CreateDonorModal'
import CreateIpModal from './createOrganisation/CreateIpModal'
import CreateCboModal from './createOrganisation/CreateCboModal'
import CreateSchoolModal from './createOrganisation/CreateSchoolModal'
import CreateCaseManagerModal from './createOrganisation/CreateCaseManagerModal'
import { apiHelper } from '../../../apiHelpers/apiHelper';
import { url } from '../../../api';


//    header: {
//      fontSize: "20px",
//      fontWeight: "bold",
//      padding: "5px",
//      paddingBottom: "10px",
//    },
//    inforoot: {
//      margin: "5px",
//    },
 
//    dropdown: {
//      marginTop :"50px"
    
//    },
//    paper: {
//      marginRight: theme.spacing(2),
//    },
//    downmenu: {
//      display: 'flex'
//      },
//  }));
function TabPanel(props) {
   const { children, value, index, ...other } = props;
 
   return (
     <Typography
       component="div"
       role="tabpanel"
       hidden={value !== index}
       id={`scrollable-force-tabpanel-${index}`}
       aria-labelledby={`scrollable-force-tab-${index}`}
       {...other}
     >
       {value === index && <Box paddingY={1}>{children}</Box>}
     </Typography>
   );
 }
 
 TabPanel.propTypes = {
   children: PropTypes.node,
   index: PropTypes.any.isRequired,
   value: PropTypes.any.isRequired,

 };
 
 function a11yProps(index) {
   return {
     id: `scrollable-force-tab-${index}`,
     "aria-controls": `scrollable-force-tabpanel-${index}`,
   };
 }
const organizations = [
    {
        organization: 'Organization_2',
        donoragency: 'CDC',
        description: 'Organization set up to manage the users assigned here',
        type: 'Donor',
        status: 'Enabled',
        id: 123
    },
    {
        organization: 'Organization_3',
        donoragency: 'USAID',
        description: 'Organization set up to manage the users assigned here',
        type: 'Donor',
        status: 'Enabled',
        action: 'completed'
    },
    {
        organization: 'Organization_2',
        donoragency: 'CDC',
        description: 'Organization set up to manage the users assigned here',
        type: 'CBO',
        status: 'Enabled',
        action: 'completed'
    },
    {
        organization: 'Organization_2',
        donoragency: 'CDC',
        description: 'Organization set up to manage the users assigned here',
        type: 'Donor',
        status: 'Enabled',
        action: 'completed'
    },
    {
        organization: 'Organization_3',
        donoragency: 'USAID',
        description: 'Organization set up to manage the users assigned here',
        type: 'CBO',
        status: 'Enabled',
        action: 'completed'
    }
]

const donors = [
   {
       organization: 'Organization_2',
       name: 'CDC',
       description: 'Organization set up to manage the users assigned here',
       type: 'Donor',
       status: 'Enabled',
       id: 13
   },
   {
       organization: 'Organization_3',
       name: 'USAID',
       description: 'Organization set up to manage the users assigned here',
       type: 'Donor',
       status: 'Enabled',
       id: 1563
   },
   {
       organization: 'Organization_2',
       name: 'CDC',
       description: 'Organization set up to manage the users assigned here',
       type: 'CBO',
       status: 'Enabled',
       id: 12365
   },
   {
       organization: 'Organization_2',
       name: 'CDC',
       description: 'Organization set up to manage the users assigned here',
       type: 'Donor',
       status: 'Enabled',
       id: 523
   },
   {
       organization: 'Organization_3',
       name: 'USAID',
       description: 'Organization set up to manage the users assigned here',
       type: 'CBO',
       status: 'Enabled',
       id: 1523
   }
]

const implementingPartners = [
   {
       organization: 'Organization_2',
       name: 'CDC',
       description: 'Organization set up to manage the users assigned here',
       type: 'Donor',
       status: 'Enabled',
       id: 13
   },
   {
       organization: 'Organization_3',
       name: 'USAID',
       description: 'Organization set up to manage the users assigned here',
       type: 'Donor',
       status: 'Enabled',
       id: 1563
   },
   {
       organization: 'Organization_2',
       name: 'CDC',
       description: 'Organization set up to manage the users assigned here',
       type: 'CBO',
       status: 'Enabled',
       id: 12365
   },
   {
       organization: 'Organization_2',
       name: 'CDC',
       description: 'Organization set up to manage the users assigned here',
       type: 'Donor',
       status: 'Enabled',
       id: 523
   },
   {
       organization: 'Organization_3',
       name: 'USAID',
       description: 'Organization set up to manage the users assigned here',
       type: 'CBO',
       status: 'Enabled',
       id: 1523
   }
]




const Organization = () => {
   const [createOrganisation, setCreateOrganisation] = useState('')
   const [donorList, setDonorList] = useState([])
   const [ipList, setIpList] = useState([])
   const [cboList, setCboList] = useState([])
   const [schoolList, setSchoolList] = useState([])
   const [casemgrList, setCasemgrList] = useState([])
   const classes = {}
  const [value, setValue] = useState(0);
  const handleChange = (event, newValue) => {
   setValue(newValue);
 };
   const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

   const columns = useMemo(
      () => [
         {
            accessorKey: 'organization', 
            header: 'Organzation',
            size: 150,
         },
         {
            accessorKey: 'donoragency',
            header: 'Donor Agency',
            size: 100,
         },
         {
            accessorKey: 'description', 
            header: 'Description',
            size: 200,
         },
         {
            accessorKey: 'type',
            header: 'Type',
            size: 150,
         },
         {
            accessorKey: 'status',
            header: 'Status',
            size: 100,
            Cell: ({ cell }) => (
               <Box
                  component="span"
                  sx={(theme) => ({
                     backgroundColor:
                        cell.getValue() === 'Enabled' ? 'rgb(100, 167, 11, 0.2)' : 'rgb(244, 91, 105, 0.2)',
                     borderRadius: '0.25rem',
                     color: cell.getValue() === 'Enabled' ? '#0B795F' : '#F45B69',
                     maxWidth: '9ch',
                     p: '0.25rem',
                  })}
               >
                  {cell.getValue()}
               </Box>
            ),
         },
         {
            accessorKey: 'action',
            header: 'Action',
            size: 150,
            Cell: ({ cell }) => (
               <MoreVertOutlinedIcon sx={{cursor: 'pointer'}} />
            ),
         },
      ],
      [],
   );

   
   const donorColumns = useMemo(
      () => [
         {
            accessorKey: 'id', 
            header: 'ID',
            size: 150,
         },
         {
            accessorKey: 'name',
            header: 'Name',
            size: 100,
         },
         {
            accessorKey: 'description', 
            header: 'Description',
            size: 200,
         }
      ],
      [],
   );   
   const ipColumns = useMemo(
      () => [
         {
            accessorKey: 'id', 
            header: 'ID',
            size: 150,
         },
         {
            accessorKey: 'name',
            header: 'Name',
            size: 100,
         },
         {
            accessorKey: 'description', 
            header: 'Description',
            size: 200,
         }
      ],
      [],
   );
  
   const cboColumns = useMemo(
      () => [
         {
            accessorKey: 'id', 
            header: 'ID',
            size: 150,
         },
         {
            accessorKey: 'code',
            header: 'Code',
            size: 100,
         },
         {
            accessorKey: 'name',
            header: 'Name',
            size: 100,
         },
         {
            accessorKey: 'description', 
            header: 'Description',
            size: 200,
         }
      ],
      [],
   );
   const schoolColumns = useMemo(
      () => [
         {
            accessorKey: 'id', 
            header: 'ID',
            size: 150,
         },
         {
            accessorKey: 'name',
            header: 'Name',
            size: 100,
         },
         {
            accessorKey: 'stateName',
            header: 'State',
            size: 100,
         },
         {
            accessorKey: 'lgaName',
            header: 'LGA',
            size: 100,
         },
         {
            accessorKey: 'type',
            header: 'School Type',
            size: 100,
         },
         {
            accessorKey: 'description', 
            header: 'Description',
            size: 200,
         }
      ],
      [],
   );
   
   const casemgrColumns = useMemo(
      () => [
         {
            accessorKey: 'id', 
            header: 'ID',
            size: 150,
         },
         {
            accessorKey: 'designation', 
            header: 'Designation',
            size: 150,
         },
         {
            accessorKey: 'fullName',
            header: 'Case Manager Name',
            size: 100,
         },
         {
            accessorKey: 'gender',
            header: 'Gender',
            size: 100,
         },
         {
            accessorKey: 'phoneNumber',
            header: 'Phone Number',
            size: 100,
         }
      ],
      [],
   );

   const OpenCreateOrgModal = (org) => {
      setCreateOrganisation(org);
   }

   const FetchDonors = () => {
      apiHelper.getResource(`${url}donors`)
      .then((res) => {
         setDonorList(res);
      })
   }
   const FetchIps = () => {
      apiHelper.getResource(`${url}implementers`)
      .then((res) => {
         setIpList(res);
      })
   }
   const FetchCbos = () => {
      apiHelper.getResource(`${url}cbos`)
      .then((res) => {
         setCboList(res);
      })
   }
   const FetchSchools = () => {
      apiHelper.getResource(`${url}schools`)
      .then((res) => {
         setSchoolList(res);
      })
   }
   const FetchCasemgrs = () => {
      apiHelper.getResource(`${url}community-workers`)
      .then((res) => {
         setCasemgrList(res);
      })
   }

   const RefreshModal = () => {
      switch (createOrganisation) {
         case 'donor':
            FetchDonors()
            break;
         case 'ip':
            FetchIps()
            break;
         case 'cbo':
            FetchCbos()
            break;
         case 'school':
            FetchSchools()
            break;
         case 'casemgr':
            FetchCasemgrs()
            break;
         default:
            break;
      }

      setCreateOrganisation('');
   }

   console.log("current", createOrganisation);

   useEffect(() => {
      FetchDonors()
      FetchIps()
      FetchCbos()
      FetchSchools()
      FetchCasemgrs()
   }, [])

   return (
      <>
         {createOrganisation === 'donor' && <CreateDonorModal toggleModal={RefreshModal}  showModal={createOrganisation === 'donor'}/>}
         {createOrganisation === 'ip' && <CreateIpModal toggleModal={RefreshModal} showModal={createOrganisation === 'ip'}/>}
         {createOrganisation === 'cbo' && <CreateCboModal toggleModal={RefreshModal} showModal={createOrganisation === 'cbo'}/>}
         {createOrganisation === 'school' && <CreateSchoolModal toggleModal={RefreshModal} showModal={createOrganisation === 'school'}/>}
         {createOrganisation === 'casemgr' && <CreateCaseManagerModal toggleModal={RefreshModal} showModal={createOrganisation === 'casemgr'}/>}
         <Tabs
            value={value}
            onChange={handleChange}
            TabIndicatorProps={{
               style: {
                 backgroundColor: "#0B795F"
               }
             }}
            variant="scrollable"
            scrollButtons="on"
            // indicatorColor="primary"
            textColor="primary"
            aria-label="scrollable force tabs"
         >
            <Tab style={{ textTransform: "none" }} className={classes?.title} label="Donors" icon={''} {...a11yProps(0)} />
            <Tab style={{ textTransform: "none" }} className={classes?.title} label="Implementing Partners" icon={''} {...a11yProps(1)} />
            <Tab style={{ textTransform: "none" }} className={classes?.title} label="CBO" icon={''} {...a11yProps(2)} />
            <Tab style={{ textTransform: "none" }} className={classes?.title} label="School" icon={''} {...a11yProps(3)} />
            <Tab style={{ textTransform: "none" }} className={classes?.title} label="Case Manager" icon={''} {...a11yProps(4)} />
         </Tabs>
         <TabPanel value={value} index={0}>
            <Box>
               <MatTablePage
                  columns={donorColumns}
                  data={donorList}
                  customRightButton={true}
                  customRightButtonIcon={<AddOutlinedIcon />}
                  customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
                  customRightButtonText={'New Donor'}
                  tableHeader={'Donors'}
                  customRightButtonCallBackFunction={() => OpenCreateOrgModal('donor')}
               />
            </Box>
         </TabPanel>
         <TabPanel value={value} index={1}>
            <Box>
               <MatTablePage
                  columns={ipColumns}
                  data={ipList}
                  customRightButton={true}
                  customRightButtonIcon={<AddOutlinedIcon />}
                  customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
                  customRightButtonText={'New Implementing Partner'}
                  tableHeader={'Implementing Partners'}
                  customRightButtonCallBackFunction={() => OpenCreateOrgModal('ip')}
               />
            </Box>
         </TabPanel>
         <TabPanel value={value} index={2}>
            <Box>
               <MatTablePage
                  columns={cboColumns}
                  data={cboList}
                  customRightButton={true}
                  customRightButtonIcon={<AddOutlinedIcon />}
                  customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
                  customRightButtonText={'New CBO'}
                  tableHeader={'CBOs'}
                  customRightButtonCallBackFunction={() => OpenCreateOrgModal('cbo')}
               />
            </Box>
         </TabPanel>
         <TabPanel value={value} index={3}>
            <Box>
               <MatTablePage
                  columns={schoolColumns}
                  data={schoolList}
                  customRightButton={true}
                  customRightButtonIcon={<AddOutlinedIcon />}
                  customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
                  customRightButtonText={'New School'}
                  tableHeader={'Schools'}
                  customRightButtonCallBackFunction={() => OpenCreateOrgModal('school')}
               />
            </Box>
         </TabPanel>
         <TabPanel value={value} index={4}>
            <Box>
               <MatTablePage
                  columns={casemgrColumns}
                  data={casemgrList}
                  customRightButton={true}
                  customRightButtonIcon={<AddOutlinedIcon />}
                  customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
                  customRightButtonText={'New Case Manager'}
                  tableHeader={'Case Manager'}
                  customRightButtonCallBackFunction={() => OpenCreateOrgModal('casemgr')}
               />
            </Box>
         </TabPanel>
      </>
   )

}

export default Organization;