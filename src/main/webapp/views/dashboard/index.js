import React, { useEffect, memo, Fragment, useState } from "react";
import { Row, Col, Dropdown, Button } from "react-bootstrap";
import { Link } from "react-router-dom";
import IconButton from "@mui/material/IconButton";
import Menu from "@mui/material/Menu";
import MenuItem from "@mui/material/MenuItem";
import MoreVertIcon from "@mui/icons-material/MoreVert";

//circular
import Circularprogressbar from "../../components/circularprogressbar.js";

// AOS
import AOS from "aos";
import "aos";
import "../../../../../node_modules/aos/dist/aos.css";
//apexcharts
import Chart from "react-apexcharts";
import ApexCharts from "react-apexcharts";

//swiper
import { Swiper, SwiperSlide } from "swiper/react";
import SwiperCore, { Navigation } from "swiper";
import Highcharts from "highcharts";
import HighchartsReact from "highcharts-react-official";

// Import Swiper styles
import "swiper/swiper-bundle.min.css";
// import 'swiper/components/navigation/navigation.scss';

//progressbar
import Progress from "../../components/progress.js";
//img
import shapes1 from "../../assets/images/shapes/01.png";
import shapes2 from "../../assets/images/shapes/02.png";
import shapes3 from "../../assets/images/shapes/03.png";
import shapes4 from "../../assets/images/shapes/04.png";
import shapes5 from "../../assets/images/shapes/05.png";

//Count-up
import CountUp from "react-countup";

// Redux Selector / Action
import { useSelector } from "react-redux";

// Import selectors & action from setting store
import * as SettingSelector from "../../store/setting/selectors";
import GroupsIcon from "@mui/icons-material/Groups";

// install Swiper modules
SwiperCore.use([Navigation]);

