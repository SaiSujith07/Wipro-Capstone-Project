import carousel from "../images/bus_slider.png";

const Carousel = () => {
  return (
    <div className="hero-section d-flex align-items-center justify-content-center text-center">
      <div className="overlay"></div>
      <div className="hero-content text-white">
        <h1 className="display-3 fw-bold">Welcome to Bus Reservation</h1>
        <p className="lead">
          Simple, fast, and reliable bus booking at your fingertips.
        </p>
      </div>
    </div>
  );
};

export default Carousel;
