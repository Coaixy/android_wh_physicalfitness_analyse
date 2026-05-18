package com.opos.cmn.an.custom.policy;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class PolicyConfig {
    public final Map<String, Boolean> canReadUserDataMap;

    public static class Builder {

        /* renamed from: a, reason: collision with root package name */
        private Map<String, Boolean> f7211a;

        public PolicyConfig build() {
            return new PolicyConfig(this);
        }

        public Builder setCanReadUserDataMap(Map<String, Boolean> map) {
            if (map != null && map.size() > 0) {
                Map<String, Boolean> map2 = this.f7211a;
                if (map2 == null) {
                    this.f7211a = new HashMap();
                } else {
                    map2.clear();
                }
                this.f7211a.putAll(map);
            }
            return this;
        }
    }

    public static class UserData {
        public static final String KEY_ANDROID_ID = "opos_android_id";
        public static final String KEY_IMEI = "opos_imei";
        public static final String KEY_SN = "opos_sn";
    }

    private PolicyConfig(Builder builder) {
        this.canReadUserDataMap = builder.f7211a;
    }

    public String toString() {
        return "PolicyConfig{canReadUserDataMap=" + this.canReadUserDataMap + '}';
    }
}
