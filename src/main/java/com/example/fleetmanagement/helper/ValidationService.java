package com.example.fleetmanagement.helper;

import com.example.fleetmanagement.DTO.DiscontinuedEnum;
import com.example.fleetmanagement.exception.ControllerException;

public class ValidationService {

	public void validateDiscontinuedAndDate(DiscontinuedEnum discontinuedValue, String discontinuedDate) {
		switch (discontinuedValue) {
		case YES:
			if (discontinuedDate == null || discontinuedDate.trim().isEmpty()) {
				throw new ControllerException("105A",
						"'discontinuedDate' must have some value and cannot be null or empty");
			}
			break;
		case NO:
			if (discontinuedDate != null) {
				throw new ControllerException("105B", "'discontinuedDate' must be null for 'discontinued' value 'NO'");
			}
			break;
		case SCHEDULED:
			if (discontinuedDate == null || discontinuedDate.trim().isEmpty()) {
				throw new ControllerException("105C",
						"'discontinuedDate' must have some value and cannot be null or empty for 'discontinued' value 'SCHEDULED'");
			}
			break;
		default:
			throw new ControllerException("105D", "Invalid 'discontinued' value");
		}
	}

}
