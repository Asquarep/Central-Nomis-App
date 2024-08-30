import React, { useEffect, memo, Fragment, useState } from "react";
import { Row, Col, Dropdown, Button } from "react-bootstrap";
import { Link } from "react-router-dom";
import IconButton from "@mui/material/IconButton";
import Menu from "@mui/material/Menu";
import MenuItem from "@mui/material/MenuItem";
import MoreVertIcon from "@mui/icons-material/MoreVert";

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

//Count-up
import CountUp from "react-countup";

// Redux Selector / Action
import { useSelector } from "react-redux";

// Import selectors & action from setting store
import * as SettingSelector from "../../store/setting/selectors";
import GroupsIcon from "@mui/icons-material/Groups";
import Filter from "../../utilities/FilterBar.js";
import { Grid } from "@mui/material";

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
      text: "Vulnerable Children Enrollment",
      align: "left",    
    },
    subtitle: {
      text: "Showing the Vulnerable Children enrollment data over a given time period",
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
        data: [250, 200, 119, 100, 200, 100, 280, 128, 260, 204, 96, 108],
      },
      {
        name: "VC HIV Positive",
        data: [200, 140, 150, 120, 160, 180, 130, 150, 150, 125, 187, 109],
      },
      {
        name: "VC Linked to treatment",
        data: [100, 100, 120, 130, 120, 149, 130, 156, 120, 100, 179, 190],
      },
    ],
  };

  // second chart
  const option = ["< 1 year", "1-4 years", "5-9 years", "10-14 years", "15-17 years", "18-20 years" ];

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
      labels: ["< 1 years", "1-4 years", "5-9 years", "10-14 years", "15-17 years", "18-20 years"],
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
      tickInterval: 25,
      labels: {
        format: "{value}%",
      },
      title: {
        text: null,
      },
    },
    // tooltip: {
    //   valueSuffix: " (1000 MT)",
    // },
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
      height: 100,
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
      categories: ["Uploaded", "Synced", "Failed"],
    },
    legend: {
      show: false,
    },
    colors:["#007aff", "#4cd964", "#ff2d55"]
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
      categories: ["Active beneficaries", "HIV Positive beneficairies", "Linked to treatment", "Eligible for viral load"],
      width: 100
    },
    legend: {
      show: false,
    },
  };

  const series4 = [
    {
      data: [20, 40, 100, 50],
    },
  ];

  const chartData2 = {
    series: [55, 40],
    options: {
      chart: {
        type: "donut",
        width: 400,
      },
      labels: ["Active", "Inactive"],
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

  return (
    <Fragment>
      <Row>
        <Col md="12" lg="12">
          <Row className="row-cols-1 full">
            <div
              className="overflow-hidden d-slider1"
              style={{ width: "100%", backgroundColor: "" }}
              data-aos="fade-up"
              data-aos-delay="800"
            >
              <div
                className="p-0 m-0 mb-2 d-flex flex-wrap justify-content-between"
                // style={{width:'100%', backgroundColor: '', display:"flex", }}
              >
             
                <Filter />            
                <div
                  className="d-flex"
                  style={{
                    flexWrap: "wrap",
                    gap:10,
                    display: "flex",
                    justifyContent: "flex-start",
                    alignItems:"flex-start",
                    width: "100%",
                    backgroundColor: "",
                  }}
                >
                  <Grid container spacing={2} alignItems="center" justifyContent="flex-start">
                  <Grid item xs={12} sm={6} md={2.3}>
                  <SwiperSlide
                    className="card "
                    style={{
                      width: "auto",
                      height: "200px",
                      marginTop:"10px"
                    }}
                  >
                    <div
                      className="card-body"
                      style={{
                        display: "flex",
                        flexDirection: "column",
                        margin: 0,
                        // justifyContent: 'space-between'
                      }}
                    >
                      <div
                        className="progress-detail"
                        style={{ textAlign: "left" }}
                      >
                        <div className="mb-4">
                          <GroupsIcon
                            style={{ fontSize: 30, alignSelf: "flex-start", color: 'green' }}
                          />
                          <h5 className="counter">
                            <CountUp separator="," start={30} end={3000} duration={2} />
                          </h5>
                        </div>
                        <p className="" style={{ fontSize: "13px" }}>
                          Total no. of Households
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>
                  </Grid>
                  <Grid item xs={12} sm={6} md={2.3}>
                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "auto",
                      height: "200px",
                      marginTop:"10px"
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
                        <div className="mb-4">
                          <GroupsIcon
                            style={{ fontSize: 30, alignSelf: "flex-start", color: 'green' }}
                          />
                          <h5 className="counter">
                            <CountUp separator="," start={3000} end={12000} duration={2} />
                          </h5>
                        </div>
                        <p className="" style={{ fontSize: "13px" }}>
                          Total no. of beneficiaries enrolled
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>
                  </Grid>

                  <Grid item xs={12} sm={6} md={2.3}>
                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "auto",
                      height: "200px",
                      marginTop:"10px"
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
                        <div className="mb-4">
                          <GroupsIcon
                            style={{ fontSize: 30, alignSelf: "flex-start", color: 'green' }}
                          />
                          <h5 className="counter">
                            <CountUp separator="," start={344} end={7000} duration={2} />
                          </h5>
                        </div>
                        <p className="" style={{ fontSize: "13px" }}>
                          Total no. of OVC's enrolled
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>
                  </Grid>

                  <Grid item xs={12} sm={6} md={2.3}>
                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "auto",
                      height: "200px",
                      marginTop:"10px"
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
                        <div className="mb-4">
                          <GroupsIcon
                            style={{ fontSize: 30, alignSelf: "flex-start", color: 'green' }}
                          />
                          <h5 className="counter">
                            <CountUp separator="," start={427} end={5000} duration={2} />
                          </h5>
                        </div>
                        <p className="" style={{ fontSize: "13px" }}>
                          Total no. of caregivers enrolled
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>
                  </Grid>
                  <Grid item xs={12} sm={6} md={2.3}>
                  <SwiperSlide
                    className="card card-slide"
                    style={{
                      width: "auto",
                      height: "200px",
                      marginTop:"10px"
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
                        <div className="mb-4">
                          <GroupsIcon
                            style={{ fontSize: 30, alignSelf: "flex-start", color: 'green' }}
                          />
                          <h5 className="counter">
                            <CountUp separator="," start={1230} end={10800} duration={2} />
                          </h5>
                        </div>
                        <p className="" style={{ fontSize: "13px" }}>
                          Beneficiaries served
                        </p>
                      </div>
                    </div>
                  </SwiperSlide>
                  </Grid>

                  </Grid>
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
                      Current Year
                    </Dropdown.Toggle>
                    <Dropdown.Menu>
                      <Dropdown.Item>Current Week</Dropdown.Item>
                      <Dropdown.Item>Current Month</Dropdown.Item>
                      <Dropdown.Item>Current Year</Dropdown.Item>
                    </Dropdown.Menu>
                  </Dropdown>
                </div>
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" data-aos="fade-up" data-aos-delay="900">
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{ fontSize: "17px", fontWeight: '700' }}>
                      Age Group Demography
                    </h4>
                    <p className="card-title" style={{ fontSize: "12px" }}>
                      Showing Vulnerable Children by age and distribution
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
                      SlotProps={{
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
                <div style={{ height: "320px" }}>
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
                      Current Week
                    </Dropdown.Toggle>
                    <Dropdown.Menu>
                      <Dropdown.Item>Current Week</Dropdown.Item>
                      <Dropdown.Item>Current Month</Dropdown.Item>
                      <Dropdown.Item>Current Year</Dropdown.Item>
                    </Dropdown.Menu>
                  </Dropdown>
                </div>
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" data-aos="fade-up" data-aos-delay="900">
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{  fontSize: "17px", fontWeight: '700'}}>
                      Gender Demography
                    </h4>
                    <p className="card-title" style={{ fontSize: "12px" }}>
                      Summary of Vulnerable Children by gender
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
                      SlotProps={{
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
                <div style={{ height: "320px" }}>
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
              <div className="card" style={{ position: "relative" }}>
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{  fontSize: "17px", fontWeight: '700' }}>
                    Reporting Status
                    </h4>
                    <p
                      className="card-title mt-1"
                      style={{ fontSize: "12px" }}
                    >
                      Vulnerable Children data reporting status by given time period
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
                      SlotProps={{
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
                <ApexCharts
                  options={option3}
                  series={series3}
                  type="bar"
                  height={290}
                />
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" style={{ position: "relative" }}>
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{  fontSize: "17px", fontWeight: '700' }}>
                    Beneficiary status
                    </h4>
                    <p
                      className="card-title mt-1"
                      style={{ fontSize: "12px" }}
                    >
                      Showing beneficiary status by given time period 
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
                      SlotProps={{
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
                <ApexCharts
                  options={option4}
                  series={series4}
                  type="bar"
                  height={290}
                />
              </div>
            </Col>
            <Col md="12" xl="4">
              <div className="card" data-aos="fade-up" data-aos-delay="900">
                <div className="flex card-header d-flex justify-content-between">
                  <div className="header-title">
                    <h4 className="card-title" style={{  fontSize: "17px", fontWeight: '700'}}>
                    Beneficiary program status
                    </h4>
                    <p className="card-title" style={{ fontSize: "12px" }}>
                      Summary of Vulnerable Children beneficairy data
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
                      SlotProps={{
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
                <div style={{ height: "330px" }}>
                  <div className="flex-wrap d-flex align-items-center justify-content-between mt-4">
                    <Chart
                      options={chartData2.options}
                      series={chartData2.series}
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
