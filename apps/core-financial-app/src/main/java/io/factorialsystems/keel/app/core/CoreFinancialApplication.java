package io.factorialsystems.keel.app.core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * DATA PLANE deployable. Composes ledger + account + transaction + customer +
 * rails + compliance into one runtime. Runs with a LEAST-PRIVILEGE DB role:
 * no DDL, no cross-tenant access. The tenant module is deliberately NOT on this
 * classpath.
 */
@SpringBootApplication(scanBasePackages = "io.factorialsystems.keel")
public class CoreFinancialApplication {
    public static void main(String[] args) {
        SpringApplication.run(CoreFinancialApplication.class, args);
    }
}
