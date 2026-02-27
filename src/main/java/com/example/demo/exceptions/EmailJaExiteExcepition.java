package com.example.demo.exceptions;

public class EmailJaExiteExcepition extends RuntimeException{
	private static final long serialVersionUID = 1L;

	public EmailJaExiteExcepition  (String msg) {
		super(msg);
	}
}
