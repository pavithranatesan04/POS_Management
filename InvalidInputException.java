package com.wipro.pos.util;
import java.util.*;
public class InvalidInputException extends Exception{
	public InvalidInputException() {
		super();
	}
	public InvalidInputException(String msg) {
		super(msg);
	}

	@Override
	public String toString(){
		return "Invalid Input" ;
	}
}
