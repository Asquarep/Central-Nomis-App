import React, {memo,Fragment} from 'react'
import { Row,Col,Container} from 'react-bootstrap'
import { Link } from 'react-router-dom'
//img
import topHeader from '../../../../assets/images/dashboard/top-header.png'
import topHeader1 from '../../../../assets/images/dashboard/top-header1.png'
import topHeader2 from '../../../../assets/images/dashboard/top-header2.png'
import topHeader3 from '../../../../assets/images/dashboard/top-header3.png'
import topHeader4 from '../../../../assets/images/dashboard/top-header4.png'
import topHeader5 from '../../../../assets/images/dashboard/top-header5.png'


const SubHeader = memo((props) => {


    return (
      <Fragment>
        <div
          className="iq-navbar-header"
          style={{ height: "100px", 
            // backgroundColor: "#0C795E"
            backgroundColor: "red"
           }}
        >
          <Container fluid className="iq-container">
            <Row>
              <Col md="12">
                <div className="d-flex justify-content-between flex-wrap">
                  <div>
                    <h1>Hello John!</h1>
                  </div>
                </div>
              </Col>
            </Row>
          </Container>
       
        </div>
      </Fragment>
    );
})

export default SubHeader
