import { React, useMemo } from "react";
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

const uploadstatus = [
  {
    datafile: "Week 1_OVC.json",
    description: "Week 1 OVC beneficiaries data upload as at 22/05",
    uploaddate: "2024-05-30",
    processedfile: 12,
    uploadedfiles: 13,
    uploadedby: "Abiodun Aamal",
    syncstatus: "Success",
    action: "pending",
  },
  {
    datafile: "Week 2_OVC.json",
    description: "Week 2 OVC beneficiaries data upload as at 29/05",
    uploaddate: "2024-06-06",
    processedfile: 15,
    uploadedfiles: 17,
    uploadedby: "Ahmed Musa",
    syncstatus: "Failed",
    action: "completed",
  },
  {
    datafile: "Week 3_OVC.json",
    description: "Week 3 OVC beneficiaries data upload as at 05/06",
    uploaddate: "2024-06-13",
    processedfile: 14,
    uploadedfiles: 14,
    uploadedby: "Ngozi Okoro",
    syncstatus: "Success",
    action: "pending",
  },
  {
    datafile: "Week 4_OVC.json",
    description: "Week 4 OVC beneficiaries data upload as at 12/06",
    uploaddate: "2024-06-20",
    processedfile: 11,
    uploadedfiles: 12,
    uploadedby: "Ibrahim Ali",
    syncstatus: "Success",
    action: "pending",
  },
  {
    datafile: "Week 5_OVC.json",
    description: "Week 5 OVC beneficiaries data upload as at 19/06",
    uploaddate: "2024-06-27",
    processedfile: 13,
    uploadedfiles: 15,
    uploadedby: "Fatima Bello",
    syncstatus: "Failed",
    action: "completed",
  },
  {
    datafile: "Week 6_OVC.json",
    description: "Week 6 OVC beneficiaries data upload as at 26/06",
    uploaddate: "2024-07-04",
    processedfile: 10,
    uploadedfiles: 11,
    uploadedby: "Bola Ade",
    syncstatus: "Success",
    action: "pending",
  },
  {
    datafile: "Week 7_OVC.json",
    description: "Week 7 OVC beneficiaries data upload as at 03/07",
    uploaddate: "2024-07-11",
    processedfile: 16,
    uploadedfiles: 18,
    uploadedby: "Chidi Nwosu",
    syncstatus: "Failed",
    action: "completed",
  },
  {
    datafile: "Week 8_OVC.json",
    description: "Week 8 OVC beneficiaries data upload as at 10/07",
    uploaddate: "2024-07-18",
    processedfile: 13,
    uploadedfiles: 14,
    uploadedby: "Joyce Eze",
    syncstatus: "Success",
    action: "pending",
  },
  {
    datafile: "Week 9_OVC.json",
    description: "Week 9 OVC beneficiaries data upload as at 17/07",
    uploaddate: "2024-07-25",
    processedfile: 12,
    uploadedfiles: 12,
    uploadedby: "Samuel Johnson",
    syncstatus: "Scheduled",
    action: "pending",
  },
];

const UploadStatus = () => {

  const customNavigate = useCustomNavigate();
  const doNavigate = (link) => {
     console.log(link);
     customNavigate(link);
  }


  const columns = useMemo(
    () => [
      {
        accessorKey: "datafile",
        header: "Data file",
        size: 150,
      },
      {
        accessorKey: "description",
        header: "Description",
        size: 150,
      },
      {
        accessorKey: "uploaddate",
        header: "Upload Date",
        size: 150,
      },
      {
        accessorKey: "processedfile",
        header: "Processed Files",
        size: 120,
      },
      {
        accessorKey: "uploadedfiles",
        header: "Uploaded Files",
        size: 120,
      },
      {
        accessorKey: "uploadedby",
        header: "Uploaded By",
        size: 150,
      },
      {
        accessorKey: "syncstatus",
        header: "Sync Status",
        size: 150,
        Cell: ({ cell }) => (
          <Box
            component="span"
            sx={(theme) => {
              const value = cell.getValue();
              let backgroundColor;
              let color;

              switch (value) {
                case "Success":
                  backgroundColor = "rgba(100, 167, 11, 0.2)";
                  color = "#0B795F";
                  break;
                case "Failed":
                  backgroundColor = "rgba(244, 91, 105, 0.2)";
                  color = "#F45B69";
                  break;
                case "Scheduled":
                  backgroundColor = "rgba(0, 123, 255, 0.2)";
                  color = "#007BFF";
                  break;
                default:
                  backgroundColor = "transparent";
                  color = "inherit";
              }

              return {
                backgroundColor,
                borderRadius: "0.25rem",
                color,
                maxWidth: "9ch",
                p: "0.25rem",
              };
            }}
          >
            {cell.getValue()}
          </Box>
        ),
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
    <div>
      <Box sx={{ paddingY: "20px" }}>
        <MatTablePage
          columns={columns}
          data={uploadstatus}
          customRightButton={true}
          customRightButtonIcon={<UploadIcon />}
          customRightButtonStyles={{ bgcolor: "#0B795F", color: "#fff" }}
          customRightButtonText={"Upload Files"}
          tableHeader={"Upload Summary"}
          customRightButtonCallBackFunction={(e)=>doNavigate('/data/uploaddata')}
          extraComponents={false}
        />
      </Box>
    </div>
  );
};

export default UploadStatus;
