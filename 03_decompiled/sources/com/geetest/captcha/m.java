package com.geetest.captcha;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public enum m {
    LOAD_NO_CACHE,
    FOLLOW_WEBVIEW_DEFAULT,
    LOAD_CACHE_ELSE_NETWORK;

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f4247a;

        static {
            int[] iArr = new int[m.values().length];
            f4247a = iArr;
            try {
                iArr[m.LOAD_NO_CACHE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4247a[m.FOLLOW_WEBVIEW_DEFAULT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4247a[m.LOAD_CACHE_ELSE_NETWORK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public int toWebViewCacheModeInt() {
        int i = a.f4247a[ordinal()];
        if (i == 1) {
            return 2;
        }
        if (i != 2) {
            return i != 3 ? 0 : 1;
        }
        return -1;
    }
}
