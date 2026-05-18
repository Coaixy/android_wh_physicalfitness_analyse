package com.obs.services.internal.security;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class ProviderCredentialThreadContext {
    private static ThreadLocal<ProviderCredentials> context = new ThreadLocal<>();

    public static class ProviderCredentialThreadContextHolder {
        private static ProviderCredentialThreadContext instance = new ProviderCredentialThreadContext();

        private ProviderCredentialThreadContextHolder() {
        }
    }

    public static ProviderCredentialThreadContext getInstance() {
        return ProviderCredentialThreadContextHolder.instance;
    }

    public void clearProviderCredentials() {
        context.remove();
    }

    public ProviderCredentials getProviderCredentials() {
        return context.get();
    }

    public void setProviderCredentials(ProviderCredentials providerCredentials) {
        context.set(providerCredentials);
    }

    private ProviderCredentialThreadContext() {
    }
}
