import { Link } from "react-router-dom";

const Footer = () => {
  return (
    <footer className="footer text-center py-4">
      <div className="container">
        <h5 className="fw-bold">Bus Reservation System</h5>
        <p className="text-muted small">
          Making your travel hassle-free and enjoyable.
        </p>
        <Link to="/user/login" className="btn btn-sm custom-btn">
          Login
        </Link>

        <div className="social-icons mt-3">
          <a href="#" className="me-3 text-muted">
            <i className="bi bi-facebook"></i>
          </a>
          <a href="#" className="me-3 text-muted">
            <i className="bi bi-twitter"></i>
          </a>
          <a href="#" className="text-muted">
            <i className="bi bi-instagram"></i>
          </a>
        </div>

        <p className="text-muted small mt-3 mb-0">
          © {new Date().getFullYear()} Bus Reservation. All rights reserved.
        </p>
      </div>
    </footer>
  );
};

export default Footer;
