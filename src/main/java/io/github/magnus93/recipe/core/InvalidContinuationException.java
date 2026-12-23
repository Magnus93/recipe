package io.github.magnus93.recipe.core;

/** The continuation token sent by the client could not be decoded. */
public class InvalidContinuationException extends RuntimeException {

	public InvalidContinuationException(String message) {
		super(message);
	}

}
