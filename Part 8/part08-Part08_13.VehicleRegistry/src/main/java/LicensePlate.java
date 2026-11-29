import java.util.Objects;

public class LicensePlate {

	private final int registrationId;
	private final String liNumber;
	private final String country;

	public LicensePlate(String country, String liNumber) {
		this.liNumber = liNumber;
		this.country = country;
		this.registrationId = 0;
	}

	@Override
	public String toString() {
		return country + " " + liNumber;
	}

	@Override
	public boolean equals (Object object) {

		if (this == object)
			return true;

		if (object == null || this.getClass() != object.getClass())
			return false;

		LicensePlate otherPlate = (LicensePlate) object;
		return this.country.equals(otherPlate.country) && this.liNumber.equals(otherPlate.liNumber);
	}

	@Override
	public int hashCode() {
		return Objects.hash(country, liNumber, registrationId);
	}

}
