package cz.vutbr.fit.gja.l06.exercises.solution;

/** Sample answer for L06-X02. */
public final class HqlSolution {
    private HqlSolution() { }
    public static String customersByPrefix() {
        return "select c from Customer c where c.name like :prefix order by c.name";
    }
    public static String saleCountByCustomer() {
        return "select c.name, count(s) from Customer c join c.sales s group by c.name";
    }
    public static String expensiveSales() {
        return "select s from Sale s where s.total >= :minimum order by s.total desc";
    }
}
