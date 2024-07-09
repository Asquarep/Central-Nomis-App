import React, { useMemo } from "react";
import { Row, Col } from "react-bootstrap";
import Card from "../../../components/Card";
import { Box } from '@mui/material'

import MoreVertOutlinedIcon from "@mui/icons-material/MoreVertOutlined";
import ArrowBackIosNewOutlinedIcon from "@mui/icons-material/ArrowBackIosNewOutlined";
import PictureAsPdfIcon from "@mui/icons-material/PictureAsPdf";
import MatTablePage from "../../../utilities/MatTablePage";
import useCustomNavigate from "../../../utilities/useCustomNavigate";
import AddOutlinedIcon from '@mui/icons-material/AddOutlined'
import FileDownloadIcon from '@mui/icons-material/FileDownload';
import { useNavigate } from "react-router-dom";

const account = [
  {
    timestamp: "2023-02-15",
    userid: 'user.name@email.com',
    activitytype: 'View',
    moduleaccessed: "OVC Database",
    eventdescription: "Viewed list of Supplier Database",
    status: 'Success',
    ipaddress: "Times Square, NYC",
  },
  {
    timestamp: "2023-02-15",
    userid: 'user.name@email.com',
    activitytype: 'Edit',
    moduleaccessed: "OVC Database",
    eventdescription: "Updated OVC beneficiary details",
    status: 'Success',
    ipaddress: "Nairobi, Kenya",
  },
  {
    timestamp: "2023-02-15",
    userid: 'user.name@email.com',
    activitytype: 'Delete',
    moduleaccessed: "OVC Database",
    eventdescription: "Viewed list of Supplier Database",
    status: 'Failed',
    ipaddress: "Lagos, Nigeria",
  },
  {
    timestamp: "2023-02-15",
    userid: 'user.name@email.com',
    activitytype: 'View',
    moduleaccessed: "OVC Database",
    eventdescription: "Viewed list of Supplier Database",
    status: 'Failed',
    ipaddress: "Lagos, Nigeria",
  },
  {
    timestamp: "2023-02-15",
    userid: 'user.name@email.com',
    activitytype: 'Delete',
    moduleaccessed: "OVC Database",
    eventdescription: "Viewed list of Supplier Database",
    status: 'Failed',
    ipaddress: "Lagos, Nigeria",
  },
];

const Account = () => {

  const columns = useMemo(
    () => [
      {
        accessorKey: "timestamp",
        header: "Timestamp",
        size: 150,
      },
      {
        accessorKey: "userid",
        header: "UserID",
        size: 100,
      },
      {
        accessorKey: "activitytype",
        header: "Activity Type",
        size: 100,
      },
      {
        accessorKey: "moduleaccessed",
        header: "Description",
        size: 150,
      },
      {
        accessorKey: "eventdescription",
        header: "Event Description",
        size: 150,
      },
      {
        accessorKey: "status",
        header: "Status",
        size: 100,
        Cell: ({ cell }) => (
            <Box
               component="span"
               sx={(theme) => ({
                  backgroundColor:
                     cell.getValue() === 'Success' ? 'rgb(100, 167, 11, 0.2)' : 'rgb(244, 91, 105, 0.2)',
                  borderRadius: '0.25rem',
                  color: cell.getValue() === 'Success' ? '#0B795F' : '#F45B69',
                  maxWidth: '9ch',
                  p: '0.25rem',
               })}
            >
               {cell.getValue()}
            </Box>
         ),
      },
      {
        accessorKey: "ipaddress",
        header: "Ip address",
        size: 200,
      },
    ],
    []
  );



  return (
    <>
      <Box sx={{ paddingY: "20px" }}>
        <MatTablePage 
            columns={columns} 
            data={account} 
            tableHeader={"Account Activity"} 
            extraComponents={false}
        />
      </Box>
    </>
  );
};

export default Account;
