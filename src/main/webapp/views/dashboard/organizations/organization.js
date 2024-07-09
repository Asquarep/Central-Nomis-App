import React, { useMemo } from 'react'


import { Box, Typography } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MoreVertOutlinedIcon from '@mui/icons-material/MoreVertOutlined';
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined';
import MatTablePage from '../../../utilities/MatTablePage'
import useCustomNavigate from '../../../utilities/useCustomNavigate'


const organizations = [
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


const Organization = () => {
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
   return (
      <>
         <Box sx={{ paddingY: '20px' }}>
            <MatTablePage
               columns={columns}
               data={organizations}
               customRightButton={true}
               customRightButtonIcon={<AddOutlinedIcon />}
               customRightButtonStyles={{ bgcolor: '#0B795F', color: '#fff' }}
               customRightButtonText={'New Organization'}
               tableHeader={'Organizations'}
               customRightButtonCallBackFunction={(e)=>doNavigate('/new-organization')}
               extraComponents={false}
            />
         </Box>
      </>
   )

}

export default Organization;