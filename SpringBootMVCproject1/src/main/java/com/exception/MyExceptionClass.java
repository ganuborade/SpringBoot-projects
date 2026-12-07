package com.exception;

import org.springframework.ui.Model;
import org.springframework.validation.BindException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class MyExceptionClass {

	@ExceptionHandler(value = NullPointerException.class)
	public String exceptionHandlerForNull(Model model) {
		model.addAttribute("msg", "Having null value in the string check carefully!");
		return "error";
	}

	@ExceptionHandler(value = NumberFormatException.class)
	public String exceptionHandlerForNumberFormat(Model model) {
		model.addAttribute("msg", "You are converting the string into Int check carefully!");
		return "error";
	}

//	@ExceptionHandler({ MethodArgumentNotValidException.class, BindException.class })
//	public String handleValidationException(BindException ex, Model model) {
//		model.addAttribute("msg", "make sure validation fullfilled");
//		model.addAttribute("errors", ex.getFieldErrors()); // Optional: pass specific field errors to the view
//		return "error";
//	}

	@ExceptionHandler(value = Exception.class)
	public String exceptionHandlerForNotRegister(Model model) {
		model.addAttribute("msg", "You had not handel this exception as a result I CAME!");
		return "error";
	}
}
