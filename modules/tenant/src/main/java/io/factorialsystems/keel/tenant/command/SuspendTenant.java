package io.factorialsystems.keel.tenant.command;

import java.util.UUID;

public record SuspendTenant(UUID tenantId, String reason) {}
