package com.opos.mobad.cmn.func.adhandler.a;

import android.text.TextUtils;
import com.opos.mobad.model.data.MaterialData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public abstract class b implements e {

    /* renamed from: a, reason: collision with root package name */
    public final String f8096a;

    public static class a extends b {
        public a(String str) {
            super(str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 11;
        }
    }

    /* renamed from: com.opos.mobad.cmn.func.adhandler.a.b$b, reason: collision with other inner class name */
    public static class C0922b extends b {
        public C0922b(String str) {
            super(str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 9;
        }
    }

    public static class c extends b {
        public c(String str) {
            super(str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 18;
        }
    }

    public static class d extends b {
        public d(String str) {
            super(str);
        }

        @Override // com.opos.mobad.cmn.func.adhandler.a.e
        public int b() {
            return 5;
        }
    }

    public b(String str) {
        this.f8096a = str;
    }

    public static com.opos.mobad.cmn.func.adhandler.a.a.a a(MaterialData materialData) {
        return new com.opos.mobad.cmn.func.adhandler.a.a.a(materialData != null ? materialData.q() : "", materialData != null ? materialData.ag() : "");
    }

    public static C0922b b(String str) {
        return new C0922b(str);
    }

    public static a c(String str) {
        return new a(str);
    }

    public static d a(String str) {
        return new d(str);
    }

    public boolean a() {
        return !TextUtils.isEmpty(this.f8096a);
    }
}
