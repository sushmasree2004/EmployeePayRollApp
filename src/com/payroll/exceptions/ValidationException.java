
package com.payroll.exceptions;

/**
 * Custom Exception for validation errors.
 * Instead of stopping the program abruptly,
 * we clearly communicate what went wrong.
 */
public class ValidationException extends Exception 
{
	public ValidationException(String message) 
	{
		super(message);
	}
}
