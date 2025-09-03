package com.busreservation.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class JourneyBooking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String bookingId;
    
    private String bookingTime;
    
    private String status;

    @ManyToOne
    @JoinColumn(name = "passenger_id")
    private User passenger;

    @ManyToOne
    @JoinColumn(name = "journey_id")
    private Journey journey;
    
    private String journeyClass;
    
    @ManyToOne
    @JoinColumn(name = "busSeatNo")
    private BusSeatNo busSeatNo;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public String getBookingTime() {
		return bookingTime;
	}

	public void setBookingTime(String bookingTime) {
		this.bookingTime = bookingTime;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public User getPassenger() {
		return passenger;
	}

	public void setPassenger(User passenger) {
		this.passenger = passenger;
	}

	public Journey getJourney() {
		return journey;
	}

	public void setJourney(Journey journey) {
		this.journey = journey;
	}

	public String getJourneyClass() {
		return journeyClass;
	}

	public void setJourneyClass(String journeyClass) {
		this.journeyClass = journeyClass;
	}

	public BusSeatNo getBusSeatNo() {
		return busSeatNo;
	}

	public void setBusSeatNo(BusSeatNo busSeatNo) {
		this.busSeatNo = busSeatNo;
	}

	public JourneyBooking(int id, String bookingId, String bookingTime, String status, User passenger, Journey journey,
			String journeyClass, BusSeatNo busSeatNo) {
		super();
		this.id = id;
		this.bookingId = bookingId;
		this.bookingTime = bookingTime;
		this.status = status;
		this.passenger = passenger;
		this.journey = journey;
		this.journeyClass = journeyClass;
		this.busSeatNo = busSeatNo;
	}
	private JourneyBooking(Builder builder) {
        this.id = builder.id;
        this.bookingId = builder.bookingId;
        this.bookingTime = builder.bookingTime;
        this.status = builder.status;
        this.passenger = builder.passenger;
        this.journey = builder.journey;
        this.journeyClass = builder.journeyClass;
        this.busSeatNo = builder.busSeatNo;
    }

	public JourneyBooking() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	public static Builder builder() {
        return new Builder();
    }

    // 🔹 Builder class
    public static class Builder {
        private int id;
        private String bookingId;
        private String bookingTime;
        private String status;
        private User passenger;
        private Journey journey;
        private String journeyClass;
        private BusSeatNo busSeatNo;

        public Builder id(int id) {
            this.id = id;
            return this;
        }

        public Builder bookingId(String bookingId) {
            this.bookingId = bookingId;
            return this;
        }

        public Builder bookingTime(String bookingTime) {
            this.bookingTime = bookingTime;
            return this;
        }

        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Builder passenger(User passenger) {
            this.passenger = passenger;
            return this;
        }

        public Builder journey(Journey journey) {
            this.journey = journey;
            return this;
        }

        public Builder journeyClass(String journeyClass) {
            this.journeyClass = journeyClass;
            return this;
        }

        public Builder busSeatNo(BusSeatNo busSeatNo) {
            this.busSeatNo = busSeatNo;
            return this;
        }
        

        public JourneyBooking build() {
            return new JourneyBooking(this);
        }
    }

}
