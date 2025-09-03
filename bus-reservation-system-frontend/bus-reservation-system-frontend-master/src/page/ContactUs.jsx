import React from "react";

const ContactUs = () => {
  return (
    <div className="text-color ms-5 me-5 mt-3 p-6 md:p-10 bg-gray-50 rounded-2xl shadow-lg">
      {/* Header */}
      <h1 className="text-3xl font-bold mb-8 text-center text-red-600 drop-shadow-md">
        Contact Us
      </h1>

      <div className="grid grid-cols-1 md:grid-cols-2 gap-10">
        {/* Contact Info */}
        <div className="space-y-8">
          <div className="bg-white p-10 rounded-2xl shadow-xl hover:shadow-2xl transition">
            <h2 className="text-xl font-semibold mb-4">Our Office</h2>
            <p className="text-gray-600 leading-relaxed">
              Bus Ticket Booking Pvt Ltd <br />
              123 Main Street, Hyderabad <br />
              Telangana, India
            </p>
          </div>

          <div className="bg-white p-10 rounded-2xl shadow-xl hover:shadow-2xl transition">
            <h2 className="text-xl font-semibold mb-4">Get in Touch</h2>
            <p className="text-gray-600 mb-2">📞 +91 98765 43210</p>
            <p className="text-gray-600">📧 support@bustickets.com</p>
          </div>

          <div className="bg-white p-10 rounded-2xl shadow-xl hover:shadow-2xl transition">
            <h2 className="text-xl font-semibold mb-4">Working Hours</h2>
            <p className="text-gray-600">Mon - Sat: 9:00 AM - 7:00 PM</p>
            <p className="text-gray-600">Sunday: Closed</p>
          </div>
        </div>

        {/* Contact Form */}
        <div className="bg-white p-10 rounded-2xl shadow-xl hover:shadow-2xl transition">
          <h2 className="text-xl font-semibold mb-6">Send us a Message</h2>
          <form className="space-y-5">
            <input
              type="text"
              placeholder="Your Name"
              className="w-full border border-gray-300 rounded-lg p-4 focus:outline-none focus:ring-2 focus:ring-red-400 shadow-sm"
            />
            <br /> <br />
            <input
              type="email"
              placeholder="Your Email"
              className="w-full border border-gray-300 rounded-lg p-4 focus:outline-none focus:ring-2 focus:ring-red-400 shadow-sm"
            />
            <br /> <br />
            <textarea
              rows="4"
              placeholder="Your Message"
              className="w-full border border-gray-300 rounded-lg p-4 focus:outline-none focus:ring-2 focus:ring-red-400 shadow-sm"
            ></textarea>
            <br /> <br />
            <button
              type="submit"
              className="bg-red-500 text-white px-6 py-3 rounded-xl shadow-md hover:shadow-xl hover:bg-red-600 transition w-full"
            >
              Send Message
            </button>
          </form>
        </div>
      </div>
    </div>
  );
};

export default ContactUs;
