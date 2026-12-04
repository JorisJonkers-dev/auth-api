package com.jorisjonkers.personalstack.auth.config

import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.Test
import org.springframework.security.oauth2.core.AuthorizationGrantType
import org.springframework.security.oauth2.core.ClientAuthenticationMethod
import org.springframework.security.oauth2.core.oidc.OidcScopes
import java.util.UUID

class RegisteredClientsTest {
    @Test
    fun `app-native is a public PKCE client for Capacitor redirects`() {
        val client = buildAppNativeClient()

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("app-native".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("app-native")
        assertThat(client.clientAuthenticationMethods).containsExactly(ClientAuthenticationMethod.NONE)
        assertThat(client.authorizationGrantTypes)
            .containsExactlyInAnyOrder(
                AuthorizationGrantType.AUTHORIZATION_CODE,
                AuthorizationGrantType.REFRESH_TOKEN,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(
                OidcScopes.OPENID,
                OidcScopes.PROFILE,
                OidcScopes.EMAIL,
            )
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "app.jorisjonkers://callback",
                "capacitor://localhost/callback",
                "http://localhost/callback",
            )
        assertThat(client.postLogoutRedirectUris)
            .containsExactlyInAnyOrder(
                "app.jorisjonkers://callback",
                "capacitor://localhost/callback",
                "http://localhost/callback",
            )
    }

    @Test
    fun `hermes is a public PKCE client whose redirect matches the dashboard callback`() {
        val client = buildHermesClient()

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("hermes".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("hermes")
        // Hermes' dashboard has no client-secret field, so a confidential
        // client could not authenticate at all.
        assertThat(client.clientAuthenticationMethods).containsExactly(ClientAuthenticationMethod.NONE)
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.authorizationGrantTypes)
            .containsExactlyInAnyOrder(
                AuthorizationGrantType.AUTHORIZATION_CODE,
                AuthorizationGrantType.REFRESH_TOKEN,
            )
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(
                OidcScopes.OPENID,
                OidcScopes.PROFILE,
                OidcScopes.EMAIL,
            )
        // Hermes constructs the callback as <public_url>/auth/callback
        // verbatim. If these drift from HERMES_DASHBOARD_PUBLIC_URL in
        // fleet-infra, the login fails at the redirect with a mismatch the
        // dashboard reports only as a generic error.
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://hermes.jorisjonkers.dev/auth/callback",
                "https://hermes.jorisjonkers.test/auth/callback",
            )
    }

    @Test
    fun `tribelt is a confidential PKCE client whose redirect matches the stats callback`() {
        val client = buildTribeltClient("tribelt-test-secret")

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("tribelt".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("tribelt")
        assertThat(client.clientSecret).isEqualTo("{noop}tribelt-test-secret")
        assertThat(client.clientAuthenticationMethods)
            .containsExactlyInAnyOrder(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC,
                ClientAuthenticationMethod.CLIENT_SECRET_POST,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.clientSettings.isRequireAuthorizationConsent).isFalse
        assertThat(client.authorizationGrantTypes)
            .containsExactlyInAnyOrder(
                AuthorizationGrantType.AUTHORIZATION_CODE,
                AuthorizationGrantType.REFRESH_TOKEN,
            )
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(
                OidcScopes.OPENID,
                OidcScopes.PROFILE,
                OidcScopes.EMAIL,
            )
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://tribelt.jorisjonkers.dev/auth/callback",
                "https://tribelt.jorisjonkers.test/auth/callback",
            )
        assertThat(client.postLogoutRedirectUris)
            .containsExactlyInAnyOrder(
                "https://tribelt.jorisjonkers.dev/",
                "https://tribelt.jorisjonkers.test/",
            )
    }

