import React, { useMemo } from 'react'
import {Row,Col,Image, Button} from 'react-bootstrap'
import {Link} from 'react-router-dom'
import Card from '../../../components/Card'
import MaterialTable from 'material-table'

// img
import shap1 from '../../../assets/images/shapes/01.png'
import shap2 from '../../../assets/images/shapes/02.png'
import shap3 from '../../../assets/images/shapes/03.png'
import shap4 from '../../../assets/images/shapes/04.png'
import shap5 from '../../../assets/images/shapes/05.png'
import shap6 from '../../../assets/images/shapes/06.png'
import { Box, FormControl, Input, InputLabel, MenuItem, Select, Typography } from '@mui/material';
import AddOutlinedIcon from '@mui/icons-material/AddOutlined';
import MoreVertOutlinedIcon from '@mui/icons-material/MoreVertOutlined';
import MatTable from '../../../utilities/MatTable'


const userlist = [
   {
      img: `${shap1}`,
      firstName: 'Anna',
      lastName: 'Sthesia',
      phone: '(760) 756 7568',
      username: 'annasthesia@gmail.com',
      role: 'Administrator',
      status: 'Enabled',
      company: 'Acme Corporation',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap2}`,
      firstName: 'Brock',
      lastName: 'Lee',
      phone: '+62 5689 458 658',
      username: 'brocklee@gmail.com',
      role: 'Data.Fi',
      status: 'Enabled',
      company: 'Soylent Corp',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap3}`,
      firstName: 'Dan',
      lastName: 'Druff',
      phone: '+55 6523 456 856',
      username: 'dandruff@gmail.com',
      role: 'USAID',
      status: 'Disabled',
      company: 'Acme Corporation',
      joindate: '2019/12/01',
      color: 'bg-danger'
   }, 
   {
      img: `${shap4}`,
      firstName: 'Hans',
      lastName: 'Olo',
      phone: '+91 2586 253 125',
      username: 'hansolo@gmail.com',
      role: 'CDC',
      status: 'Enabled',
      company: 'Vehement Capital',
      joindate: '2019/12/01', 
      color: 'bg-danger'
   },
   {
      img: `${shap5}`,
      firstName: 'Lynn Guini',
      lastName: 'Sthesia',
      phone: '+27 2563 456 589',
      username: 'lynnguini@gmail.com',
      role: 'FMWA',
      status: 'Enabled',
      company: 'Massive Dynamic',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap6}`,
      firstName: 'Eric',
      lastName: 'Shun',
      phone: '+55 25685 256 589',
      username: 'ericshun@gmail.com',
      role: 'Implementing Partner',
      status: 'Disabled',
      company: 'Globex Corporation',
      joindate: '2019/12/01',
      color: 'bg-danger'
   },
   {
      img: `${shap3}`,
      firstName: 'aaron',
      lastName: 'ottix',
      phone: '(760) 756 7568',
      username: 'budwiser@ymail.com',
      role: 'CBO',
      status: 'Enabled',
      company: 'Acme Corporation',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap5}`,
      firstName: 'Marge',
      lastName: 'Arita',
      phone: '+27 5625 456 589',
      username: 'margearita@gmail.com',
      role: 'CBO',
      status: 'Enabled',
      company: 'Vehement Capital',
      joindate: '2019/12/01',
      color: 'bg-primary'
   },
   {
      img: `${shap2}`,
      firstName: 'Bill',
      lastName: 'Dabear',
      phone: '+55 2563 456 589',
      username: 'billdabear@gmail.com',
      role: 'USAID',
      status: 'Enabled',
      company: 'Massive Dynamic',
      joindate: '2019/12/01',
      color: 'bg-primary'
   }
]


const UserList =() =>{
   
const columns = useMemo(
   () => [
     {
       accessorKey: 'firstName', //access nested data with dot notation
       header: 'First Name',
       size: 150,
     },
     {
       accessorKey: 'lastName',
       header: 'Last Name',
       size: 150,
     },
     {
       accessorKey: 'username', //normal accessorKey
       header: 'UserName',
       size: 200,
     },
     {
       accessorKey: 'role',
       header: 'User Group',
       size: 150,
     },
     {
       accessorKey: 'status',
       header: 'Status',
       size: 150,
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
         <MoreVertOutlinedIcon />
       ),
     },
   ],
   [],
 );
  return(
     <>
       <div>
         <Row>
            <Col sm="12">
               <Card>
                  <Card.Header className="d-flex justify-content-between">
                     <div className="header-title">
                        <h4 className="card-title">User Management</h4>
                     </div>
                  </Card.Header>
                  {/* <div style={{display: 'flex', justifyContent:'space-between', alignContent:'center'}}>
                     <div style={{ marginLeft: 'auto', height:"30px", display: 'flex', justifyContent:'center', alignContent:'center'}}>
                        <SearchBar placeholder="Search User" style={{border: '2px solid #d9d7d7'}} />
                     </div>
                     <div style={{ marginLeft: 'auto', display: 'flex', width:"240px", paddingRight:"20px", justifyContent:'space-between', alignContent:'center'}}>
                          <FormControl fullWidth style={{width:"100px"}}>
                             <InputLabel id="demo-simple-select-label">Filter</InputLabel>
                             <Select
                                labelId="demo-simple-select-label"
                                id="demo-simple-select"
                                placeholder='Filter'
                                IconComponent={() =>{}}
                                label="Filter"
                             >
                                <MenuItem value={1}>Option 1</MenuItem>
                                <MenuItem value={2}>Option 2</MenuItem>
                                <MenuItem value={3}>Option 3</MenuItem>
                             </Select>
                          </FormControl>
                          <Button variant="primary" style={{backgroundColor:'#0C795E', display:'flex', justifyContent:'space-around'}}>
                           <BsPlus/>
                           <Typography>Add User</Typography>
                           </Button>
                     </div>

                  </div> */}
                  <Card.Body className="px-0">
                     {/* <div className="table-responsive">
                        <table id="user-list-table" className="table" role="grid" data-toggle="data-table">
                           <thead>
                              <tr className="ligth">
                                 <th>First Name</th>
                                 <th>Last Name</th>
                                 <th>Username</th>
                                 <th>User Role</th>
                                 <th>Status</th>
                                 <th min-width= "100px">Action</th>
                              </tr>
                           </thead>
                           <tbody>
                           { 
                              userlist.map((item,idx) => (
                              <tr key={idx}>
                                 <td>{item.firstName}</td>
                                 <td>{item.lastName}</td>
                                 <td>{item.email}</td>
                                 <td>{item.role}</td>
                                 <td><span className={`badge ${item.color}`}>{item.status}</span></td>
                                 <td>
                                    <div>

                                    </div>
                                 </td>
                              </tr>))}
                           </tbody>
                        </table>
                     </div> */}
                     <MatTable 
                        columns={columns} 
                        data={userlist} 
                        customRightButton={true}
                        customRightButtonIcon={<AddOutlinedIcon/>}
                        customRightButtonStyles={{bgcolor:'#0B795F', color:'#fff'}}
                        customRightButtonText={'Add User'}
                      />
                  </Card.Body>
               </Card>
            </Col>
         </Row>
      </div>
     </>
  )

}

export default UserList;