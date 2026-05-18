package com.obs.services.model;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class KeyAndVersion {
    private String key;
    private String version;

    public KeyAndVersion(String str, String str2) {
        this.key = str;
        this.version = str2;
    }

    public String getKey() {
        return this.key;
    }

    public String getVersion() {
        return this.version;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setVersion(String str) {
        this.version = str;
    }

    public String toString() {
        return "KeyAndVersion [key=" + this.key + ", version=" + this.version + "]";
    }

    public KeyAndVersion(String str) {
        this(str, null);
    }
}
