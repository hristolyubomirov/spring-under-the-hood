//package com.hristo.spring_under_the_hood.Transactional.TransactionalOrderPaymentProblem;
//
//
//import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
//import org.springframework.transaction.annotation.Propagation;
//import org.springframework.transaction.annotation.Isolation;
//
//@Service
//public class Example{
//
//    private final OrderRepo orderRepo;
//    private final TransactionWorker worker;
//
//    public Example(OrderRepo orderRepo, TransactionWorker worker) {
//        this.orderRepo = orderRepo;
//        this.worker = worker;
//    }
//
//    // ==========================================
//    // 1. REQUIRED (DEFAULT)
//    // ==========================================
//
//    /*
//     * Joins an existing transaction.
//     * If none exists, creates a new one.
//     */
//    @Transactional(propagation = Propagation.REQUIRED)
//    public void required() {
//        orderRepo.save(new Order("REQUIRED", 10.00));
//
//        System.out.println("REQUIRED executed");
//    }
//
//
//    // ==========================================
//    // 2. REQUIRES_NEW
//    // ==========================================
//
//    /*
//     * Always creates a new transaction.
//     * Suspends the existing transaction if one exists.
//     */
//    @Transactional
//    public void requiresNewDemo() {
//
//        orderRepo.save(new Order("OUTER TRANSACTION", 20.00));
//
//        worker.requiresNew();
//
//        // Outer transaction will roll back.
//        throw new RuntimeException("Outer transaction failed!");
//    }
//
//
//    // ==========================================
//    // 3. SUPPORTS
//    // ==========================================
//
//    /*
//     * Joins an existing transaction.
//     * If none exists, executes without a transaction.
//     */
//    @Transactional(propagation = Propagation.SUPPORTS)
//    public void supports() {
//        orderRepo.save(new Order("SUPPORTS", 30.00));
//    }
//
//
//    // ==========================================
//    // 4. NOT_SUPPORTED
//    // ==========================================
//
//    /*
//     * Suspends an existing transaction.
//     * Executes without a transaction.
//     */
//    @Transactional(propagation = Propagation.NOT_SUPPORTED)
//    public void notSupported() {
//        orderRepo.save(new Order("NOT_SUPPORTED", 40.00));
//    }
//
//
//    // ==========================================
//    // 5. MANDATORY
//    // ==========================================
//
//    /*
//     * Requires an existing transaction.
//     * Throws an exception if there isn't one.
//     */
//    @Transactional(propagation = Propagation.MANDATORY)
//    public void mandatory() {
//        orderRepo.save(new Order("MANDATORY", 50.00));
//    }
//
//
//    // ==========================================
//    // 6. NEVER
//    // ==========================================
//
//    /*
//     * Must NOT execute inside an existing transaction.
//     * Throws an exception if one exists.
//     */
//    @Transactional(propagation = Propagation.NEVER)
//    public void never() {
//        System.out.println("NEVER executed");
//    }
//
//
//    // ==========================================
//    // 7. NESTED
//    // ==========================================
//
//    /*
//     * Uses a savepoint within an existing transaction
//     * when supported by the transaction manager.
//     *
//     * Not generally supported by JpaTransactionManager
//     * for nested JPA transactions.
//     */
//    @Transactional(propagation = Propagation.NESTED)
//    public void nested() {
//        orderRepo.save(new Order("NESTED", 60.00));
//    }
//
//
//    // ==========================================
//    // 8. ISOLATION LEVELS
//    // ==========================================
//
//    @Transactional(isolation = Isolation.READ_UNCOMMITTED)
//    public void readUncommitted() {
//        System.out.println("READ_UNCOMMITTED");
//    }
//
//    @Transactional(isolation = Isolation.READ_COMMITTED)
//    public void readCommitted() {
//        System.out.println("READ_COMMITTED");
//    }
//
//    @Transactional(isolation = Isolation.REPEATABLE_READ)
//    public void repeatableRead() {
//        System.out.println("REPEATABLE_READ");
//    }
//
//    @Transactional(isolation = Isolation.SERIALIZABLE)
//    public void serializable() {
//        System.out.println("SERIALIZABLE");
//    }
//
//
//    // ==========================================
//    // 9. READ ONLY
//    // ==========================================
//
//    /*
//     * Indicates that the transaction is intended
//     * for reading rather than modifying data.
//     */
//    @Transactional(readOnly = true)
//    public void readOnly() {
//        orderRepo.findAll();
//    }
//
//
//    // ==========================================
//    // 10. TIMEOUT
//    // ==========================================
//
//    /*
//     * Transaction timeout in seconds.
//     */
//    @Transactional(timeout = 5)
//    public void timeout() throws InterruptedException {
//
//        System.out.println("Starting transaction...");
//
//        Thread.sleep(7000);
//
//        orderRepo.save(new Order("TIMEOUT", 70.00));
//    }
//
//
//    // ==========================================
//    // 11. ROLLBACK FOR
//    // ==========================================
//
//    /*
//     * By default, Spring rolls back for RuntimeException
//     * and Error, but not checked exceptions.
//     *
//     * rollbackFor includes checked exceptions.
//     */
//    @Transactional(rollbackFor = Exception.class)
//    public void rollbackFor() throws Exception {
//
//        orderRepo.save(new Order("ROLLBACK FOR", 80.00));
//
//        throw new Exception("Checked exception!");
//    }
//
//
//    // ==========================================
//    // 12. NO ROLLBACK FOR
//    // ==========================================
//
//    /*
//     * Explicitly excludes an exception type
//     * from triggering rollback.
//     */
//    @Transactional(noRollbackFor = IllegalArgumentException.class)
//    public void noRollbackFor() {
//
//        orderRepo.save(new Order("NO ROLLBACK FOR", 90.00));
//
//        throw new IllegalArgumentException("This won't trigger rollback!");
//    }
//
//
//    // ==========================================
//    // 13. SELF INVOCATION
//    // ==========================================
//
//    /*
//     * IMPORTANT:
//     *
//     * Calling a transactional method through this
//     * bypasses the Spring proxy.
//     *
//     * Therefore, the inner @Transactional annotation
//     * will not be applied.
//     */
//    public void selfInvocationDemo() {
//
//        try {
//            this.transactionalMethod();
//        } catch (RuntimeException e) {
//            System.out.println("Caught: " + e.getMessage());
//        }
//    }
//
//    @Transactional
//    public void transactionalMethod() {
//
//        orderRepo.save(new Order("SELF INVOCATION", 100.00));
//
//        throw new RuntimeException("Something went wrong!");
//    }
//}
//
//
//// ==========================================
//// SEPARATE SPRING BEAN
//// ==========================================
//
//@Service
//class TransactionWorker {
//
//    private final OrderRepo orderRepo;
//
//    TransactionWorker(OrderRepo orderRepo) {
//        this.orderRepo = orderRepo;
//    }
//
//    @Transactional(propagation = Propagation.REQUIRES_NEW)
//    public void requiresNew() {
//
//        orderRepo.save(new Order("REQUIRES_NEW", 200.00));
//
//        System.out.println("REQUIRES_NEW committed");
//    }
//}