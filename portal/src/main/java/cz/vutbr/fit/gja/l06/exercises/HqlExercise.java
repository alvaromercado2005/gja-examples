package cz.vutbr.fit.gja.l06.exercises;

/** L06-X02: write three HQL queries against the shared Customer and Sale entities. */
public final class HqlExercise {
    private HqlExercise() { }

    /** Find customers whose name starts with the named parameter prefix, in name order. */
    public static String customersByPrefix() {
        // TODO (L06-X02, step 1): SELECT Customer c, filter with LIKE :prefix, order by name.
        return "";
    }

    /** Count sales for each customer; return the customer name and count. */
    public static String saleCountByCustomer() {
        // TODO (L06-X02, step 2): join c.sales and GROUP BY c.name.
        return "";
    }

    /** Find sales with total at least :minimum, most expensive first. */
    public static String expensiveSales() {
        // TODO (L06-X02, step 3): filter Sale s by amount and sort descending.
        return "";
    }
}
