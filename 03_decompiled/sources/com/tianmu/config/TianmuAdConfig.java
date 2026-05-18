package com.tianmu.config;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class TianmuAdConfig {
    private static volatile TianmuAdConfig b;

    /* renamed from: a, reason: collision with root package name */
    private String f10820a;

    private TianmuAdConfig() {
    }

    public static TianmuAdConfig getInstance() {
        if (b == null) {
            synchronized (TianmuAdConfig.class) {
                try {
                    if (b == null) {
                        b = new TianmuAdConfig();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return b;
    }

    public String getMachineId() {
        return this.f10820a;
    }

    public void initMachineId(String str) {
        this.f10820a = str;
    }
}
