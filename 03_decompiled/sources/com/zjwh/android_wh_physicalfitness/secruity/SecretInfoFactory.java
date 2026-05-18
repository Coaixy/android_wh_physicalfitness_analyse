package com.zjwh.android_wh_physicalfitness.secruity;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class SecretInfoFactory {
    public static final String SECRET_TYPE_AIJIAMI = "ajm";
    public static final String SECRET_TYPE_NETEASE = "netease";

    public static ISecretManager createSecretManager(String type) {
        int hashCode = type.hashCode();
        if (hashCode != 96612) {
            if (hashCode == 1842935563) {
                type.equals(SECRET_TYPE_NETEASE);
            }
        } else if (type.equals(SECRET_TYPE_AIJIAMI)) {
            return new AJMManager();
        }
        return new NeteaseManager();
    }
}