const Index = memo((props) => {
  useSelector(SettingSelector.theme_color);

  const getVariableColor = () => {
    let prefix =
      getComputedStyle(document.body).getPropertyValue("--prefix") || "bs-";
    if (prefix) {
      prefix = prefix.trim();
    }
    const color1 = getComputedStyle(document.body).getPropertyValue(
      `--${prefix}primary`
    );
    const color2 = getComputedStyle(document.body).getPropertyValue(
      `--${prefix}info`
    );
    const color3 = getComputedStyle(document.body).getPropertyValue(
      `--${prefix}primary-tint-20`
    );
    const color4 = getComputedStyle(document.body).getPropertyValue(
      `--${prefix}warning`
    );
    return {
      primary: color1.trim(),
      info: color2.trim(),
      warning: color4.trim(),
      primary_light: color3.trim(),
    };
  };
  const variableColors = getVariableColor();

  const colors = [variableColors.primary, variableColors.info];
  useEffect(() => {
    return () => colors;
  });

  useEffect(() => {
    AOS.init({
      startEvent: "DOMContentLoaded",
      disable: function () {
        var maxWidth = 996;
        return window.innerWidth < maxWidth;
      },
      throttleDelay: 10,
      once: true,
      duration: 700,
      offset: 10,
    });
  });
  const chart1 = {
    options: {
      chart: {
        fontFamily:
          '"Inter", sans-serif, "Apple Color Emoji", "Segoe UI Emoji", "Segoe UI Symbol", "Noto Color Emoji"',
        toolbar: {
          show: false,
        },
        sparkline: {
          enabled: false,
        },
      },
      colors: colors,
      dataLabels: {
        enabled: false,
      },
      stroke: {
        curve: "smooth",
        width: 3,
      },
      yaxis: {
        show: true,
        labels: {
          show: true,
          minWidth: 19,
          maxWidth: 19,
          style: {
            colors: "#8A92A6",
          },
          offsetX: -5,
        },
      },
      legend: {
        show: false,
      },
      xaxis: {
        labels: {
          minHeight: 22,
          maxHeight: 22,
          show: true,
          style: {
            colors: "#8A92A6",
          },
        },
        lines: {
          show: false, //or just here to disable only x axis grids
        },
        categories: ["Jan", "Feb", "Mar", "Apr", "Jun", "Jul", "Aug"],
      },
      grid: {
        show: false,
      },
      fill: {
        type: "gradient",
        gradient: {
          shade: "dark",
          type: "vertical",
          shadeIntensity: 0,
          gradientToColors: undefined, // optional, if not defined - uses the shades of same color in series
          inverseColors: true,
          opacityFrom: 0.4,
          opacityTo: 0.1,
          stops: [0, 50, 80],
          colors: colors,
        },
      },
      tooltip: {
        enabled: true,
      },
    },
    series: [
      {
        name: "total",
        data: [94, 80, 94, 80, 94, 80, 94],
      },
      {
        name: "pipline",
        data: [72, 60, 84, 60, 74, 60, 78],
      },
    ],
  };

  const options = {
    chart: {
      type: "column",
      marginTop: 100,
      events: {
        load() {
          const chart = this;
          // Create the dropdown container
          const dropdownContainer = document.createElement("div");
          dropdownContainer.id = "dropdownContainer";
          // Position the dropdown container
          Object.assign(dropdownContainer.style, {
            position: "absolute",
            top: "20px",
            right: "20px",
            zIndex: "1000",
          });
          // Append the dropdown container to the chart container
          chart.container.parentNode.appendChild(dropdownContainer);
        },
      },
    },
    title: {
      text: "VC Enrollment",
      align: "left",
    },
    subtitle: {
      text: "Showing the VC enrollment data over a given time period",
      align: "left",
    },
    xAxis: {
      categories: [
        "Jan",
        "Feb",
        "Mar",
        "Apr",
        "May",
        "Jun",
        "Jul",
        "Aug",
        "Sep",
        "Oct",
        "Nov",
        "Dec",
      ],
    },
    yAxis: {
      min: 0,
      max: 800,
      tickInterval: 200,
      title: {
        text: null,
      },
      stackLabels: {
        enabled: true,
      },
    },
    tooltip: {
      headerFormat: "<b>{point.x}</b><br/>",
      pointFormat: "{series.name}: {point.y}<br/>Total: {point.stackTotal}",
    },
    plotOptions: {
      column: {
        stacking: "normal",
        dataLabels: {
          enabled: true,
        },
      },
    },
    series: [
      {
        name: "VC'S Enrolled",
        data: [550, 700, 19, 10, 300, 100, 480, 68, 260, 704, 96, 108],
      },
      {
        name: "VC HIV Positive",
        data: [200, 8, 50, 120, 60, 80, 30, 50, 69, 25, 87, 39],
      },
      {
        name: "VC Linked to treatment",
        data: [20, 100, 120, 30, 20, 49, 30, 56, 29, 27, 79, 90],
      },
    ],
  };

  // second chart
  const option = ["0-4 years", "5-9 years", "10-14 years", "15-20 years"];

  const ITEM_HEIGHT = 48;

  const [anchorEl, setAnchorEl] = useState(null);
  const open = Boolean(anchorEl);

  const handleClick = (event) => {
    setAnchorEl(event.currentTarget);
  };

  const handleClose = () => {
    setAnchorEl(null);
  };

  const chartData = {
    series: [44, 55, 41, 17],
    options: {
      chart: {
        type: "donut",
        width: 400,
      },
      labels: ["0-4 years", "5-9 years", "10-14 years", "15-20 years"],
      plotOptions: {
        pie: {
          offsetY: 0,
        },
      },
      dataLabels: {
        enabled: true,
        formatter: function (val, opts) {
          return Math.round(val) + "%";
        },
        style: {
          fontSize: "14px",
          fontFamily: "Helvetica, Arial, sans-serif",
          fontWeight: "bold",
        },
      },
      legend: {
        show: true,
        position: "bottom",
        horizontalAlign: "center",
      },
    },
  };

  // const data = {
  //   labels: ["Red", "Blue", "Yellow"],
  //   datasets: [
  //     {
  //       data: [300, 50, 100],
  //       backgroundColor: ["#FF6384", "#36A2EB", "#FFCE56"],
  //       hoverBackgroundColor: ["#FF6384", "#36A2EB", "#FFCE56"],
  //     },
  //   ],
  // };

  //All chart2
  const option2 = {
    chart: {
      type: "column",
    },
    title: {
      text: "Nomis Data Sync",
      align: "left",
    },
    subtitle: {
      text: "Summary of the data sync from CBOs per given time period",
      align: "left",
    },
    xAxis: {
      categories: ["Mon", "Tue", "Wed", "Thu", "Fri", "Sat", "Sun"],
      crosshair: true,
      accessibility: {
        description: "Countries",
      },
    },
    yAxis: {
      min: 0,
      max: 100,
      tickInterval: 20,
      labels: {
        format: "{value}%",
      },
      title: {
        text: null,
      },
    },
    tooltip: {
      valueSuffix: " (1000 MT)",
    },
    plotOptions: {
      column: {
        pointPadding: 0.2,
        borderWidth: 0,
      },
    },
    series: [
      {
        name: "Expected data",
        data: [30, 50, 10, 30, 50, 14],
      },
      {
        name: "Uploaded data",
        data: [54, 13, 50, 10, 80, 70],
      },
    ],
  };

  const chartData1 = {
    series: [44, 55],
    options: {
      chart: {
        type: "donut",
        width: 400,
      },
      labels: ["Male", "Female"],
      plotOptions: {
        pie: {
          offsetY: 0,
        },
      },
      dataLabels: {
        enabled: true,
        formatter: function (val, opts) {
          return Math.round(val) + "%";
        },
        style: {
          fontSize: "14px",
          fontFamily: "Helvetica, Arial, sans-serif",
          fontWeight: "bold",
        },
      },
      legend: {
        show: true,
        position: "bottom",
        horizontalAlign: "center",
      },
    },
  };

  // All chart three

  const option3 = {
    chart: {
      type: "bar",
      height: 350,
      toolbar: {
        show: false,
      },
    },
    plotOptions: {
      bar: {
        horizontal: true,
        barHeight: "80%",
        distributed: true,
        dataLabels: {
          position: "bottom",
        },
      },
    },
    dataLabels: {
      enabled: false,
    },
    xaxis: {
      categories: ["uploaded", "Synced", "Erroneous"],
    },
  };

  const series3 = [
    {
      data: [20, 40, 100],
    },
  ];

  const option4 = {
    chart: {
      type: "bar",
      height: 350,
      toolbar: {
        show: false,
      },
    },
    plotOptions: {
      bar: {
        horizontal: true,
        barHeight: "80%",
        distributed: true,
        dataLabels: {
          position: "bottom",
        },
      },
    },
    dataLabels: {
      enabled: false,
    },
    xaxis: {
      categories: ["uploaded", "Synced", "Erroneous"],
    },
  };

  const series4 = [
    {
      data: [20, 40, 100],
    },
  ];

  return (
    <Fragment>
      <Row>
        <Col md="12" lg="12">
          <Row className="row-cols-1 full">
            <div
              className="overflow-hidden d-slider1"
              style={{width:'100%', backgroundColor: ''}}
              data-aos="fade-up"
              data-aos-delay="800"
            >
              <div className="p-0 m-0 mb-2 d-flex flex-wrap justify-content-between"
              // style={{width:'100%', backgroundColor: '', display:"flex", }}
              >
                <div className="d-flex" style={{ flexWrap:'wrap', display:"flex", justifyContent: 'space-between', width:'100%', backgroundColor: ''}}>
                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "200px",
                      height: "auto",
                      padding: 0,
                      marginTop: "30px",
                    }}
                  >
                    <div
                      className="card-body"
                      style={{
                        display: "flex",
                        flexDirection: "column",
                        margin: 0,
                      }}
                    >
                      <div
                        className="progress-detail"
                        style={{ textAlign: "left" }}
                      >
                        <div className="">
                          <GroupsIcon
                            style={{ fontSize: 30, alignSelf: "flex-start" }}
                          />
                          <h5 className="counter">
                            <CountUp start={20} end={40} duration={2} />
                          </h5>
                        </div>
                        <p className="" style={{ fontSize: "10px" }}>
                          Total IP
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>

                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "200px",
                      height: "auto",
                      padding: 0,
                      marginTop: "30px",
                    }}
                  >
                    <div
                      className="card-body"
                      style={{
                        display: "flex",
                        flexDirection: "column",
                        margin: 0,
                      }}
                    >
                      <GroupsIcon
                        style={{ fontSize: 30, alignSelf: "flex-start" }}
                      />
                      <div
                        className="progress-detail"
                        style={{ textAlign: "left" }}
                      >
                        <h5 className="counter">
                          <CountUp start={20} end={40} duration={2} />
                        </h5>
                        <p className="" style={{ fontSize: "10px" }}>
                          Total IP
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>

                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "200px",
                      height: "auto",
                      padding: 0,
                      marginTop: "30px",
                    }}
                  >
                    <div
                      className="card-body"
                      style={{
                        display: "flex",
                        flexDirection: "column",
                        margin: 0,
                      }}
                    >
                      <GroupsIcon
                        style={{ fontSize: 30, alignSelf: "flex-start" }}
                      />
                      <div
                        className="progress-detail"
                        style={{ textAlign: "left" }}
                      >
                        <h5 className="counter">
                          <CountUp start={20} end={40} duration={2} />
                        </h5>
                        <p className="" style={{ fontSize: "10px" }}>
                          Total IP
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>

                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "200px",
                      height: "auto",
                      padding: 0,
                      marginTop: "30px",
                    }}
                  >
                    <div
                      className="card-body"
                      style={{
                        display: "flex",
                        flexDirection: "column",
                        margin: 0,
                      }}
                    >
                      <GroupsIcon
                        style={{ fontSize: 30, alignSelf: "flex-start" }}
                      />
                      <div
                        className="progress-detail"
                        style={{ textAlign: "left" }}
                      >
                        <h5 className="counter">
                          <CountUp start={20} end={40} duration={2} />
                        </h5>
                        <p className="" style={{ fontSize: "10px" }}>
                          Total IP
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>

                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "200px",
                      height: "auto",
                      padding: 0,
                      marginTop: "30px",
                    }}
                  >
                    <div
                      className="card-body"
                      style={{
                        display: "flex",
                        flexDirection: "column",
                        margin: 0,
                      }}
                    >
                      <GroupsIcon
                        style={{ fontSize: 30, alignSelf: "flex-start" }}
                      />
                      <div
                        className="progress-detail"
                        style={{ textAlign: "left" }}
                      >
                        <h5 className="counter">
                          <CountUp start={20} end={40} duration={2} />
                        </h5>
                        <p className="" style={{ fontSize: "10px" }}>
                          Total IP
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>
                </div>
              </div>
            </div>
          </Row>
        </Col>
        <Col md="12" lg="12">
          <Row>
            <Col md="12" xl="8">
              <div style={{ position: "relative" }}>
                <HighchartsReact highcharts={Highcharts} options={options} />
                <div
                  id="dropdownContainer"
                  style={{ position: "absolute", top: "20px", right: "20px" }}
                >
                  <Dropdown>
                    <Dropdown.Toggle
                      as={Button}
                      variant="text-gray"
                      type="button"
                      id="dropdownMenuButtonSM"
                    >
                      This Week
                    </Dropdown.Toggle>
                    <Dropdown.Menu>
                      <Dropdown.Item>This Week</Dropdown.Item>
                      <Dropdown.Item>This Month</Dropdown.Item>
                      <Dropdown.Item>This Year</Dropdown.Item>
                    </Dropdown.Menu>
                  </Dropdown>
                </div>
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" data-aos="fade-up" data-aos-delay="900">
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{ fontSize: "16px" }}>
                      Agegroup Demographics
                    </h4>
                    <p className="card-title" style={{ fontSize: "12px" }}>
                      Showing VC's by age and distribution
                    </p>
                  </div>
                  <div>
                    <IconButton
                      aria-label="more"
                      id="long-button"
                      aria-controls={open ? "long-menu" : undefined}
                      aria-expanded={open ? "true" : undefined}
                      aria-haspopup="true"
                      onClick={handleClick}
                    >
                      <MoreVertIcon />
                    </IconButton>
                    <Menu
                      id="long-menu"
                      MenuListProps={{
                        "aria-labelledby": "long-button",
                      }}
                      anchorEl={anchorEl}
                      open={open}
                      onClose={handleClose}
                      PaperProps={{
                        style: {
                          maxWidth: "10ch",
                        },
                      }}
                    >
                      {option.map((option) => (
                        <MenuItem
                          key={option}
                          selected={option === "Pyxis"}
                          onClick={handleClose}
                        >
                          {option}
                        </MenuItem>
                      ))}
                    </Menu>
                  </div>
                </div>
                <div style={{ height: "335px" }}>
                  <div className="flex-wrap d-flex align-items-center justify-content-between mt-4">
                    <Chart
                      options={chartData.options}
                      series={chartData.series}
                      type="donut"
                      // width="340"
                      style={{ width: 400 }}
                    />
                  </div>
                </div>
              </div>
            </Col>
          </Row>
        </Col>

        <Col md="12" lg="12">
          <Row>
            <Col md="12" xl="8">
              <div style={{ position: "relative" }}>
                <HighchartsReact highcharts={Highcharts} options={option2} />

                <div
                  id="dropdownContainer"
                  style={{ position: "absolute", top: "20px", right: "20px" }}
                >
                  <Dropdown>
                    <Dropdown.Toggle
                      as={Button}
                      variant="text-gray"
                      type="button"
                      id="dropdownMenuButtonSM"
                    >
                      This Week
                    </Dropdown.Toggle>
                    <Dropdown.Menu>
                      <Dropdown.Item>This Week</Dropdown.Item>
                      <Dropdown.Item>This Month</Dropdown.Item>
                      <Dropdown.Item>This Year</Dropdown.Item>
                    </Dropdown.Menu>
                  </Dropdown>
                </div>
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" data-aos="fade-up" data-aos-delay="900">
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{ fontSize: "16px" }}>
                      Agegroup Demographics
                    </h4>
                    <p className="card-title" style={{ fontSize: "12px" }}>
                      Showing VC's by age and distribution
                    </p>
                  </div>
                  <div>
                    <IconButton
                      aria-label="more"
                      id="long-button"
                      aria-controls={open ? "long-menu" : undefined}
                      aria-expanded={open ? "true" : undefined}
                      aria-haspopup="true"
                      onClick={handleClick}
                    >
                      <MoreVertIcon />
                    </IconButton>
                    <Menu
                      id="long-menu"
                      MenuListProps={{
                        "aria-labelledby": "long-button",
                      }}
                      anchorEl={anchorEl}
                      open={open}
                      onClose={handleClose}
                      PaperProps={{
                        style: {
                          maxWidth: "10ch",
                        },
                      }}
                    >
                      {option.map((option) => (
                        <MenuItem
                          key={option}
                          selected={option === "Pyxis"}
                          onClick={handleClose}
                        >
                          {option}
                        </MenuItem>
                      ))}
                    </Menu>
                  </div>
                </div>
                <div style={{ height: "335px" }}>
                  <div className="flex-wrap d-flex align-items-center justify-content-between mt-4">
                    <Chart
                      options={chartData1.options}
                      series={chartData1.series}
                      type="donut"
                      // width="340"
                      style={{ width: 400 }}
                    />
                  </div>
                </div>
              </div>
            </Col>
          </Row>
        </Col>

        <Col md="12" lg="12">
          <Row>
            <Col md="12" xl="4">
              <div style={{ position: "relative" }}>
                <ApexCharts
                  options={option3}
                  series={series3}
                  type="bar"
                  height={350}
                />

                <div
                  id="dropdownContainer"
                  style={{ position: "absolute", top: "20px", right: "20px" }}
                >
                  <Dropdown>
                    <Dropdown.Toggle
                      as={Button}
                      variant="text-gray"
                      type="button"
                      id="dropdownMenuButtonSM"
                    >
                      This Week
                    </Dropdown.Toggle>
                    <Dropdown.Menu>
                      <Dropdown.Item>This Week</Dropdown.Item>
                      <Dropdown.Item>This Month</Dropdown.Item>
                      <Dropdown.Item>This Year</Dropdown.Item>
                    </Dropdown.Menu>
                  </Dropdown>
                </div>
              </div>
            </Col>
            <Col md="12" xl="4">
              <div style={{ position: "relative" }}>
                <ApexCharts
                  options={option4}
                  series={series4}
                  type="bar"
                  height={350}
                />

                <div
                  id="dropdownContainer"
                  style={{ position: "absolute", top: "20px", right: "20px" }}
                >
                  <Dropdown>
                    <Dropdown.Toggle
                      as={Button}
                      variant="text-gray"
                      type="button"
                      id="dropdownMenuButtonSM"
                    >
                      This Week
                    </Dropdown.Toggle>
                    <Dropdown.Menu>
                      <Dropdown.Item>This Week</Dropdown.Item>
                      <Dropdown.Item>This Month</Dropdown.Item>
                      <Dropdown.Item>This Year</Dropdown.Item>
                    </Dropdown.Menu>
                  </Dropdown>
                </div>
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" data-aos="fade-up" data-aos-delay="900">
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{ fontSize: "16px" }}>
                      Agegroup Demographics
                    </h4>
                    <p className="card-title" style={{ fontSize: "12px" }}>
                      Showing VC's by age and distribution
                    </p>
                  </div>
                  <div>
                    <IconButton
                      aria-label="more"
                      id="long-button"
                      aria-controls={open ? "long-menu" : undefined}
                      aria-expanded={open ? "true" : undefined}
                      aria-haspopup="true"
                      onClick={handleClick}
                    >
                      <MoreVertIcon />
                    </IconButton>
                    <Menu
                      id="long-menu"
                      MenuListProps={{
                        "aria-labelledby": "long-button",
                      }}
                      anchorEl={anchorEl}
                      open={open}
                      onClose={handleClose}
                      PaperProps={{
                        style: {
                          maxWidth: "10ch",
                        },
                      }}
                    >
                      {option.map((option) => (
                        <MenuItem
                          key={option}
                          selected={option === "Pyxis"}
                          onClick={handleClose}
                        >
                          {option}
                        </MenuItem>
                      ))}
                    </Menu>
                  </div>
                </div>
                <div style={{ height: "335px" }}>
                  <div className="flex-wrap d-flex align-items-center justify-content-between mt-4">
                    <Chart
                      options={chartData1.options}
                      series={chartData1.series}
                      type="donut"
                      // width="340"
                      style={{ width: 400 }}
                    />
                  </div>
                </div>
              </div>
            </Col>
          </Row>
        </Col>
      </Row>
    </Fragment>
  );
});

export default Index;
