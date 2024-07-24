import { useMemo } from 'react';
import {
    MRT_GlobalFilterTextField,
    MRT_ShowHideColumnsButton,
    MRT_ToggleDensePaddingButton,
    MRT_ToggleFiltersButton,
    MRT_ToggleFullScreenButton,
    MaterialReactTable,
    useMaterialReactTable,
} from 'material-react-table';
import { Box, Button, MenuItem, Typography } from '@mui/material';
import FileDownloadIcon from '@mui/icons-material/FileDownload';
import ArrowBackIosNewOutlinedIcon from '@mui/icons-material/ArrowBackIosNewOutlined';
import { mkConfig, generateCsv, download } from 'export-to-csv';
import { Card, Col, Row } from 'react-bootstrap';

//nested data is ok, see accessorKeys in ColumnDef below
// const data = [
//   {
//     name: {
//       firstName: 'John',
//       lastName: 'Doe',
//     },
//     address: '261 Erdman Ford',
//     city: 'East Daphne',
//     state: 'Kentucky',
//   },
//   {
//     name: {
//       firstName: 'Jane',
//       lastName: 'Doe',
//     },
//     address: '769 Dominic Grove',
//     city: 'Columbus',
//     state: 'Ohio',
//   },
//   {
//     name: {
//       firstName: 'Joe',
//       lastName: 'Doe',
//     },
//     address: '566 Brakus Inlet',
//     city: 'South Linda',
//     state: 'West Virginia',
//   },
//   {
//     name: {
//       firstName: 'Kevin',
//       lastName: 'Vandy',
//     },
//     address: '722 Emie Stream',
//     city: 'Lincoln',
//     state: 'Nebraska',
//   },
//   {
//     name: {
//       firstName: 'Joshua',
//       lastName: 'Rolluffs',
//     },
//     address: '32188 Larkin Turnpike',
//     city: 'Charleston',
//     state: 'South Carolina',
//   },
// ];

const MatTable = ({ columns = [], data = [],
    customRightButtonIcon, customRightButtonStyles,
    customRightButtonText, customRightButtonCallBackFunction,
    customRightButton = false,
    showBackButton = false,
    backButtonCallBackFunction = () => { },
    tableHeader = 'Enter Table Header',
    extraComponents = (<></>),
    actionMenuItems = []
}) => {

    const csvConfig = mkConfig({
        fieldSeparator: ',',
        decimalSeparator: '.',
        useKeysAsHeaders: true,
    });

    const handleExportRows = (rows) => {
        const rowData = rows.map((row) => row.original);
        const csv = generateCsv(csvConfig)(rowData);
        download(csvConfig)(csv);
    };

    const handleExportData = () => {
        const csv = generateCsv(csvConfig)(data);
        download(csvConfig)(csv);
    };

    const table = useMaterialReactTable({
        columns,
        data, //data must be memoized or stable (useState, useMemo, defined outside of this component, etc.)
        initialState: { showColumnFilters: false, showGlobalFilter: true },
        muiTableHeadRowProps: {
            sx: {
                fontWeight: 'bold',
                fontSize: '14px',
                bgcolor: "#F3F8F7",
                boxShadow: 0,
                borderRadius: 'none',
                shadow: 'none'

            },
        },
        muiTableProps: {
            sx: {
                paddingX: "20px",
                boxShadow: 0,
                borderRadius: 'none',
                shadow: 'none'

            }
        },
        renderTopToolbar: ({ table }) => (
            <Box>

                <Box sx={{marginX:'20px', marginY:'10px'}} className="header-title">
                    <h4 className="card-title">{tableHeader}</h4>
                </Box>
                {extraComponents}
                <Box
                    sx={{
                        display: 'flex',
                        justifyContent: 'space-between',
                        gap: '5px',
                        padding: '20px',
                        flexWrap: 'wrap',
                        shadow: 'none'


                    }}
                    style={{
                        boxShadow: 'none',
                        borderRadius: '0',
                        bgcolor: 'red'
                    }}
                >
                    {showBackButton ? (<Box onClick={backButtonCallBackFunction} sx={{ boxShadow: 'none', display: "flex", justifyContent: "flex-start", marginX: "10px", cursor: 'pointer' }}>
                        <ArrowBackIosNewOutlinedIcon />
                        <Typography fontWeight={600}>
                            Back
                        </Typography>
                    </Box>) : (<Box width={'120px'}></Box>)}
                    <Box sx={{ display: 'flex', gap: '0.1rem', alignItems: 'center' }}>
                        {/* import MRT sub-components */}
                        <MRT_GlobalFilterTextField table={table} />
                        <MRT_ToggleFiltersButton table={table} />
                        <MRT_ToggleDensePaddingButton table={table} />
                        <MRT_ShowHideColumnsButton table={table} />
                        <MRT_ToggleFullScreenButton table={table} />
                    </Box>
                    <Box sx={{ display: "", justifyContent: "flex-start", alignItems: "center" }}>
                        {customRightButton ? (<Button
                            //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                            onClick={customRightButtonCallBackFunction}
                            startIcon={customRightButtonIcon}
                            sx={customRightButtonStyles}
                        >
                            {customRightButtonText}
                        </Button>) : <Box width={'120px'}></Box>}
                        <Button
                            //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                            onClick={handleExportData}
                            startIcon={<FileDownloadIcon />}
                            sx={{ bgcolor: '#0B795F', color: '#fff', marginX: '20px' }}
                        >
                            Download 
                        </Button>
                    </Box>

                </Box>
            </Box>

        ),
        enableRowActions: true,
        positionActionsColumn: 'last',
        renderRowActionMenuItems: ({ row }) => (
            actionMenuItems.map((each, index)=> (
                <MenuItem sx={{display:'flex', alignItems:'center'}} id={`${each}: ${index}`} key={`${each}: ${index}`} onClick={() => each.handleClick(row.original)}>
                    <span style={{marginRight:'10px'}}>{each.icon}</span>
                    <span>{each.display}</span>
                </MenuItem>
            ))
        )
    });

    return (

        <MaterialReactTable table={table} />
    );
};

export default MatTable;
