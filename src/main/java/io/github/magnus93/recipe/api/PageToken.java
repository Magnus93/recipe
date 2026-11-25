package io.github.magnus93.recipe.api;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import io.github.magnus93.recipe.core.RecipeCursor;

/**
 * Encodes a {@link RecipeCursor} as an opaque, URL-safe string.
 * Format before encoding: the 12-char id followed by the name.
 */
final class PageToken {

	private static final int ID_LENGTH = 12;

	private PageToken() {
	}

	static String encode(RecipeCursor cursor) {
		if (cursor == null) {
			return null;
		}
		String raw = cursor.id() + cursor.name();
		return Base64.getUrlEncoder().withoutPadding().encodeToString(raw.getBytes(StandardCharsets.UTF_8));
	}

	static RecipeCursor decode(String token) {
		if (token == null || token.isBlank()) {
			return null;
		}
		try {
			String raw = new String(Base64.getUrlDecoder().decode(token), StandardCharsets.UTF_8);
			if (raw.length() < ID_LENGTH) {
				throw new IllegalArgumentException("too short");
			}
			return new RecipeCursor(raw.substring(ID_LENGTH), raw.substring(0, ID_LENGTH));
		}
		catch (IllegalArgumentException e) {
			throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid pageToken");
		}
	}

}