    @Test
    fun `estate-dashboard is a confidential PKCE client whose redirect matches the dashboard callback`() {
        val client = buildEstateDashboardClient("estate-dashboard-test-secret")

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("estate-dashboard".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("estate-dashboard")
        assertThat(client.clientSecret).isEqualTo("{noop}estate-dashboard-test-secret")
        assertThat(client.clientAuthenticationMethods)
            .containsExactlyInAnyOrder(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC,
                ClientAuthenticationMethod.CLIENT_SECRET_POST,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.clientSettings.isRequireAuthorizationConsent).isFalse
        assertThat(client.authorizationGrantTypes)
            .containsExactlyInAnyOrder(
                AuthorizationGrantType.AUTHORIZATION_CODE,
                AuthorizationGrantType.REFRESH_TOKEN,
            )
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(
                OidcScopes.OPENID,
                OidcScopes.PROFILE,
                OidcScopes.EMAIL,
            )
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://estate.jorisjonkers.dev/auth/callback",
                "https://estate.jorisjonkers.test/auth/callback",
            )
        assertThat(client.postLogoutRedirectUris)
            .containsExactlyInAnyOrder(
                "https://estate.jorisjonkers.dev/",
                "https://estate.jorisjonkers.test/",
            )
    }

    @Test
    fun `grimoire is a confidential PKCE client whose redirect matches the sign-in callback`() {
        val client = buildGrimoireClient("grimoire-test-secret")

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("grimoire".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("grimoire")
        assertThat(client.clientSecret).isEqualTo("{noop}grimoire-test-secret")
        assertThat(client.clientAuthenticationMethods)
            .containsExactlyInAnyOrder(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC,
                ClientAuthenticationMethod.CLIENT_SECRET_POST,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.clientSettings.isRequireAuthorizationConsent).isFalse
        assertThat(client.authorizationGrantTypes)
            .containsExactlyInAnyOrder(
                AuthorizationGrantType.AUTHORIZATION_CODE,
                AuthorizationGrantType.REFRESH_TOKEN,
            )
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(
                OidcScopes.OPENID,
                OidcScopes.PROFILE,
                OidcScopes.EMAIL,
            )
        // Grimoire builds the callback as <GRIMOIRE_BASE_URL>/oidc/callback. If these drift from
        // that variable in fleet-infra, sign-in fails at the redirect with a mismatch.
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://grimoire.jorisjonkers.dev/oidc/callback",
                "https://grimoire.jorisjonkers.test/oidc/callback",
            )
    }

    @Test
    fun `grimoire is registered only once a real secret is supplied`() {
        assertThat(grimoireClientOrNull("s3cr3t-from-vault")?.clientId).isEqualTo("grimoire")
        assertThat(grimoireClientOrNull("s3cr3t-from-vault")?.clientSecret).isEqualTo("{noop}s3cr3t-from-vault")
        // No secret: nothing is registered, so there is never a client with a guessable one.
        assertThat(grimoireClientOrNull("")).isNull()
        assertThat(grimoireClientOrNull("   ")).isNull()
        // What the Vault template renders for a key that is not provisioned yet.
        assertThat(grimoireClientOrNull("<no value>")).isNull()
    }

    @Test
    fun `findability-explorer is a confidential PKCE client whose redirect matches the explorer callback`() {
        val client = buildFindabilityExplorerClient("findability-explorer-test-secret")

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("findability-explorer".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("findability-explorer")
        assertThat(client.clientSecret).isEqualTo("{noop}findability-explorer-test-secret")
        assertThat(client.clientAuthenticationMethods)
            .containsExactlyInAnyOrder(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC,
                ClientAuthenticationMethod.CLIENT_SECRET_POST,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.clientSettings.isRequireAuthorizationConsent).isFalse
        assertThat(client.authorizationGrantTypes)
            .containsExactlyInAnyOrder(
                AuthorizationGrantType.AUTHORIZATION_CODE,
                AuthorizationGrantType.REFRESH_TOKEN,
            )
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(
                OidcScopes.OPENID,
                OidcScopes.PROFILE,
                OidcScopes.EMAIL,
            )
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://digital-strategy.jorisjonkers.dev/auth/callback",
                "https://digital-strategy.jorisjonkers.test/auth/callback",
            )
        assertThat(client.postLogoutRedirectUris)
            .containsExactlyInAnyOrder(
                "https://digital-strategy.jorisjonkers.dev/",
                "https://digital-strategy.jorisjonkers.test/",
            )
        assertThat(client.tokenSettings.isReuseRefreshTokens).isFalse
    }

