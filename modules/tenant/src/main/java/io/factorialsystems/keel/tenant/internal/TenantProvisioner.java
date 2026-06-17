package io.factorialsystems.keel.tenant.internal;

import org.springframework.stereotype.Component;

import java.util.UUID;

/**
 * Provisioning saga (stub): register -> create schema -> run module migrations
 * -> create Keycloak client -> mark ACTIVE -> emit tenant.created, with
 * compensation on failure. Multi-tenant schema migration is its own ADR (0010).
 * Runs with a privileged DB role, isolated in the tenant-admin-app deployable.
 */
@Component
class TenantProvisioner {
    UUID provision(String name) {
        throw new UnsupportedOperationException("Tenant provisioning saga - to be implemented");
    }
}
