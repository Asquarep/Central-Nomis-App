import React, { useMemo } from "react";
import { Row, Col, Image, Button } from "react-bootstrap";
import { Link } from "react-router-dom";
import Card from "../../../components/Card";
import MaterialTable from "material-table";

import { Box } from "@mui/material";
import AddOutlinedIcon from "@mui/icons-material/AddOutlined";
import MoreVertOutlinedIcon from "@mui/icons-material/MoreVertOutlined";
import MatTablePage from "../../../utilities/MatTablePage";

const householdList = [
  {
    id: "KWA/OKE/GL/8473994",
    address: "123 Main Street, Anytown, USA",
    primary: "John Doe",
    totalVCs: 15,
    assessmentDate: "2024-07-04",
    action: "Review pending",
  },
  {
    id: "KWA/OKE/GL/7562183",
    address: "456 Elm Avenue, Somewhere, USA",
    primary: "Jane Smith",
    totalVCs: 10,
    assessmentDate: "2024-07-03",
    action: "Completed",
  },
  {
    id: "KWA/OKE/GL/9638521",
    address: "789 Oak Lane, Anyplace, USA",
    primary: "Michael Johnson",
    totalVCs: 8,
    assessmentDate: "2024-06-30",
    action: "Pending",
  },
  {
    id: "KWA/OKE/GL/5827419",
    address: "321 Pine Road, Nowhere, USA",
    primary: "Emily Davis",
    totalVCs: 12,
    assessmentDate: "2024-07-02",
    action: "In progress",
  },
  {
    id: "KWA/OKE/GL/1597532",
    address: "654 Cedar Street, Elsewhere, USA",
    primary: "Robert Brown",
    totalVCs: 6,
    assessmentDate: "2024-07-01",
    action: "Rescheduled",
  },
  {
    id: "KWA/OKE/GL/3579514",
    address: "987 Birch Court, Anyville, USA",
    primary: "Sarah Wilson",
    totalVCs: 9,
    assessmentDate: "2024-06-29",
    action: "Completed",
  },
  {
    id: "KWA/OKE/GL/2468135",
    address: "741 Maple Avenue, Nowhen, USA",
    primary: "David Lee",
    totalVCs: 11,
    assessmentDate: "2024-07-03",
    action: "In progress",
  },
  {
    id: "KWA/OKE/GL/4681357",
    address: "852 Walnut Drive, Somewhen, USA",
    primary: "Amanda Miller",
    totalVCs: 7,
    assessmentDate: "2024-07-04",
    action: "Review pending",
  },
  {
    id: "KWA/OKE/GL/8795462",
    address: "369 Sycamore Lane, Nowayout, USA",
    primary: "Matthew Taylor",
    totalVCs: 14,
    assessmentDate: "2024-07-02",
    action: "Pending",
  },
];

const Households = () => {
  const columns = useMemo(
    () => [
      {
        accessorKey: "id",
        header: "Household_ID",
        size: 150,
      },
      {
        accessorKey: "address",
        header: "Address",
        size: 150,
      },
      {
        accessorKey: "primary",
        header: "Primary Caregiver",
        size: 200,
      },
      {
        accessorKey: "totalVCs",
        header: "Total VCs",
        size: 150,
      },
      {
        accessorKey: "assessmentDate",
        header: "Assessment Date",
        size: 150,
      },
      {
        accessorKey: "action",
        header: "Action",
        size: 150,
        Cell: ({ cell }) => <MoreVertOutlinedIcon />,
      },
    ],
    []
  );

  return (
    <>
      <div>
        <Box sx={{ paddingY: "20px" }}>
          <MatTablePage
            columns={columns}
            data={householdList}
            // customRightButton={true}
            // customRightButtonIcon={<AddOutlinedIcon />}
            // customRightButtonStyles={{ bgcolor: "#0B795F", color: "#fff" }}
            // customRightButtonText={"Add User"}
            tableHeader={"Household Information"}
            extraComponents={false}
          />
        </Box>
      </div>
    </>
  );
};
export default Households;
