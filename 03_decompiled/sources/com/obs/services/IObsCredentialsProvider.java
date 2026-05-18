package com.obs.services;

import com.obs.services.model.ISecurityKey;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public interface IObsCredentialsProvider {
    ISecurityKey getSecurityKey();

    void setSecurityKey(ISecurityKey iSecurityKey);
}
