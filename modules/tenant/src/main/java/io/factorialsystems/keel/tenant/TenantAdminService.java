package io.factorialsystems.keel.tenant;

import io.factorialsystems.keel.tenant.command.CreateTenant;
import io.factorialsystems.keel.tenant.command.SuspendTenant;

import java.util.UUID;

/** Published API of the control plane. */
public interface TenantAdminService {
    UUID create(CreateTenant command);
    void suspend(SuspendTenant command);
}
