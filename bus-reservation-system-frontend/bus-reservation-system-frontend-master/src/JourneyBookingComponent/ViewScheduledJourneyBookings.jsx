import React, { useState, useEffect } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import axios from "axios";

const ViewScheduledJourneyBookings = () => {
  const navigate = useNavigate();
  const location = useLocation();
  const journey = location.state;

  const [scheduledJourneyBookings, setScheduledJourneyBookings] = useState([]);
  const [journeySeatDetail, setJourneySeatDetail] = useState({});
  const [seatMap, setSeatMap] = useState({});

  const retrieveScheduleJourneyBookings = async () => {
    if (!journey) return null; // guard
    const response = await axios.get(
      `http://localhost:8080/api/journey/book/fetch?journeyId=${journey.id}`
    );
    return response.data;
  };

  const retrieveJourneySeatDetails = async () => {
    if (!journey) return null; // guard
    const response = await axios.get(
      `http://localhost:8080/api/journey/book/fetch/seatDetails?journeyId=${journey.id}`
    );
    return response.data;
  };

  useEffect(() => {
    if (!journey) return; // guard against null

    const getJourneyBookings = async () => {
      const journeyTickets = await retrieveScheduleJourneyBookings();
      if (journeyTickets) {
        setScheduledJourneyBookings(journeyTickets.bookings);

        const map = {};
        journeyTickets.bookings.forEach((booking) => {
          map[booking.busSeatNo.seatNo] = booking.status;
        });
        setSeatMap(map);
      }
    };

    const getJourneySeatDetails = async () => {
      const journeySeatDetails = await retrieveJourneySeatDetails();
      if (journeySeatDetails) {
        setJourneySeatDetail(journeySeatDetails);
      }
    };

    getJourneyBookings();
    getJourneySeatDetails();
  }, [journey]);

  const formatDateFromEpoch = (epochTime) => {
    const date = new Date(Number(epochTime));
    return date.toLocaleString();
  };

  const bookJourneyTicket = () => {
    if (journey) {
      navigate("/passenger/journey/book", { state: journey });
    }
  };

  const getSeatColor = (seatNo) => {
  const status = seatMap[seatNo]?.toLowerCase(); // normalize

  if (status === "confirmed" || status === "booked") return "green";
  if (status === "cancelled") return "red";
  return "white"; // available
  };

  const seatLayout = [
    ["B-1", "B-2", "B-3", "B-4", "B-5", "B-6"],
    ["B-7", "B-8", "B-9", "B-10", "B-11", "B-12"],
    ["B-13", "B-14", "B-15", "M-1", "M-2", "M-3"],
    ["M-4", "M-5", "M-6", "M-7", "M-8", "M-9"],
    ["M-10", "F-1", "F-2", "F-3", "F-4", "F-5"],
    ["F-6", "F-7", "F-8", "F-9", "F-10", "F-11"],
    ["F-12", "F-13", "F-14"],
  ];

  // 🚨 If journey is not available yet, show loader
  if (!journey) {
    return (
      <div className="text-center mt-5">
        <h3>Loading Journey Details...</h3>
      </div>
    );
  }

  return (
    <div className="mt-3">
      <div className="d-flex justify-content-center align-items-center">
        <div
          className="card form-card ms-2 me-2 mb-5 custom-bg border-color "
          style={{ width: "60rem" }}
        >
          <div className="card-header custom-bg text-center text-color">
            <h2>Check Ticket Availablity</h2>
          </div>
          <div className="card-body" style={{ overflowY: "auto" }}>
            <div className="row">
              <div className="col-md-6">
                <b>Journey Number:</b> <h5>{journey.journeyNumber}</h5>
                <b>Bus:</b> <h5>{journey.bus.name}</h5>
                <b>Departure:</b> <h5>{journey.departureBusStop.name}</h5>
                <b>Arrival:</b> <h5>{journey.arrivalBusStop.name}</h5>
                <b>Departure Time:</b>{" "}
                <h5>{formatDateFromEpoch(journey.departureTime)}</h5>
                <b>Arrival Time:</b>{" "}
                <h5>{formatDateFromEpoch(journey.arrivalTime)}</h5>
                <b>Total Seat:</b> <h5>{journey.totalSeat}</h5>
              </div>

              <div className="col-md-6 text-center">
                <h4 className="text-color mb-3">Journey Seats</h4>
                <div className="d-flex flex-column align-items-center">
                  {seatLayout.map((row, rowIndex) => (
                    <div key={rowIndex} className="d-flex mb-2">
                      {row.map((seat) => (
                        <div
                          key={seat}
                          style={{
                            width: "45px",
                            height: "45px",
                            margin: "5px",
                            border: "1px solid black",
                            display: "flex",
                            alignItems: "center",
                            justifyContent: "center",
                            backgroundColor: getSeatColor(seat),
                          }}
                        >
                          {seat}
                        </div>
                      ))}
                    </div>
                  ))}
                </div>

                {/* Legend */}
                <div className="mt-3 d-flex justify-content-center">
                  <div style={{ margin: "0 10px" }}>
                    <div
                      style={{
                        width: "20px",
                        height: "20px",
                        backgroundColor: "green",
                        display: "inline-block",
                        marginRight: "5px",
                      }}
                    ></div>
                    Booked
                  </div>
                  <div style={{ margin: "0 10px" }}>
                    <div
                      style={{
                        width: "20px",
                        height: "20px",
                        backgroundColor: "white",
                        border: "1px solid black",
                        display: "inline-block",
                        marginRight: "5px",
                      }}
                    ></div>
                    Available
                  </div>
                  <div style={{ margin: "0 10px" }}>
                    <div
                      style={{
                        width: "20px",
                        height: "20px",
                        backgroundColor: "red",
                        display: "inline-block",
                        marginRight: "5px",
                      }}
                    ></div>
                    Cancelled
                  </div>
                </div>
              </div>
            </div>

            <div className="mt-4 d-flex justify-content-center">
              <button
                onClick={bookJourneyTicket}
                className="btn btn-lg btn-danger"
              >
                Book Ticket
              </button>
            </div>
          </div>
        </div>
      </div>
    </div>
  );
};

export default ViewScheduledJourneyBookings;
