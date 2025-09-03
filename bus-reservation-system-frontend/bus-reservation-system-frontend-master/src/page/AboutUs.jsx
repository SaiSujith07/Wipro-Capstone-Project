const AboutUs = () => {
  return (
    <div className="ms-5 me-5 mt-5">
      <h2 className="text-2xl font-bold mb-4 text-red-600">About Bus Reservation</h2>
      <p className="text-lg text-gray-700 mb-6">
        Welcome to <b>Bus Reservation</b>, your trusted partner for hassle-free bus booking.
        Our mission is to make your travel easier, faster, and more comfortable. Whether you
        are planning a short trip or a long journey, we provide the best seat booking experience.
      </p>

      <div className="grid md:grid-cols-3 gap-6">
        <div className="p-5 rounded-2xl shadow-lg bg-white hover:shadow-xl transition">
          <h3 className="font-semibold text-xl text-red-500 mb-2">🚌 Easy Booking</h3>
          <p className="text-gray-600">
            Book your seats in just a few clicks with our user-friendly system.
          </p>
        </div>
        <br />
        <div className="p-5 rounded-2xl shadow-lg bg-white hover:shadow-xl transition">
          <h3 className="font-semibold text-xl text-red-500 mb-2">💳 Secure Payments</h3>
          <p className="text-gray-600">
            Multiple secure payment options for a smooth checkout experience.
          </p>
        </div>
        <br />

        <div className="p-5 rounded-2xl shadow-lg bg-white hover:shadow-xl transition">
          <h3 className="font-semibold text-xl text-red-500 mb-2">⭐ Comfortable Travel</h3>
          <p className="text-gray-600">
            Choose from a wide range of buses with real-time seat availability.
          </p>
        </div>
      </div>

      <div className="mt-8 p-6 bg-red-100 rounded-2xl text-center">
        <h3 className="text-xl font-bold text-red-600">Start Your Journey Today!</h3>
        <p className="text-gray-700 mt-2">
          Book your tickets online and enjoy a hassle-free travel experience with us.
        </p>
      </div>
    </div>
  );
};

export default AboutUs;
