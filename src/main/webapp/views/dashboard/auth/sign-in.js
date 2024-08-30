import React, { useState } from "react";
import { Row, Col, Image, Form, Button } from "react-bootstrap";
import Card from "../../../components/Card";

import coat from "../../../assets/images/coat3.png";
import useCustomNavigate from "../../../utilities/useCustomNavigate";
import { authentication } from "../../../apiHelpers/authentication";
import { useDispatch } from "react-redux";
import * as ACTION_TYPES from "../../../utilities/ACTION_TYPES"
import { SAVE_USER } from "../../../utilities/ACTION_TYPES";

const SignIn = () => {
  const [userData, setUserData] = useState();
  const customNavigate = useCustomNavigate()
  const doNavigate = (link) => {
    customNavigate(link)
  }

  const dispatch = useDispatch()


  const handleSubmit = () => {
    authentication.login(userData, true)
    .then((loginResponse) => {
      if (loginResponse.isVerified === false) {
        doNavigate("../verify-page");
        return;
      } 
      
      if(loginResponse.mfaenabled === true) {
        doNavigate("../mfa-verify");
      } else {
        doNavigate("../dashboard");
      }

      dispatch({
        type: SAVE_USER,
        payload: loginResponse.user
    });
    // console.log(loginResponse);


    }).catch((error) => {

    })
  }

  const handleChange = (e) => {
    setUserData({ ...userData, [e.target.name]: e.target.value })
  }
  return (
    <>
      <section className="login-content">
        <Row className="m-0 align-items-center bg-white vh-100">
          <Col md="6">
            <Row className="justify-content-center">
              <Col md="10">
                <Card className="card-transparent shadow-none d-flex justify-content-center mb-0 auth-card">
                  <Card.Body>
                    <h2 className="mb-2 text-center">
                      Sign in to your account
                    </h2>
                    <Form>
                      <Row>
                        <Col lg="12">
                          <Form.Group className="form-group">
                            <Form.Label htmlFor="email" className="">
                              Email
                            </Form.Label>
                            <Form.Control
                              name="email"
                              type="email"
                              className=""
                              id="email"
                              aria-describedby="email"
                              placeholder=" "
                              onChange={handleChange}
                            />
                          </Form.Group>
                        </Col>
                        <Col lg="12" className="">
                          <Form.Group className="form-group">
                            <Form.Label htmlFor="password" className="">
                              Password
                            </Form.Label>
                            <Form.Control
                              name="password"
                              type="password"
                              className=""
                              id="password"
                              aria-describedby="password"
                              placeholder=" "
                              onChange={handleChange}
                            />
                          </Form.Group>
                        </Col>
                      </Row>
                      <div className="d-grid gap-2">
                        <Button
                          variant="secondary"
                          style={{ backgroundColor: "#0C795E" }}
                          size="lg"
                          onClick={handleSubmit}
                        >
                          Enter
                        </Button>
                      </div>
                    </Form>
                  </Card.Body>
                </Card>
              </Col>
            </Row>
          </Col>
          <Col
            md="6"
            className="d-md-block d-none  p-0 mt-n1 vh-100 overflow-hidden"
            style={{ backgroundColor: "#0C795E" }}
          >
            <Col md={{ span: 4, offset: 4 }} className="mt-5 pt-5">
              <Image
                src={coat}
                className="mt-5 pt-5"
                style={{ backgroundColor: "#0C795E" }}
                height={250}
                width={250}
              />
            </Col>
            <Col
              md={{ span: 4, offset: 4 }}
              className="pt-1"
              style={{ color: "#fff" }}
            >
              <h2 className="mb-2 text-center" style={{ color: "#fff" }}>
                NOMIS
              </h2>
              <p className="mb-2 text-center" style={{ color: "#fff" }}>
                CENTRAL
              </p>
            </Col>
            {/* <Image  className="Image-fluid gradient-main animated-scaleX" alt="images" /> */}
            <p className="mb-2 mt-5 text-center" style={{ color: "#fff" }}>
              National OVC Management Information System
            </p>
          </Col>
        </Row>
      </section>
    </>
  );
};

export default SignIn;
