package com.miui.zeus.mimo.sdk.common;

import ijiami_1011.NCall;
import java.io.File;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class XiaomiVideoPlayerCache {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f6670a = null;
    public static volatile XiaomiVideoPlayerCache b;

    static {
        NCall.IV(new Object[]{412});
    }

    private XiaomiVideoPlayerCache() {
    }

    public static XiaomiVideoPlayerCache a() {
        return (XiaomiVideoPlayerCache) NCall.IL(new Object[]{413});
    }

    public final boolean b(File file) {
        return NCall.IZ(new Object[]{415, this, file});
    }

    public final boolean a(File file) {
        return NCall.IZ(new Object[]{414, this, file});
    }
}
