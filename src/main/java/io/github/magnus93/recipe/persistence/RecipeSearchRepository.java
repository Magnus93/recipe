package io.github.magnus93.recipe.persistence;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import io.github.magnus93.recipe.core.CursorPage;
import io.github.magnus93.recipe.core.InvalidContinuationException;
import io.github.magnus93.recipe.core.Pagination;
import io.github.magnus93.recipe.core.RecipeSearchCriteria;

/** Hand-written Criteria API queries for recipes. */
@Repository
@RequiredArgsConstructor
public class RecipeSearchRepository {

	private final EntityManager em;

	/** Keyset-paginated search, ordered by (name, id). */
	public CursorPage<RecipeEntity> search(RecipeSearchCriteria criteria, Pagination pagination) {
		Keyset after = Keyset.decode(pagination.continuation());

		CriteriaBuilder cb = em.getCriteriaBuilder();
		CriteriaQuery<RecipeEntity> q = cb.createQuery(RecipeEntity.class);
		Root<RecipeEntity> r = q.from(RecipeEntity.class); // from RecipeEntity r

		List<Predicate> where = new ArrayList<>();

		if (criteria.name() != null && !criteria.name().isBlank()) {
			// lower(r.name) like %:name%
			where.add(cb.like(cb.lower(r.get("name")), "%" + criteria.name().toLowerCase() + "%"));
		}

		if (after != null) {
			// r.name > :name or (r.name = :name and r.id > :id)
			where.add(cb.or(
					cb.greaterThan(r.get("name"), after.name()),
					cb.and(
							cb.equal(r.get("name"), after.name()),
							cb.greaterThan(r.get("id"), after.id()))));
		}

		q.where(where.toArray(Predicate[]::new)); // all predicates are AND-ed
		q.orderBy(cb.asc(r.get("name")), cb.asc(r.get("id")));

		// Fetch one extra row to find out if there is a next page.
		int size = pagination.size();
		List<RecipeEntity> rows = em.createQuery(q).setMaxResults(size + 1).getResultList();

		if (rows.size() <= size) {
			return new CursorPage<>(rows, null);
		}
		List<RecipeEntity> items = rows.subList(0, size);
		RecipeEntity last = items.getLast();
		return new CursorPage<>(items, new Keyset(last.getName(), last.getId()).encode());
	}

	/**
	 * Where the previous page ended. Encoded as URL-safe base64 of
	 * the fixed-length id followed by the name.
	 */
	private record Keyset(String name, String id) {

		String encode() {
			String raw = id + name;
			return Base64.getUrlEncoder().withoutPadding().encodeToString(raw.getBytes(StandardCharsets.UTF_8));
		}

		static Keyset decode(String token) {
			if (token == null || token.isBlank()) {
				return null;
			}
			String raw;
			try {
				raw = new String(Base64.getUrlDecoder().decode(token), StandardCharsets.UTF_8);
			}
			catch (IllegalArgumentException e) {
				throw new InvalidContinuationException("Invalid continuation");
			}
			if (raw.length() < RandomId.LENGTH) {
				throw new InvalidContinuationException("Invalid continuation");
			}
			return new Keyset(raw.substring(RandomId.LENGTH), raw.substring(0, RandomId.LENGTH));
		}

	}

}
