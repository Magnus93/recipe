package io.github.magnus93.recipe.persistence;

import java.security.SecureRandom;

/** Generates random 12-character base62 ids, e.g. "8fK2xQ9mT4aZ". */
final class RandomId {

	static final int LENGTH = 12;

	private static final String ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
	private static final SecureRandom RANDOM = new SecureRandom();

	private RandomId() {
	}

	static String generate() {
		StringBuilder id = new StringBuilder(LENGTH);
		for (int i = 0; i < LENGTH; i++) {
			id.append(ALPHABET.charAt(RANDOM.nextInt(ALPHABET.length())));
		}
		return id.toString();
	}

}
