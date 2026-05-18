package com.kwad.sdk.api.loader;

import com.kwad.sdk.api.loader.a;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class l {
    public static int aHB;

    public static class a {
        private int aHC;
        private int aHD;
        private String aHE;
        private String aHF;
        private long aHG;
        private int aHH;
        private String aHI;

        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a as(long j) {
            this.aHG = j;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a cZ(String str) {
            this.aHE = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a da(String str) {
            this.aHF = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a db(String str) {
            this.aHI = str;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a df(int i) {
            this.aHC = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a dg(int i) {
            this.aHD = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a dh(int i) {
            this.aHH = i;
            return this;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public JSONObject toJson() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("load_status", Integer.valueOf(this.aHC));
                jSONObject.putOpt("update_count", Integer.valueOf(this.aHD));
                jSONObject.putOpt("dynamic_version", this.aHE);
                jSONObject.putOpt("download_url", this.aHF);
                jSONObject.putOpt("duration_ms", Long.valueOf(this.aHG));
                jSONObject.putOpt("error_code", Integer.valueOf(this.aHH));
                jSONObject.putOpt(com.hihonor.adsdk.base.g.j.e.a.hnadst, this.aHI);
            } catch (Exception unused) {
            }
            return jSONObject;
        }

        public final String toString() {
            return "MonitorInfo{load_status=" + this.aHC + ", update_count=" + this.aHD + ", dynamic_version='" + this.aHE + "', download_url='" + this.aHF + "', duration_ms=" + this.aHG + ", error_code=" + this.aHH + ", error_msg='" + this.aHI + "'}";
        }

        public /* synthetic */ a(byte b) {
            this();
        }
    }

    public static void a(a.C0772a c0772a) {
        aHB++;
        a(1, c0772a, 0L, 0, "");
    }

    public static void b(a.C0772a c0772a) {
        a(5, c0772a, 0L, 0, "");
    }

    public static void b(a.C0772a c0772a, long j) {
        a(6, c0772a, j, 0, "");
    }

    public static void a(a.C0772a c0772a, long j) {
        a(2, c0772a, j, 0, "");
    }

    public static void b(a.C0772a c0772a, int i, String str) {
        a(7, c0772a, 0L, i, str);
    }

    public static void a(a.C0772a c0772a, long j, String str) {
        a(3, c0772a, j, 0, str);
    }

    public static void a(a.C0772a c0772a, int i, String str) {
        a(4, c0772a, 0L, i, str);
    }

    private static void a(int i, a.C0772a c0772a, long j, int i2, String str) {
        if (c0772a == null) {
            return;
        }
        try {
            JSONObject json = new a((byte) 0).df(i).dg(aHB).cZ(c0772a.sdkVersion).da(c0772a.aGR).as(j).dh(i2).db(str).toJson();
            Objects.toString(json);
            com.kwad.sdk.api.c.g("reportDynamicUpdate", json);
        } catch (Throwable unused) {
        }
    }
}
