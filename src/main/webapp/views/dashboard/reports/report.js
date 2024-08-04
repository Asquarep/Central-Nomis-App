import React, { useMemo } from 'react'
import { Row, Col } from 'react-bootstrap'
import Card from '../../../components/Card'


import { Box, Typography } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MoreVertOutlinedIcon from '@mui/icons-material/MoreVertOutlined';
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined';
import PictureAsPdfIcon from '@mui/icons-material/PictureAsPdf';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'
import Filter from '../../../utilities/FilterBar';
import SearchBar from '../../../utilities/ReportSearch';


const report = [
    {
      filename: 'OVC_May_beneficiaries.pdf',
      type: <PictureAsPdfIcon style={{ color: 'red' }} />,
      size: '15.0KB',
      description: 'Summary of newly enrolled beneficiaries: demographics, distribution, & services provided',
      requestedby: 'System User',
      action: 'completed'
    },
    {
      filename: "Feb '24-HIV_positive_OVC data",
      type: <PictureAsPdfIcon style={{ color: 'red' }} />,
      size: '15.0KB',
      description: 'Reports containing information about the newly enrolled OVC who turned out to be HIV positive in February 2024',
      requestedby: 'System User',
      action: 'completed'
    },
    {
      filename: 'OVC_virally_suppressed',
      type: <PictureAsPdfIcon style={{ color: 'red' }} />,
      size: '23.0KB',
      description: "Summary of OVC who've successfully completed their treatment",
      requestedby: 'System User',
      action: 'completed'
    },
    {
      filename: "Jan '24-HIV_positive_OVC data",
      type: <PictureAsPdfIcon style={{ color: 'red' }} />,
      size: '11.0KB',
      description: 'Report containing information about the newly enrolled OVC who turned out to be HIV positive in January 2024',
      requestedby: 'System User',
      action: 'completed'
    },
    {
      filename: 'OVC_new_households',
      type: <PictureAsPdfIcon style={{ color: 'red' }} />,
      size: '15.0KB',
      description: 'Summary of newly enrolled OVC households',
      requestedby: 'System User',
      action: 'completed'
    },
   {
      filename: "Nov '23-HIV_positive_OVC data",
      type: <PictureAsPdfIcon style={{ color: 'red' }} />,
      size: '15.0KB',
      description: 'Reports containing information about the newly enrolled OVC who turned out to be HIV in November 2023',
      requestedby: 'System User',
      action: 'completed'
    },
 ]
 

const Report = () => {

    const customNavigate = useCustomNavigate();
   const doNavigate = (link) => {
      console.log(link);
      customNavigate(link);
   }

    const columns = useMemo(
        () => [
           {
              accessorKey: 'filename', 
              header: 'File Name',
              size: 150,
           },
           {
              accessorKey: 'type',
              header: 'Type',
              size: 100,
           },
           {
              accessorKey: 'size', 
              header: 'Size',
              size: 100,
           },
           {
              accessorKey: 'description',
              header: 'Description',
              size: 250,
           },
           {
            accessorKey: 'requestedby',
            header: 'Requested By:',
            size: 150,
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

     const ExtraComponents = () => {
      return (
         <div>
            <Filter />
            <SearchBar />
         </div>
      )
     }
    return(
       <>
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               data={report}
               tableHeader={'Reports'}
               extraComponents={<ExtraComponents />}
            />
         </Box>
       </>
        
    )
}

export default Report;