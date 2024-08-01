import React, { useState } from "react";
import { Row, Col, Image, Form, Button, FormControl } from "react-bootstrap";
import { useNavigate } from "react-router-dom";
import Card from "../../../components/Card";

import coat from "../../../assets/images/coat3.png";
import { apiHelper } from "../../../apiHelpers/apiHelper";
import { url } from "../../../api";
import { toast } from "react-toastify";

const VerifyMfaPage = () => {
  const navigate = useNavigate();


  const [otp, setOtp] = useState(["", "", "", ""]);

  const handleChange = (e, index) => {
    const value = e.target.value;
    const newOtp = [...otp];

    if (/^[0-9]$/.test(value) || value === "") {
      newOtp[index] = value;
      setOtp(newOtp);

      // This focus on the next input box if a number is entered
      if (value && index < 3) {
        document.getElementById(`otp-input-${index + 1}`).focus();
      }
    }
  };

    // This navigate to the dashboard after checking if the input box is not empty and is equal 4
    const handleConfirm = () => {
        const isOtpComplete = otp.every(val => val !== "") && otp.length === 4;
        const otpToSend = otp.join('')
  
        if (isOtpComplete) {
          apiHelper.getResource(`${url}activate-account/${otpToSend}`)
          .then((res) => {
              const token = res.token
              localStorage.setItem('jwt', token);
            navigate("/dashboard");
          })
        } else {
          toast.error("Token length should be 4 digit long.");
        }
      };
    const handleCancel = () => {
      navigate("/auth/sign-in");
    };
    

  const handleKeyDown = (e, index) => {
    if (e.key === "Backspace") {
      e.preventDefault();
      const newOtp = [...otp];
      newOtp[index] = "";
      setOtp(newOtp);

      // Focus the previous input box if available
      if (index > 0) {
        document.getElementById(`otp-input-${index - 1}`).focus();
      }
    }
  };

  return (
    <>
      <section className="login-content">
        <Row className="m-0 align-items-center bg-white vh-100">
          <Col md="6">
            <Row className="justify-content-center">
              <Col md="8">
                <Card className="card-transparent shadow-none d-flex justify-content-center mb-0">
                  <Card.Body className="">
                    {/* <div
                      className="text-center mb-5"
                      style={{
                        border: "1px solid green",
                        display: "inline-block",
                        padding: "10px",
                        borderRadius: "8px",
                      }}
                    >
                      <h4
                        className="mb-2"
                        style={{ color: "green", fontSize: "1.3rem" }}
                      >
                        Nomis
                      </h4>
                      <p
                        className="mb-0"
                        style={{ color: "green", fontSize: "0.6rem" }}
                      >
                        National OVC Management Information System
                      </p>
                    </div> */}
                    <h2 className="cnf-mail mb-1 text-center">
                      Multi-Factor Authentication
                    </h2>
                    <p className="cnf-mail mb-4 text-center">
                      We have sent you a code to your email
                    </p>
                    <Form>
                      {/* <Row className="mb-3" style={{ gap: "0.5rem" }}>
                        {[0, 1, 2, 3].map((index) => (
                          <Col key={index}>
                            <Form.Control
                              type="text"
                              maxLength="1"
                              pattern="\d*"
                              // className="text-center"
                              style={{
                                fontSize: "2rem",
                                height: "3rem",
                                width: "2rem",
                                border: "2px solid green",
                              }}
                              ref={(el) => (inputsRef.current[index] = el)}
                              onInput={(e) => handleInput(e, index)}
                            />
                          </Col>
                        ))}
                      </Row> */}
                      <Row className="justify-content-center mb-3 text-center flex-nowrap">
                        {otp.map((value, index) => (
                          <Col
                            key={index}
                            className="px-1 d-flex justify-content-center"
                          >
                            <FormControl
                              type="text"
                              maxLength="1"
                              id={`otp-input-${index}`}
                              style={{
                                width: "50px",
                                height: "50px",
                                textAlign: "center",
                                padding: "10px",
                                fontSize: "18px",
                                border: "2px solid green",
                              }}
                              value={value}
                              onChange={(e) => handleChange(e, index)}
                              onKeyDown={(e) => handleKeyDown(e, index)}
                            />
                          </Col>
                        ))}
                      </Row>
                      <Row className="mb-4 text-start">
                        <div className="mx-auto" style={{ textAlign: "start" }}>
                          <span style={{ fontSize: "14px" }}>
                            Didn't get a code?{" "}
                          </span>
                          <Button
                            variant="link"
                            className="p-0"
                            style={{
                              textDecoration: "underline",
                              color: "inherit",
                              display: "inline",
                              padding: 0,
                              border: "none",
                              background: "none",
                              fontSize: "14px",
                            }}
                          >
                            Click to resend.
                          </Button>
                        </div>
                      </Row>
                      <Row
                        className=" justify-content-center"
                        style={{ textAlign: "center" }}
                      >
                        <Col xs="12" md="6" className="mb-2 mb-md-0 px-2">
                          <Button
                            variant="outline-success"
                            style={{ width: "100%", borderRadius: "8px" }}
                            onClick={handleCancel} 
                          >
                            Cancel
                          </Button>
                        </Col>
                        <Col className="px-2" xs="12" md="6">
                          <Button
                            variant="success"
                            style={{ width: "100%", borderRadius: "8px" }}
                            onClick={handleConfirm} 
                          >
                            Confirm
                          </Button>
                        </Col>
                      </Row>
                    </Form>
                  </Card.Body>
                </Card>
              </Col>
            </Row>
          </Col>
          <Col
            md="6"
            className="d-md-block d-none p-0 mt-n1 vh-100 overflow-hidden"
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
            <p className="mb-2 mt-5 text-center" style={{ color: "#fff" }}>
              National OVC Management Information System
            </p>
          </Col>
        </Row>
      </section>
    </>
  );
};

export default VerifyMfaPage;
