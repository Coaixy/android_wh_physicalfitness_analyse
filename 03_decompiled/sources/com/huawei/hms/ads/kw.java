package com.huawei.hms.ads;

import android.content.ComponentName;
import android.content.Intent;
import com.huawei.openalliance.ad.beans.metadata.ApkInfo;
import com.huawei.openalliance.ad.inter.data.AdContentData;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class kw {
    private String B;
    private String C;
    private String Code;
    private String D;
    private int F;
    private String I;
    private int S;
    private String V;
    private String Z;

    public static class a {
        private static final String Code = "RedirectionMatchParam.Builder";
        private String B;
        private String C;
        private int D;
        private int F;
        private String I;
        private String L;
        private String S;
        private String V;
        private String Z;

        public a B(String str) {
            this.S = str;
            return this;
        }

        public a Code(int i) {
            this.F = i;
            return this;
        }

        public a I(String str) {
            this.C = str;
            return this;
        }

        public a V(String str) {
            this.B = str;
            return this;
        }

        public a Z(String str) {
            this.L = str;
            return this;
        }

        public a Code(Intent intent) {
            if (intent == null) {
                return this;
            }
            if (com.huawei.openalliance.ad.utils.bc.Code(this.C)) {
                this.C = intent.getPackage();
            }
            ComponentName component = intent.getComponent();
            if (component != null && com.huawei.openalliance.ad.utils.bc.Code(this.S)) {
                this.S = component.getClassName();
            }
            return this;
        }

        public a Code(ApkInfo apkInfo) {
            if (apkInfo == null) {
                return this;
            }
            String Code2 = apkInfo.Code();
            String v = apkInfo.v();
            if (!com.huawei.openalliance.ad.utils.bc.Code(Code2)) {
                this.C = Code2;
            }
            if (!com.huawei.openalliance.ad.utils.bc.Code(v)) {
                this.S = v;
            }
            return this;
        }

        public a Code(AdContentData adContentData) {
            if (adContentData == null) {
                fh.I(Code, "send param by content record,record is null.");
                return this;
            }
            this.V = adContentData.a();
            this.B = adContentData.b();
            this.F = adContentData.Z();
            this.D = adContentData.aF();
            this.I = adContentData.L();
            this.Z = adContentData.M();
            return this;
        }

        public a Code(com.huawei.openalliance.ad.inter.data.AppInfo appInfo) {
            if (appInfo == null) {
                return this;
            }
            String Code2 = appInfo.Code();
            String A = appInfo.A();
            if (!com.huawei.openalliance.ad.utils.bc.Code(Code2)) {
                this.C = Code2;
            }
            if (!com.huawei.openalliance.ad.utils.bc.Code(A)) {
                this.S = A;
            }
            return this;
        }

        public a Code(Integer num) {
            this.D = 3 != num.intValue() ? 2 : num.intValue();
            return this;
        }

        public a Code(String str) {
            this.V = str;
            return this;
        }

        public kw Code() {
            return new kw(this);
        }
    }

    public kw(a aVar) {
        this.B = aVar.C;
        this.C = aVar.S;
        this.Code = aVar.V;
        this.V = aVar.B;
        this.I = aVar.I;
        this.Z = aVar.Z;
        this.S = aVar.F;
        this.F = aVar.D;
    }

    public String B() {
        return this.Code;
    }

    public String C() {
        return this.V;
    }

    public String Code() {
        return this.I;
    }

    public int D() {
        if (3 != this.F) {
            this.F = 2;
        }
        return this.F;
    }

    public String F() {
        return this.C;
    }

    public String I() {
        return this.D;
    }

    public String S() {
        return this.B;
    }

    public String V() {
        return this.Z;
    }

    public int Z() {
        return this.S;
    }

    public void B(String str) {
        this.V = str;
    }

    public void C(String str) {
        this.B = str;
    }

    public void Code(int i) {
        this.S = i;
    }

    public void I(String str) {
        this.D = str;
    }

    public void S(String str) {
        this.C = str;
    }

    public void V(int i) {
        this.F = i;
    }

    public void Z(String str) {
        this.Code = str;
    }

    public void Code(Intent intent) {
        if (intent == null) {
            return;
        }
        if (this.B == null) {
            this.B = intent.getPackage();
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            S(component.getClassName());
        }
    }

    public void V(String str) {
        this.Z = str;
    }

    public void Code(AdContentData adContentData) {
        if (adContentData == null) {
            return;
        }
        this.V = adContentData.b();
        this.Code = adContentData.a();
    }

    public void Code(String str) {
        this.I = str;
    }
}
