package com.kwad.sdk.crash;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class c {
    private static final String TAG = "c";
    public final String MM;
    public final boolean aFJ;
    public final boolean bcC;
    public final boolean bcD;
    public final com.kwad.sdk.crash.model.c bcG;
    public final com.kwad.sdk.crash.model.a bcH;
    public final h bcI;
    public final String[] bcJ;
    public final String[] bcK;
    public final boolean bcL;
    public final f bcM;
    public final String bcN;
    public final String bcO;
    public final String bcP;
    public final String bcQ;
    public final String bcR;
    public final String bcS;
    public final String bcT;
    public final String bcU;
    public final String bcV;
    public final List<com.kwad.sdk.crash.a> bcW;
    public final double bcx;
    public final String channel;
    public final Context context;
    public final String platform;
    public final String sdkVersion;

    public static class a {
        private String MM;
        private int aVI;
        private String appId;
        private String appName;
        private String appPackageName;
        private String appVersion;
        private f bcM;
        private String bcN;
        private String bcO;
        private String bcP;
        private String bcQ;
        private String bcR;
        private String bcX;
        private h bcY;
        private String[] bcZ;
        public String[] bda;
        private String channel;
        private Context context;
        private String platform;
        private String sdkApiVersion;
        private int sdkApiVersionCode;
        public int sdkType;
        private String sdkVersion;
        private boolean bcL = false;
        private boolean bcC = false;
        private boolean bcD = false;
        private boolean aFJ = false;
        private String bcS = "";
        private String bcT = "";
        private String bcU = "";
        private String bcV = "";
        private List<com.kwad.sdk.crash.a> bcW = new ArrayList();
        private double bcx = 1.0d;

        public final a N(List<String> list) {
            for (String str : list) {
                if (!TextUtils.isEmpty(str)) {
                    try {
                        JSONObject jSONObject = new JSONObject(str);
                        com.kwad.sdk.crash.a aVar = new com.kwad.sdk.crash.a();
                        aVar.parseJson(jSONObject);
                        this.bcW.add(aVar);
                    } catch (Exception e) {
                        com.kwad.sdk.core.d.c.w(c.TAG, Log.getStackTraceString(e));
                    }
                }
            }
            return this;
        }

        public final c PS() {
            return new c(this, (byte) 0);
        }

        public final a bV(boolean z) {
            this.bcC = z;
            return this;
        }

        public final a bW(boolean z) {
            this.bcD = z;
            return this;
        }

        public final a bX(boolean z) {
            this.aFJ = z;
            return this;
        }

        public final a cv(Context context) {
            this.context = context;
            return this;
        }

        public final a eL(int i) {
            this.aVI = i;
            return this;
        }

        public final a eM(int i) {
            this.sdkApiVersionCode = i;
            return this;
        }

        public final a eN(int i) {
            this.sdkType = 1;
            return this;
        }

        public final a fU(String str) {
            this.bcS = str;
            return this;
        }

        public final a fV(String str) {
            this.bcT = str;
            return this;
        }

        public final a fW(String str) {
            this.platform = str;
            return this;
        }

        public final a fX(String str) {
            this.bcN = str;
            return this;
        }

        public final a fY(String str) {
            this.MM = str;
            return this;
        }

        public final a fZ(String str) {
            this.channel = str;
            return this;
        }

        public final a ga(String str) {
            this.bcR = str;
            return this;
        }

        public final a gb(String str) {
            this.bcX = str;
            return this;
        }

        public final a gc(String str) {
            this.sdkVersion = str;
            return this;
        }

        public final a gd(String str) {
            this.sdkApiVersion = str;
            return this;
        }

        public final a ge(String str) {
            this.appPackageName = str;
            return this;
        }

        public final a gf(String str) {
            this.appId = str;
            return this;
        }

        public final a gg(String str) {
            this.appName = str;
            return this;
        }

        public final a gh(String str) {
            this.appVersion = str;
            return this;
        }

        public final a gi(String str) {
            this.bcO = str;
            return this;
        }

        public final a gj(String str) {
            this.bcP = str;
            return this;
        }

        public final a gk(String str) {
            this.bcU = str;
            return this;
        }

        public final a gl(String str) {
            this.bcV = str;
            return this;
        }

        public final a a(f fVar) {
            this.bcM = fVar;
            return this;
        }

        public final a d(String[] strArr) {
            this.bcZ = strArr;
            return this;
        }

        public final a e(String[] strArr) {
            this.bda = strArr;
            return this;
        }

        public final a k(double d) {
            this.bcx = d;
            return this;
        }

        public final a a(h hVar) {
            this.bcY = hVar;
            return this;
        }
    }

    public /* synthetic */ c(a aVar, byte b) {
        this(aVar);
    }

    public final f PQ() {
        return this.bcM;
    }

    public final boolean isDebugMode() {
        return this.bcL;
    }

    private c(a aVar) {
        com.kwad.sdk.crash.model.c cVar = new com.kwad.sdk.crash.model.c();
        this.bcG = cVar;
        com.kwad.sdk.crash.model.a aVar2 = new com.kwad.sdk.crash.model.a();
        this.bcH = aVar2;
        ArrayList arrayList = new ArrayList();
        this.bcW = arrayList;
        this.bcL = aVar.bcL;
        this.bcC = aVar.bcC;
        this.bcD = aVar.bcD;
        this.aFJ = aVar.aFJ;
        this.bcS = aVar.bcS;
        this.bcT = aVar.bcT;
        this.bcU = aVar.bcU;
        this.bcV = aVar.bcV;
        this.context = aVar.context;
        this.bcM = aVar.bcM;
        this.platform = aVar.platform;
        this.bcN = aVar.bcN;
        this.bcO = aVar.bcO;
        this.bcP = aVar.bcP;
        this.sdkVersion = aVar.sdkVersion;
        this.MM = aVar.MM;
        this.channel = aVar.channel;
        this.bcQ = aVar.bcQ;
        this.bcR = aVar.bcR;
        aVar2.mAppId = aVar.appId;
        aVar2.mAppName = aVar.appName;
        aVar2.bdE = aVar.appVersion;
        aVar2.bdD = aVar.appPackageName;
        cVar.bdO = aVar.sdkApiVersion;
        cVar.bdP = aVar.sdkApiVersionCode;
        cVar.mSdkVersion = aVar.sdkVersion;
        cVar.bdN = aVar.aVI;
        cVar.bdM = aVar.bcX;
        cVar.bdQ = aVar.sdkType;
        this.bcI = aVar.bcY;
        this.bcJ = aVar.bcZ;
        this.bcK = aVar.bda;
        arrayList.addAll(aVar.bcW);
        this.bcx = aVar.bcx;
    }
}
