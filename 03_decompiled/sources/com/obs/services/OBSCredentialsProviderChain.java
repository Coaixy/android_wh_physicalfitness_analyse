package com.obs.services;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class OBSCredentialsProviderChain extends DefaultCredentialsProviderChain {
    public OBSCredentialsProviderChain() {
        this(true);
    }

    public OBSCredentialsProviderChain(boolean z) {
        super(z, new EnvironmentVariableObsCredentialsProvider(), new EcsObsCredentialsProvider());
    }
}
