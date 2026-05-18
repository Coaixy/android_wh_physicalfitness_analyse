package com.kwad.sdk.core.adlog.c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.ksad.json.annotation.KsJson;
import com.kwad.sdk.core.adlog.a;
import com.kwad.sdk.core.report.h;
import com.kwad.sdk.core.response.model.AdTemplate;
import com.kwad.sdk.utils.al;
import org.json.JSONObject;

@KsJson
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class a extends com.kwad.sdk.core.response.a.a {
    public long QP;
    public String Qk;
    public a.C0779a Ql;
    public int aJX;
    public String aLA;
    public String aLB;
    public String aLC;
    public int aLD;
    public int aLE;
    public int aLG;
    public String aLH;
    public int aLI;
    public int aLJ;
    public String aLL;
    public int aLM;
    public int aLN;
    public String aLO;
    public String aLP;
    public int aLQ;
    public int aLR;
    public long aLS;
    public long aLT;
    public int aLW;
    public int aLX;
    public String aLZ;
    public JSONObject aLr;
    public int aLs;
    public int aLt;
    public int aLu;
    public int aLv;
    public String aLw;
    public int aMb;
    public int aMc;
    public int aMd;
    public int aMe;
    public String aMg;
    public int acN;

    @NonNull
    public AdTemplate adTemplate;
    public int adnMaterialType;
    public String adnMaterialUrl;
    public String adnName;
    public int adnType;
    public int downloadSource;
    public int mO;
    public al.a mQ;
    public double mR;
    public long zw;
    public long aLx = -1;
    public int aLy = -1;
    public long aLz = -1;
    public int aLF = -1;
    public int Qm = 0;
    public String aLK = "";
    public int aLU = -1;
    public int aLV = -1;
    public int downloadStatus = 0;
    public int aLY = -1;
    public int Qj = -1;
    public int aMa = -1;
    public int adxResult = -1;
    public int Qn = -1;
    public int aMf = 0;

    public static a Jb() {
        return new a();
    }

    public final a.C0779a Jc() {
        return this.Ql;
    }

    public final void a(@Nullable h hVar) {
        if (hVar != null) {
            this.aMg = hVar.MU();
        }
    }

    public final a ax(long j) {
        this.zw = j;
        return this;
    }

    public final a ay(long j) {
        this.QP = j;
        return this;
    }

    public final void dL(int i) {
        if (i == 0) {
            this.aMc = 1;
        } else if (i == 1) {
            this.aMc = 2;
        } else {
            if (i != 2) {
                return;
            }
            this.aMc = 3;
        }
    }

    public final a dM(int i) {
        this.mO = i;
        return this;
    }

    public final a dN(int i) {
        this.Qm = i;
        return this;
    }

    public final a dO(int i) {
        this.Qn = i;
        return this;
    }

    public final a dP(int i) {
        this.Qj = i;
        return this;
    }

    public final a dQ(int i) {
        this.acN = i;
        return this;
    }

    public final a dR(int i) {
        this.aLM = i;
        return this;
    }

    public final a dZ(String str) {
        this.Qk = str;
        return this;
    }

    public final void e(AdTemplate adTemplate, String str, String str2) {
        a.C0779a c0779a = this.Ql;
        if (c0779a == null) {
            a.C0779a c0779a2 = new a.C0779a();
            this.Ql = c0779a2;
            c0779a2.a(adTemplate, null, null, null);
        } else if (c0779a.aKS == null) {
            c0779a.a(adTemplate, null, null, null);
        }
    }

    public final a a(a.C0779a c0779a) {
        this.Ql = c0779a;
        return this;
    }

    public final a e(al.a aVar) {
        this.mQ = aVar;
        return this;
    }
}
