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
    beneficiaryid: "KWA/OKE/GL/8473994",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-04",
    action: "Review pending",
  },
  {
    beneficiaryid: "KWA/OKE/GL/7562183",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-03",
    action: "Completed",
  },
  {
    beneficiaryid: "KWA/OKE/GL/9638521",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-06-30",
    action: "Pending",
  },
  {
    beneficiaryid: "KWA/OKE/GL/5827419",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-02",
    action: "In progress",
  },
  {
    beneficiaryid: "KWA/OKE/GL/1597532",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Positive",
    enrolleddate: "2024-07-01",
    action: "Rescheduled",
  },
  {
    beneficiaryid: "KWA/OKE/GL/3579514",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-06-29",
    action: "Completed",
  },
  {
    beneficiaryid: "KWA/OKE/GL/2468135",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-07-03",
    action: "In progress",
  },
  {
    beneficiaryid: "KWA/OKE/GL/4681357",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    enrolleddate: "2024-07-04",
    action: "Review pending",
  },
  {
    beneficiaryid: "KWA/OKE/GL/8795462",
    householdid: "KWA/OKE/GL/2468135",
    hivstatus: "Negative",
    assessmentDate: "2024-07-02",
    action: "Pending",
  },
];

const Beneficiary = () => {
  const columns = useMemo(
    () => [
      {
        accessorKey: "householdid",
        header: "Household_ID",
        size: 150,
      },
      {
        accessorKey: "beneficiaryid",
        header: "Beneficiary_ID",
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
            // customRightButton={true}
            // customRightButtonIcon={<AddOutlinedIcon />}
            // customRightButtonStyles={{ bgcolor: "#0B795F", color: "#fff" }}
            // customRightButtonText={"Add User"}
            tableHeader={"Beneficiaries Enrolled"}
            extraComponents={false}
          />
        </Box>
      </div>
    </>
  );
};
export default Beneficiary;
