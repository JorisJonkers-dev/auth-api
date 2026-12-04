package com.jorisjonkers.personalstack.auth.domain.model

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource

class ServicePermissionTest {
    @ParameterizedTest(name = "fromHost({0}) = {1}")
    @CsvSource(
        "vault.jorisjonkers.dev, VAULT",
        "vault.jorisjonkers.test, VAULT",
        "stalwart.jorisjonkers.dev, MAIL",
        "stalwart.jorisjonkers.test, MAIL",
        "n8n.jorisjonkers.dev, N8N",
        "grafana.jorisjonkers.dev, GRAFANA",
        "dashboard.jorisjonkers.dev, DASHBOARD",
        "dashboard.jorisjonkers.test, DASHBOARD",
        "traefik.jorisjonkers.dev, TRAEFIK",
        "traefik.jorisjonkers.test, TRAEFIK",
        "agents.jorisjonkers.dev, AGENTS",
        "agents-ws.jorisjonkers.dev, AGENTS",
        "status.jorisjonkers.dev, STATUS",
        "jellyfin.jorisjonkers.dev, JELLYFIN",
        "jellyseerr.jorisjonkers.dev, JELLYSEERR",
        "sonarr.jorisjonkers.dev, SONARR",
        "radarr.jorisjonkers.dev, RADARR",
        "bazarr.jorisjonkers.dev, BAZARR",
        "prowlarr.jorisjonkers.dev, PROWLARR",
        "qbittorrent.jorisjonkers.dev, QBITTORRENT",
        "immich.jorisjonkers.dev, IMMICH",
        "adguard.jorisjonkers.dev, ADGUARD",
        "wolf.jorisjonkers.dev, WOLF",
        "wolf.jorisjonkers.test, WOLF",
        "notes.jorisjonkers.dev, NOTES",
        "notes.jorisjonkers.test, NOTES",
        "hermes.jorisjonkers.dev, HERMES",
        "hermes.jorisjonkers.test, HERMES",
        "overleaf.jorisjonkers.dev, OVERLEAF",
        "overleaf.jorisjonkers.test, OVERLEAF",
        "tribelt.jorisjonkers.dev, TRIBELT",
        "tribelt.jorisjonkers.test, TRIBELT",
        "grimoire.jorisjonkers.dev, GRIMOIRE",
        "grimoire.jorisjonkers.test, GRIMOIRE",
        "digital-strategy.jorisjonkers.dev, FINDABILITY_EXPLORER",
        "digital-strategy.jorisjonkers.test, FINDABILITY_EXPLORER",
        "hindsight.jorisjonkers.dev, MEMORY_PRIVATE",
        "hindsight-private.jorisjonkers.dev, MEMORY_PRIVATE",
        "hindsight-api.jorisjonkers.dev, MEMORY_API",
        "memory-mcp.jorisjonkers.dev, MEMORY_MCP",
        "litellm.jorisjonkers.dev, LITELLM",
        "litellm.jorisjonkers.test, LITELLM",
        "omnigent.jorisjonkers.dev, OMNIGENT",
        "omnigent.jorisjonkers.test, OMNIGENT",
    )
    fun `fromHost resolves production and local dev hostnames`(
        host: String,
        expectedName: String,
    ) {
        val result = ServicePermission.fromHost(host)
        assertThat(result).isNotNull
        assertThat(result!!.name).isEqualTo(expectedName)
    }

    @Test
    fun `fromHost returns null for unknown host`() {
        assertThat(ServicePermission.fromHost("unknown.jorisjonkers.dev")).isNull()
    }

    @Test
    fun `fromHost no longer maps the retired knowledge base host`() {
        assertThat(ServicePermission.fromHost("kb.jorisjonkers.dev")).isNull()
    }

    @Test
    fun `fromHost returns null for null input`() {
        assertThat(ServicePermission.fromHost(null)).isNull()
    }

    @Test
    fun `fromHost returns null for blank input`() {
        assertThat(ServicePermission.fromHost("")).isNull()
    }

    @Test
    fun `fromHost is case-insensitive`() {
        assertThat(ServicePermission.fromHost("VAULT.jorisjonkers.dev")).isEqualTo(ServicePermission.VAULT)
    }
}
