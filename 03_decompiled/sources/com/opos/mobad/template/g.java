package com.opos.mobad.template;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    private static a f9088a;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f9089a = false;
    }

    public static void a(a aVar) {
        f9088a = aVar;
    }

    public static boolean a() {
        if (f9088a == null) {
            com.opos.cmn.an.f.a.b("TemplateManager", "shouldCheckViewMockClick:false");
            return false;
        }
        com.opos.cmn.an.f.a.b("TemplateManager", "shouldCheckViewMockClick:" + f9088a.f9089a);
        return f9088a.f9089a;
    }
}
