package cz.vutbr.fit.gja.l05.exercises;

import cz.vutbr.fit.gja.l06.model.Sale;

import java.util.List;

/**
 * <b>L05-X01 - Paged Data Gateway for the LazyDataModel Exercise</b>
 *
 * <p><b>Demonstrates:</b> decoupling a PrimeFaces {@code LazyDataModel<Sale>} from
 * JPA persistence so {@code count()} and {@code load()} can be unit-tested cleanly
 * with JUnit 5 without starting a full WildFly container.</p>
 *
 * <p><b>Slides:</b> GJA 5 (PrimeFaces), slides 24–27 (LazyDataModel).</p>
 *
 * <p><b>Try it:</b> complete {@link LazySaleExerciseModel}, enable
 * {@code LazySaleExerciseModelTest}, and run {@code mvn -pl portal test}.</p>
 *
 * <p><b>Pitfall:</b> never implement {@code load(first, pageSize, ...)} by fetching
 * all rows and slicing with {@code List.subList(...)}; always forward {@code first}
 * and {@code pageSize} to the database query.</p>
 */
public interface LazySaleGateway {

    /**
     * Returns the total number of {@link Sale} records matching {@code customerFilter}
     * (or all records when {@code customerFilter} is {@code null} or blank).
     */
    long countMatching(String customerFilter);

    /**
     * Fetches a single page of {@link Sale} records starting at {@code first} with at most
     * {@code pageSize} elements, ordered by {@code sortField} ({@code ascending}).
     */
    List<Sale> fetchPage(int first,
                         int pageSize,
                         String sortField,
                         boolean ascending,
                         String customerFilter);
}