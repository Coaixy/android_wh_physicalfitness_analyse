package com.android.msasdk;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface FreemeIdsSupplier {
    void connect(IConnect iConnect);

    String getAAID(String str);

    String getOAID();

    String getUDID(String str);

    String getVAID(String str);

    boolean isSupported();

    void shutDown();
}
