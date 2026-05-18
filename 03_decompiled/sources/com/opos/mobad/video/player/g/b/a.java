package com.opos.mobad.video.player.g.b;

import android.content.Context;
import android.text.TextUtils;
import com.opos.mobad.d.a;
import com.opos.mobad.f.e;
import com.opos.mobad.model.data.AdItemData;
import com.opos.mobad.model.data.FloatLayerData;
import com.opos.mobad.model.data.MaterialData;
import com.opos.mobad.template.a;
import com.opos.mobad.template.h.o;
import com.opos.mobad.template.h.r;
import com.opos.mobad.video.player.g.a.c;
import com.opos.mobad.video.player.g.a.d;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static a f9741a;
    private com.opos.mobad.d.a b = new com.opos.mobad.d.a() { // from class: com.opos.mobad.video.player.g.b.a.1
        @Override // com.opos.mobad.d.a
        public void a(String str, String str2, int i, int i2, a.InterfaceC0929a interfaceC0929a) {
            e.a().a(str, str2, i, i2, interfaceC0929a);
        }

        @Override // com.opos.mobad.d.a
        public void a(String str, String str2, a.InterfaceC0929a interfaceC0929a) {
            e.a().a(str, str2, interfaceC0929a);
        }
    };

    private a() {
    }

    public static int a(Context context, AdItemData adItemData) {
        MaterialData materialData;
        FloatLayerData R;
        if (context == null || adItemData == null || adItemData.i() == null || (materialData = adItemData.i().get(0)) == null || (R = materialData.R()) == null) {
            return 0;
        }
        int aa = materialData.aa();
        if (!a(R, aa) && !b(R, aa)) {
            return materialData.aa();
        }
        return a(context, adItemData, aa);
    }

    private static final boolean b(FloatLayerData floatLayerData) {
        if (floatLayerData.d() != null && floatLayerData.d().size() > 0 && floatLayerData.d().get(0) != null && !TextUtils.isEmpty(floatLayerData.d().get(0).a())) {
            try {
                return !e.a().a(floatLayerData.d().get(0).a());
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private static int a(Context context, AdItemData adItemData, int i) {
        int K = adItemData.K();
        boolean a2 = K != 0 ? K != 1 : a(context);
        com.opos.cmn.an.f.a.b("FloatLayerTemplateFactory", "check float endPage but material unused " + i);
        return a2 ? 1 : 2;
    }

    private static boolean b(FloatLayerData floatLayerData, int i) {
        return i == 5 && a(floatLayerData);
    }

    public com.opos.mobad.template.a a(Context context, int i, a.InterfaceC0977a interfaceC0977a) {
        com.opos.mobad.template.a a2;
        switch (i) {
            case 3:
                return new d(context, i, interfaceC0977a, this.b);
            case 4:
                return new c(context, i, interfaceC0977a, this.b);
            case 5:
                return null;
            case 6:
                a2 = r.a(context, this.b, i);
                break;
            case 7:
                a2 = o.a(context, this.b, i);
                break;
            case 8:
                a2 = o.b(context, this.b, i);
                break;
            default:
                return new com.opos.mobad.video.player.g.a.b(context, i, interfaceC0977a, this.b);
        }
        a2.a(interfaceC0977a);
        return a2;
    }

    public com.opos.mobad.template.a a(Context context, AdItemData adItemData, a.InterfaceC0977a interfaceC0977a) {
        return a(context, a(context, adItemData), interfaceC0977a);
    }

    public static final a a() {
        a aVar;
        a aVar2 = f9741a;
        if (aVar2 != null) {
            return aVar2;
        }
        synchronized (a.class) {
            try {
                aVar = f9741a;
                if (aVar == null) {
                    aVar = new a();
                    f9741a = aVar;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return aVar;
    }

    public static boolean a(Context context) {
        int i;
        return context == null || (i = com.opos.cmn.an.h.f.a.i(context)) == 0 || i == 180;
    }

    public static final boolean a(FloatLayerData floatLayerData) {
        if (floatLayerData.e() != null && floatLayerData.e().size() > 0 && floatLayerData.e().get(0) != null && !TextUtils.isEmpty(floatLayerData.e().get(0).a())) {
            try {
                return !e.a().a(floatLayerData.e().get(0).a());
            } catch (Exception unused) {
            }
        }
        return true;
    }

    private static boolean a(FloatLayerData floatLayerData, int i) {
        return (i == 4 || i == 3) && b(floatLayerData);
    }
}
