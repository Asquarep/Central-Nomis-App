import { React, useEffect, useMemo, useState } from "react";
import Box from "@mui/material/Box";
// import Tab from '@mui/material/Tab';
// import TabContext from '@mui/lab/TabContext';
// import TabList from '@mui/lab/TabList';
// import TabPanel from '@mui/lab/TabPanel';
import MoreVertOutlinedIcon from "@mui/icons-material/MoreVertOutlined";
import MatTablePage from "../../../utilities/MatTablePage";
import AddOutlinedIcon from "@mui/icons-material/AddOutlined";
import UploadIcon from '@mui/icons-material/Upload';
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import { apiHelper } from "../../../apiHelpers/apiHelper";
import { url } from "../../../api";
import { FaEye } from "react-icons/fa";
import { Badge } from "react-bootstrap";
import moment from "moment";
import DashboardDataFilter from "../../../components/setting/elements/DashboardDataFilter";
import { debounce } from "../../../utilities/CustomMethods";

const UploadStatus = () => {
  // current view
  const [currentPage, setCurrentPage] = useState('ip')
  // current view states
  const [selectedIp, setSelectedIp] = useState(null)
  const [selectedCboProject, setSelectedCboProject] = useState(null)
  const [selectedQueue, setSelectedQueue] = useState(null)
  const [selectedFile, setSelectedFile] = useState(null)

  const [loading, setLoading] = useState(false)
  // current page content
  const [uploadstatusByIp, setUploadStatusByIp] = useState([])
  const [uploadstatusByCboProject, setUploadStatusByCboProject] = useState([])
  const [uploadstatusBySyncQueue, setUploadStatusBySyncQueue] = useState([])
  const [uploadedFiles, setUploadedFiles] = useState([])
  const [dateRange, setDateRange] = useState([])

  const customNavigate = useCustomNavigate()
  const doNavigate = (link) => {
     console.log(link);
     customNavigate(link);
  }

  const GetUploadstatusAllIps =() => {
    apiHelper.getResource(`${url}sync-queue/count/ip`)
    .then((res) => {
      setUploadStatusByIp(res)
    })
  }
  const GetUploadstatusByIp = () => {
    apiHelper.getResource(`${url}sync/implementer/sync-catalogue?implementerId=${selectedIp.ipCode}`)
    .then((res) => {
      setUploadStatusByCboProject(res)
    })
  }
  const GetUploadstatusByCboProject =() => {
    apiHelper.getResource(`${url}sync/cboProject/sync-catalogue?cboProjectId=${selectedCboProject.ipCode}`)
    .then((res) => {
      setUploadStatusBySyncQueue(res)
    })
  }
  const GetUploadstatusForSyncQueueFiles =() => {
    apiHelper.getResource(`${url}sync-queue/tracker/queue/${selectedQueue.syncQueueUuid}`)
    .then((res) => {
      setUploadedFiles(res)
    })
  }

  useEffect(()=> {
    switch (currentPage) {
      case "ip":
        GetUploadstatusAllIps()
        break;
      case "cboProject":
        GetUploadstatusByIp()
        break;
      case "syncQueue":
        GetUploadstatusByCboProject()
        break;
      case "syncQueueFiles":
        GetUploadstatusForSyncQueueFiles()
        break;
      default:
        break;
    }

  },[currentPage])

  const ipColumns = useMemo(
    () => [
      // {
      //   accessorKey: "ipCode",
      //   header: "Implementing Partner Code",
      //   size: 150,
      // },
      {
        accessorKey: "ipName",
        header: "Implementing Partner",
        size: 150,
      },
      {
        accessorKey: "expectedCount",
        header: "Expected Uploaded CBO Projects",
        size: 150,
      },
      {
        accessorKey: "facilityCount",
        header: "Actual Uploaded CBO Projects",
        size: 120,
      },
      {
        accessorKey: "percentage",
        header: "Upload Percentage (%)",
        size: 150,
        Cell: ({ cell }) => (
          <Box
              component="span"
              sx={{display: 'flex', justifyContent:'flex-start', alignItems:'center'}}
           >
              {(cell.row.original.facilityCount / cell.row.original.expectedCount)*100}
           </Box>
        ),
      },
    ],
    []
  );
  const cboColumns = useMemo(
    () => [
      {
        accessorKey: "ipName",
        header: "CBO Project Name",
        size: 150,
      },
      {
        accessorKey: "lastSyncDate",
        header: "Date Of Last Sync",
        size: 150,
        Cell: ({ cell }) => (
          <div>{moment(cell.getValue()).format("LLLL")}</div>
        )
      },
      {
        accessorKey: "syncStatus",
        header: "Sync Status",
        size: 120,
      },
      {
        accessorKey: "syncedBy",
        header: "Synced By",
        size: 120,
      }
      
    ],
    []
  );
  const syncQueueColumns = useMemo(
    () => [
      // {
      //   accessorKey: "ipCode",
      //   header: "CBO Project Code",
      //   size: 150,
      // },
      {
        accessorKey: "ipName",
        header: "CBO Project Name",
        size: 150,
      },
      {
        accessorKey: "lastSyncDate",
        header: "Date Of Sync",
        size: 150,
        Cell: ({ cell }) => (
          <div>{moment(cell.getValue()).format("LLLL")}</div>
        )
      },
      {
        accessorKey: "syncStatus",
        header: "Sync Status",
        size: 120,
      },
      {
        accessorKey: "success",
        header: "File Status",
        size: 120,
        Cell: ({ cell }) => (
            <div style={{ display: "flex", flexDirection: "row", justifyContent: "flex-start", alignItems:"center" }}>
                <Badge bg="success">{cell.row.original?.success || 0}</Badge>
                <Badge style={{ marginLeft: "5px" }} bg="danger">{cell.row.original?.error || 0}</Badge>
            </div>
        ),
      },
      
    ],
    []
  );
  const syncQueueFilesColumns = useMemo(
    () => [
      {
        accessorKey: "fileName",
        header: "File Name",
        size: 150,
      },
      {
        accessorKey: "recordSize",
        header: "Record Size (MB)",
        size: 150,
      },
      {
        accessorKey: "timeCreated",
        header: "Date of Sync",
        size: 150,
        Cell: ({ cell }) => (
          <div>{moment(cell.getValue()).format("LLLL")}</div>
        )
      },
      {
        accessorKey: "status",
        header: "Status",
        size: 120,
      }
    ],
    []
  );

  const ipMenuItems = [
    {
       display: "View CBO Projects",
       handleClick: (data) => {
        setSelectedIp(data)
        setCurrentPage('cboProject')
      },
       icon: <FaEye/>
    }
  ]
  const cboProjectMenuItems = [
    {
       display: "View Sync History",
       handleClick: (data) => {
        console.log("data: ", data);
        setSelectedCboProject(data)
        setCurrentPage('syncQueue')
      },
       icon: <FaEye/>
    }
  ]
  const syncQueueMenuItems = [
    {
       display: "View Files",
       handleClick: (data) => {
        setSelectedQueue(data)
        setCurrentPage('syncQueueFiles')
      },
       icon: <FaEye/>
    }
  ]
  const syncFilesMenuItems = [
    {
       display: "View Errors",
       handleClick: (data) => {
        selectedFile(data)
        setCurrentPage('syncQueueFiles')
       },
       disabled: true,
       icon: <FaEye/>
    }
  ]

  // Debounced version of setDateRange with a delay. this prevents the API from DoS attacks 
  const debouncedSetDateRange = debounce((range) => {
    setDateRange(range);
  }, 700);

  // Original function
  const fetchDashboardDataForSelectedWeek = (range) => {
      debouncedSetDateRange(range);
  };


  return (
    <div>
      {/* <DashboardDataFilter callBackFunction={fetchDashboardDataForSelectedWeek} disabled={currentPage !== 'ip'} /> */}
      {currentPage === 'ip' && <Box sx={{ paddingY: "20px" }}>
        <MatTablePage
          columns={ipColumns}
          data={uploadstatusByIp}
          actionMenuItems={ipMenuItems}
          tableHeader={"Upload Summary By Implementing Partner"}
        />
      </Box>}
      {currentPage === 'cboProject' && <Box sx={{ paddingY: "20px" }}>
        <MatTablePage
          columns={cboColumns}
          data={uploadstatusByCboProject}
          actionMenuItems={cboProjectMenuItems}
          showBackButton={true}
          backButtonCallBackFunction={() => setCurrentPage('ip')}
          tableHeader={`Upload Summary By CBO Projects in ${selectedIp.ipName}`}
        />
      </Box>}
      {currentPage === 'syncQueue' && <Box sx={{ paddingY: "20px" }}>
        <MatTablePage
          columns={syncQueueColumns}
          data={uploadstatusBySyncQueue}
          actionMenuItems={syncQueueMenuItems}
          showBackButton={true}
          backButtonCallBackFunction={() => setCurrentPage('cboProject')}
          tableHeader={`Upload History Of ${selectedCboProject.ipName || 'CBO'}`}
        />
      </Box>}
      {currentPage === 'syncQueueFiles' && <Box sx={{ paddingY: "20px" }}>
        <MatTablePage
          columns={syncQueueFilesColumns}
          data={uploadedFiles}
          actionMenuItems={syncFilesMenuItems}
          showBackButton={true}
          backButtonCallBackFunction={() => setCurrentPage('syncQueue')}
          tableHeader={`Upload Files ${selectedCboProject.ipName}`}
        />
      </Box>}
    </div>
  );
};

export default UploadStatus;