    @Test
    fun `findability-explorer is registered only once a real secret is supplied`() {
        assertThat(findabilityExplorerClientOrNull("s3cr3t-from-vault")?.clientId).isEqualTo("findability-explorer")
        assertThat(findabilityExplorerClientOrNull("s3cr3t-from-vault")?.clientSecret)
            .isEqualTo("{noop}s3cr3t-from-vault")
        // No secret: nothing is registered, so there is never a client with a guessable one.
        assertThat(findabilityExplorerClientOrNull("")).isNull()
        assertThat(findabilityExplorerClientOrNull("   ")).isNull()
        // What the Vault template renders for a key that is not provisioned yet.
        assertThat(findabilityExplorerClientOrNull("<no value>")).isNull()
    }

    @Test
    fun `litellm is a confidential PKCE client pinned to the proxy's SSO callback`() {
        val client = buildLitellmClient("litellm-test-secret")

        assertThat(client.clientId).isEqualTo("litellm")
        assertThat(client.clientSecret).isEqualTo("{noop}litellm-test-secret")
        assertThat(client.clientAuthenticationMethods)
            .containsExactlyInAnyOrder(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC,
                ClientAuthenticationMethod.CLIENT_SECRET_POST,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.clientSettings.isRequireAuthorizationConsent).isFalse
        assertThat(client.authorizationGrantTypes).containsExactly(AuthorizationGrantType.AUTHORIZATION_CODE)
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(OidcScopes.OPENID, OidcScopes.PROFILE, OidcScopes.EMAIL)
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://litellm.jorisjonkers.dev/sso/callback",
                "https://litellm.jorisjonkers.test/sso/callback",
            )
    }

    @Test
    fun `litellm is registered only once a real secret is supplied`() {
        assertThat(litellmClientOrNull("s3cr3t-from-vault")?.clientId).isEqualTo("litellm")
        assertThat(litellmClientOrNull("")).isNull()
        assertThat(litellmClientOrNull("   ")).isNull()
        assertThat(litellmClientOrNull("<no value>")).isNull()
    }

    @Test
    fun `omnigent is a confidential PKCE client pinned to the server's sign-in callback`() {
        val client = buildOmnigentClient("omnigent-test-secret")

        assertThat(client.id).isEqualTo(UUID.nameUUIDFromBytes("omnigent".toByteArray()).toString())
        assertThat(client.clientId).isEqualTo("omnigent")
        assertThat(client.clientSecret).isEqualTo("{noop}omnigent-test-secret")
        assertThat(client.clientAuthenticationMethods)
            .containsExactlyInAnyOrder(
                ClientAuthenticationMethod.CLIENT_SECRET_BASIC,
                ClientAuthenticationMethod.CLIENT_SECRET_POST,
            )
        assertThat(client.clientSettings.isRequireProofKey).isTrue
        assertThat(client.clientSettings.isRequireAuthorizationConsent).isFalse
        assertThat(client.authorizationGrantTypes).containsExactly(AuthorizationGrantType.AUTHORIZATION_CODE)
        assertThat(client.scopes)
            .containsExactlyInAnyOrder(OidcScopes.OPENID, OidcScopes.PROFILE, OidcScopes.EMAIL)
        // Omnigent builds the callback as <OMNIGENT_OIDC_REDIRECT_URI>, its public URL plus
        // /auth/callback; the desktop and mobile apps sign in through the server, not here.
        assertThat(client.redirectUris)
            .containsExactlyInAnyOrder(
                "https://omnigent.jorisjonkers.dev/auth/callback",
                "https://omnigent.jorisjonkers.test/auth/callback",
            )
    }

    @Test
    fun `omnigent is registered only once a real secret is supplied`() {
        assertThat(omnigentClientOrNull("s3cr3t-from-vault")?.clientId).isEqualTo("omnigent")
        assertThat(omnigentClientOrNull("")).isNull()
        assertThat(omnigentClientOrNull("   ")).isNull()
        assertThat(omnigentClientOrNull("<no value>")).isNull()
    }
}
