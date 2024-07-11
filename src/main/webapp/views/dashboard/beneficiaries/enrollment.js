import React, { useMemo } from "react";
import { Row, Col, Image, Button } from "react-bootstrap";
import { Link } from "react-router-dom";
import Card from "../../../components/Card";
import MaterialTable from "material-table";

// img
import { Box } from "@mui/material";
import AddOutlinedIcon from "@mui/icons-material/AddOutlined";
import MoreVertOutlinedIcon from "@mui/icons-material/MoreVertOutlined";
import MatTablePage from "../../../utilities/MatTablePage";

const householdList = [
  {
    vcid: "OKE/VC/001",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-04",
    action: "Review pending",
  },
  {
    vcid: "OKE/VC/002",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-03",
    action: "Completed",
  },
  {
    vcid: "ANT/VC/001",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-06-30",
    action: "Pending",
  },
  {
    vcid: "ANT/VC/002",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-02",
    action: "In progress",
  },
  {
    vcid: "OKE/VC/001",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-01",
    action: "Rescheduled",
  },
  {
    vcid: "ANT/VC/003",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-06-29",
    action: "Completed",
  },
  {
    vcid: "ANT/VC/001",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-07-03",
    action: "In progress",
  },
  {
    vcid: "ANT/VC/004",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-07-04",
    action: "Review pending",
  },
  {
    vcid: "OKE/VC/003",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-07-02",
    action: "Pending",
  },
];

const Enrollment = () => {
  const columns = useMemo(
    () => [
      {
        accessorKey: "householdid",
        header: "Household_ID",
        size: 150,
      },
      {
        accessorKey: "vcid",
        header: "VC_ID",
        size: 150,
      },
      {
        accessorKey: "hivstatus",
        header: "Hiv Status",
        size: 150,
      },
      {
        accessorKey: "enrolleddate",
        header: "Enrollment Date",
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
            tableHeader={"Vunerable enrolled"}
            extraComponents={false}
          />
        </Box>
      </div>
    </>
  );
};
export default Enrollment;
