package com.jorisjonkers.personalstack.auth.config

import org.springframework.security.oauth2.core.AuthorizationGrantType
import org.springframework.security.oauth2.core.ClientAuthenticationMethod
import org.springframework.security.oauth2.core.oidc.OidcScopes
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient

// The Omnigent agent server at omnigent.jorisjonkers.dev: a confidential client that also sends
// PKCE, the tribelt shape. Omnigent runs its own OIDC flow (callback /auth/callback) from an
// anonymous route and keeps its own session cookie, so it needs no refresh token. Its desktop and
// mobile apps sign in through the server, so the server's callback is the only redirect. The
// OMNIGENT grant is enforced at the authorize endpoint.
// Built only through omnigentClientOrNull: there is no fallback secret.
fun buildOmnigentClient(secret: String): RegisteredClient =
    RegisteredClient
        .withId(deterministicId("omnigent"))
        .clientId("omnigent")
        .clientSecret("{noop}$secret")
        .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_BASIC)
        .clientAuthenticationMethod(ClientAuthenticationMethod.CLIENT_SECRET_POST)
        .authorizationGrantType(AuthorizationGrantType.AUTHORIZATION_CODE)
        .redirectUri("https://omnigent.jorisjonkers.dev/auth/callback")
        .redirectUri("https://omnigent.jorisjonkers.test/auth/callback")
        .scope(OidcScopes.OPENID)
        .scope(OidcScopes.PROFILE)
        .scope(OidcScopes.EMAIL)
        .clientSettings(noConsentSettings(requirePkce = true))
        .tokenSettings(defaultTokenSettings())
        .build()

// No fallback secret, the grimoire shape: until its Vault key is provisioned the client is not
// registered at all, rather than registered with a secret anybody could guess.
fun omnigentClientOrNull(secret: String): RegisteredClient? =
    secret.takeIf { it.isNotBlank() && it != UNPROVISIONED_SECRET }?.let(::buildOmnigentClient)
