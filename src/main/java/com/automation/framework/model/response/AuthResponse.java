package com.automation.framework.model.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import java.util.List;

@JsonIgnoreProperties(ignoreUnknown = true)
public record AuthResponse(String responseStatus, String sessionId, int userId, List<AvailableVault> vaultIds,
                           String vaultId) {

    public AuthResponse {
        vaultIds = vaultIds == null ? List.of() : List.copyOf(vaultIds);
    }

    @JsonIgnoreProperties(ignoreUnknown = true)
    public record AvailableVault(int id, String name, String url) {
    }
}