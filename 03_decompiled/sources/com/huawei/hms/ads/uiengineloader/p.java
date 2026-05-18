package com.huawei.hms.ads.uiengineloader;

import android.content.Context;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class p extends o {

    /* renamed from: a, reason: collision with root package name */
    public static final String f5444a = "p";

    @Override // com.huawei.hms.ads.uiengineloader.o
    public final void a() {
    }

    @Override // com.huawei.hms.ads.uiengineloader.o
    public final void a(Context context) {
        try {
            context.getClassLoader().loadClass("com.huawei.hms.ads.DynamicModuleInitializer").getDeclaredMethod("initializeModule", Context.class).invoke(null, context);
        } catch (Exception e) {
            af.b(f5444a, "failed to init Module " + e.getClass().getSimpleName());
        }
    }
}
