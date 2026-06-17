package io.factorialsystems.keel.tenant.internal;

import io.factorialsystems.keel.tenant.TenantAdminService;
import io.factorialsystems.keel.tenant.command.CreateTenant;
import io.factorialsystems.keel.tenant.command.SuspendTenant;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
class TenantAdminServiceImpl implements TenantAdminService {

    private final TenantProvisioner provisioner;

    TenantAdminServiceImpl(TenantProvisioner provisioner) {
        this.provisioner = provisioner;
    }

    @Override
    public UUID create(CreateTenant command) {
        throw new UnsupportedOperationException("Create tenant - to be implemented");
    }

    @Override
    public void suspend(SuspendTenant command) {
        throw new UnsupportedOperationException("Suspend tenant - to be implemented");
    }
}
