package com.kwai.adclient.kscommerciallogger;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwai.adclient.kscommerciallogger.model.c;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class a {
    private com.kwai.adclient.kscommerciallogger.a.a btb;
    private com.kwai.adclient.kscommerciallogger.a.b btc;
    private JSONObject btd;
    private boolean bte;
    private boolean isDebug;

    /* renamed from: com.kwai.adclient.kscommerciallogger.a$a, reason: collision with other inner class name */
    public static final class C0819a {
        private static a btf;

        public static a XT() {
            if (btf == null) {
                btf = new a((byte) 0);
            }
            return btf;
        }
    }

    public /* synthetic */ a(byte b) {
        this();
    }

    public static a XT() {
        return C0819a.XT();
    }

    private void b(@NonNull c cVar) {
        if (this.btb != null) {
            if (cVar.XX() != null) {
                String str = cVar.XX().value;
            }
            if (cVar.XY() != null) {
                cVar.XY().getValue();
            }
            cVar.Yb();
            b.A(cVar.XZ());
            b.A(cVar.Ya());
        }
    }

    public final JSONObject XU() {
        return this.btd;
    }

    public final boolean XV() {
        return this.bte;
    }

    public final void a(@NonNull com.kwai.adclient.kscommerciallogger.a.a aVar, @NonNull com.kwai.adclient.kscommerciallogger.a.b bVar, @Nullable JSONObject jSONObject, boolean z, boolean z2) {
        this.btb = aVar;
        this.btc = bVar;
        this.btd = jSONObject;
        this.isDebug = z;
        this.bte = z2;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    private a() {
        this.isDebug = false;
        this.bte = false;
    }

    public final void a(c cVar) {
        if (cVar == null) {
            return;
        }
        b(cVar);
        com.kwai.adclient.kscommerciallogger.a.b bVar = this.btc;
        if (bVar != null) {
            bVar.N(cVar.XW(), cVar.toString());
        }
    }
}
