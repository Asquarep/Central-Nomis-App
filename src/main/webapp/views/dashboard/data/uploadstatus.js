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

  const customNavigate = useCustomNavigate();
  const doNavigate = (link) => {
     console.log(link);
     customNavigate(link);
  }

  const GetUploadstatusAllIps =() => {
    apiHelper.getResource(`${url}sync/count/ip`)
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


  // const columns = useMemo(
  //   () => [
  //     {
  //       accessorKey: "datafile",
  //       header: "Data file",
  //       size: 150,
  //     },
  //     {
  //       accessorKey: "description",
  //       header: "Description",
  //       size: 150,
  //     },
  //     {
  //       accessorKey: "uploaddate",
  //       header: "Upload Date",
  //       size: 150,
  //     },
  //     {
  //       accessorKey: "processedfile",
  //       header: "Processed Files",
  //       size: 120,
  //     },
  //     {
  //       accessorKey: "uploadedfiles",
  //       header: "Uploaded Files",
  //       size: 120,
  //     },
  //     {
  //       accessorKey: "uploadedby",
  //       header: "Uploaded By",
  //       size: 150,
  //     },
  //     {
  //       accessorKey: "syncstatus",
  //       header: "Sync Status",
  //       size: 150,
  //       Cell: ({ cell }) => (
  //         <Box
  //           component="span"
  //           sx={(theme) => {
  //             const value = cell.getValue();
  //             let backgroundColor;
  //             let color;

  //             switch (value) {
  //               case "Success":
  //                 backgroundColor = "rgba(100, 167, 11, 0.2)";
  //                 color = "#0B795F";
  //                 break;
  //               case "Failed":
  //                 backgroundColor = "rgba(244, 91, 105, 0.2)";
  //                 color = "#F45B69";
  //                 break;
  //               case "Scheduled":
  //                 backgroundColor = "rgba(0, 123, 255, 0.2)";
  //                 color = "#007BFF";
  //                 break;
  //               default:
  //                 backgroundColor = "transparent";
  //                 color = "inherit";
  //             }

  //             return {
  //               backgroundColor,
  //               borderRadius: "0.25rem",
  //               color,
  //               maxWidth: "9ch",
  //               p: "0.25rem",
  //             };
  //           }}
  //         >
  //           {cell.getValue()}
  //         </Box>
  //       ),
  //     },
  //   ],
  //   []
  // );

  const ipColumns = useMemo(
    () => [
      {
        accessorKey: "ipCode",
        header: "Implementing Partner Code",
        size: 150,
      },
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
        header: "Date Of Last Sync",
        size: 150,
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
      {
        accessorKey: "ipCode",
        header: "CBO Project Code",
        size: 150,
      },
      {
        accessorKey: "ipName",
        header: "CBO Project Name",
        size: 150,
      },
      {
        accessorKey: "lastSyncDate",
        header: "Date Of Sync",
        size: 150,
      },
      {
        accessorKey: "syncStatus",
        header: "Sync Status",
        size: 120,
      },
      // {
      //   accessorKey: "syncedBy",
      //   header: "Synced By",
      //   size: 120,
      // }
      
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

  return (
    <div>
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
