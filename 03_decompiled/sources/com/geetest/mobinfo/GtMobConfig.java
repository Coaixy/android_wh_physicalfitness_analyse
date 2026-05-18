package com.geetest.mobinfo;

import java.util.HashMap;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class GtMobConfig implements ConfigInterface {
    private boolean globalHelper;
    private Map<String, Object> mobConfigMap;
    private Map<String, Object> mobDataMap;
    private Map<String, Object> mobDeviceMap;
    private Map<String, Object> mobMap;

    public static class Builder {
        private boolean globalHelper = false;
        private Map<String, Object> mobMap = new HashMap();
        private Map<String, Object> mobDeviceMap = new HashMap();
        private Map<String, Object> mobDataMap = new HashMap();
        private Map<String, Object> mobConfigMap = new HashMap();

        public Builder addConfigParam(String str, Object obj) {
            this.mobConfigMap.put(str, obj);
            return this;
        }

        public Builder addDataOutParam(String str, Object obj) {
            this.mobDataMap.put(str, obj);
            return this;
        }

        public Builder addDeviceOutParam(String str, Object obj) {
            this.mobDeviceMap.put(str, obj);
            return this;
        }

        public Builder addParam(String str, Object obj) {
            this.mobMap.put(str, obj);
            return this;
        }

        public GtMobConfig build() {
            return new GtMobConfig(this);
        }

        public Builder setGlobalHelper(boolean z) {
            this.globalHelper = z;
            return this;
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    @Override // com.geetest.mobinfo.ConfigInterface
    public boolean getGlobalHelper() {
        return this.globalHelper;
    }

    @Override // com.geetest.mobinfo.ConfigInterface
    public Map<String, Object> getMobConfigMap() {
        return this.mobConfigMap;
    }

    @Override // com.geetest.mobinfo.ConfigInterface
    public Map<String, Object> getMobDataMap() {
        return this.mobDataMap;
    }

    @Override // com.geetest.mobinfo.ConfigInterface
    public Map<String, Object> getMobDeviceMap() {
        return this.mobDeviceMap;
    }

    @Override // com.geetest.mobinfo.ConfigInterface
    public Map<String, Object> getMobMap() {
        return this.mobMap;
    }

    private GtMobConfig(Builder builder) {
        this.mobMap = builder.mobMap;
        this.mobDeviceMap = builder.mobDeviceMap;
        this.mobDataMap = builder.mobDataMap;
        this.globalHelper = builder.globalHelper;
        this.mobConfigMap = builder.mobConfigMap;
    }
}
