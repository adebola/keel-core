package io.factorialsystems.keel.app.tenantadmin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * CONTROL PLANE deployable. Hosts the tenant module only. Runs with a PRIVILEGED
 * DB role (CREATE SCHEMA / DDL) and Keycloak-admin rights for provisioning -
 * privileges the data plane must never hold. Separate process = least privilege.
 */
@SpringBootApplication(scanBasePackages = "io.factorialsystems.keel")
public class TenantAdminApplication {
    public static void main(String[] args) {
        SpringApplication.run(TenantAdminApplication.class, args);
    }
}
