package com.yfanads.android.adx;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public abstract class CustomController {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public long f12448a;
        public long b;
    }

    public abstract boolean canBootMark();

    public abstract boolean canCloseAppReceiver();

    public abstract boolean canUseAndroidId();

    public abstract boolean canUseAppList();

    public abstract boolean canUseLocation();

    public abstract boolean canUseMacAddress();

    public abstract boolean canUseOaid();

    public abstract boolean canUsePhoneState();

    public abstract boolean canUseStoragePermission();

    public abstract boolean canUseWriteExternal();

    public String devAndroidId() {
        return "";
    }

    public List<String> devAppList() {
        return null;
    }

    public abstract String devImei();

    public String devMacAddress() {
        return "";
    }

    public abstract String devOaid();

    public abstract boolean limitPersonal();

    public abstract a location();
}
