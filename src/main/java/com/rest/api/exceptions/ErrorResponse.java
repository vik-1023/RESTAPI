package com.rest.api.exceptions;

import java.time.LocalDateTime;

public class ErrorResponse {
	private LocalDateTime localDateTime;
	private int status;
	private String messagee;

	public ErrorResponse(LocalDateTime localDateTime, int status, String messagee) {
		super();
		this.localDateTime = localDateTime;
		this.status = status;
		this.messagee = messagee;
	}

	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}

	public void setLocalDateTime(LocalDateTime localDateTime) {
		this.localDateTime = localDateTime;
	}

	public int getStatus() {
		return status;
	}

	public void setStatus(int status) {
		this.status = status;
	}

	public String getMessagee() {
		return messagee;
	}

	public void setMessagee(String messagee) {
		this.messagee = messagee;
	}

}
