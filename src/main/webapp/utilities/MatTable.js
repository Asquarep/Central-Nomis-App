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
import { Box, Button } from '@mui/material';
import FileDownloadIcon from '@mui/icons-material/FileDownload';
import { mkConfig, generateCsv, download } from 'export-to-csv'; 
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
    customRightButton=false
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
        // initialState: { showColumnFilters: false, showGlobalFilter: true },
        muiTableHeadRowProps: {
            sx: {
                fontWeight: 'bold',
                fontSize: '14px',
                bgcolor: "#F3F8F7"
            },
        },
        muiTableProps: {
            sx: {
                paddingX: "20px"
            }
        },
        renderTopToolbar: ({ table }) => (
            <Box
                sx={{
                    display: 'flex',
                    justifyContent: 'space-between',
                    gap: '16px',
                    padding: '20px',
                    flexWrap: 'wrap',

                }}
            >
                <Button
                    //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                    onClick={handleExportData}
                    startIcon={<FileDownloadIcon />}
                    sx={{bgcolor:'#0B795F', color:'#fff'}}
                >
                    Export Data
                </Button>
                {/* <Button
                    disabled={table.getPrePaginationRowModel().rows.length === 0}
                    //export all rows, including from the next page, (still respects filtering and sorting)
                    onClick={() =>
                        handleExportRows(table.getPrePaginationRowModel().rows)
                    }
                    startIcon={<FileDownloadIcon />}
                >
                    Export All Rows
                </Button> */}
                <Box sx={{ display: 'flex', gap: '0.5rem', alignItems: 'center' }}>
                    {/* import MRT sub-components */}
                    <MRT_GlobalFilterTextField table={table} />
                    <MRT_ToggleFiltersButton table={table} />
                    <MRT_ToggleDensePaddingButton table={table} />
                    <MRT_ShowHideColumnsButton table={table} />
                    <MRT_ToggleFullScreenButton table={table} />
                </Box>
                {customRightButton ? (<Button
                    //export all data that is currently in the table (ignore pagination, sorting, filtering, etc.)
                    onClick={customRightButtonCallBackFunction}
                    startIcon={customRightButtonIcon}
                    sx={customRightButtonStyles}
                >
                    {customRightButtonText}
                </Button>) : <Box width={'120px'}></Box>}
            </Box>
            
        ),
    });

    return <MaterialReactTable table={table} />;
};

export default MatTable;
