import Carousel from "./Carousel";
import Footer from "./Footer";
import { Link } from "react-router-dom";
import travel_1 from "../images/busHeader1.jpg";
import travel_2 from "../images/busHeader2.png";

const HomePage = () => {
  return (
    <div className="homepage">
      <Carousel />

      <div className="container py-5">
        <div className="row align-items-center mb-5">
          <div className="col-md-7">
            <h1 className="display-5 fw-bold text-gradient">
              Plan Your Journey, Book with Ease
            </h1>
            <p className="lead text-muted mt-3">
              Experience a seamless bus booking platform designed for comfort,
              speed, and reliability. Choose routes, select your seats, and get
              instant confirmations.
            </p>
            <Link to="/user/login" className="btn btn-lg custom-btn mt-3">
              Get Started
            </Link>
          </div>
          <div className="col-md-5 text-center">
            <img
              src={travel_2}
              alt="Travel illustration"
              className="img-fluid rounded shadow"
            />
          </div>
        </div>

        <div className="row align-items-center mt-5">
          <div className="col-md-5 text-center">
            <img
              src={travel_1}
              alt="Bus travel"
              className="img-fluid rounded shadow"
            />
          </div>
          <div className="col-md-7">
            <h2 className="fw-bold text-gradient">
              Real-time Availability & Instant Confirmation
            </h2>
            <p className="text-muted mt-3">
              No more waiting or uncertainty! Our real-time system shows live
              bus availability and gives you instant confirmation after booking.
              Travel with confidence every time.
            </p>
            <Link to="/user/login" className="btn custom-btn mt-2">
              Book Now
            </Link>
          </div>
        </div>
      </div>

      <Footer />
    </div>
  );
};

export default HomePage;
