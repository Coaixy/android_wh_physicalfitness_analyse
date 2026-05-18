package com.huawei.hms.ads;

import android.content.Context;
import android.text.TextUtils;
import com.huawei.openalliance.ad.activity.ComplianceActivity;
import com.huawei.openalliance.ad.inter.data.AdContentData;
import com.huawei.openalliance.ad.ipc.RemoteCallResultCallback;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ar extends ah {
    private static final String B = "anchorViewX";
    private static final String C = "anchorViewY";
    private static final int D = -1;
    private static final String F = "anchorHeight";
    private static final String S = "anchorWidth";
    private static final String Z = "JsbStartComplianceActivity";

    public static class a implements ad {
        private Context Code;
        private RemoteCallResultCallback<String> I;
        private String V;
        private String Z;

        public a(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback, String str2) {
            this.Code = context;
            this.V = str;
            this.I = remoteCallResultCallback;
            this.Z = str2;
        }

        @Override // com.huawei.hms.ads.ad
        public void Code(AdContentData adContentData) {
            if (adContentData == null || com.huawei.openalliance.ad.utils.ag.Code(adContentData.aL())) {
                fh.I(ar.Z, "content is null or compliance is null.");
            }
            try {
                JSONObject jSONObject = new JSONObject(this.V);
                int optInt = jSONObject.optInt(ar.B, -1);
                int optInt2 = jSONObject.optInt(ar.C, -1);
                if (-1 == optInt || -1 == optInt2) {
                    fh.I(ar.Z, "invalid anchor loc");
                }
                int optInt3 = jSONObject.optInt(ar.S, -1);
                int optInt4 = jSONObject.optInt(ar.F, -1);
                if (-1 == optInt3 || -1 == optInt4) {
                    fh.I(ar.Z, "invalid anchor size");
                }
                int[] iArr = {optInt, optInt2};
                int[] iArr2 = {optInt3, optInt4};
                if (fh.Code()) {
                    fh.Code(ar.Z, "parse param complete, anchor loc (%s, %s), anchor size (%s, %s)", Integer.valueOf(optInt), Integer.valueOf(optInt2), Integer.valueOf(optInt3), Integer.valueOf(optInt4));
                }
                ComplianceActivity.Code(new b(this.I, this.Z));
                ComplianceActivity.Code(this.Code, iArr, iArr2, adContentData, true);
            } catch (Throwable th) {
                fh.I(ar.Z, "parse param ex: %s", th.getClass().getSimpleName());
            }
        }
    }

    public static class b implements com.huawei.openalliance.ad.activity.b {
        private String Code;
        private RemoteCallResultCallback<String> V;

        public b(RemoteCallResultCallback<String> remoteCallResultCallback, String str) {
            this.V = remoteCallResultCallback;
            this.Code = str;
        }

        @Override // com.huawei.openalliance.ad.activity.b
        public void Code() {
            fh.V(ar.Z, "onActivityShow");
            ah.Code(this.V, this.Code, 1000, 5001, false);
        }

        @Override // com.huawei.openalliance.ad.activity.b
        public void V() {
            fh.V(ar.Z, "onActivityFinish");
            ah.Code(this.V, this.Code, 1000, 5002, false);
            ComplianceActivity.S();
        }
    }

    public ar() {
        super(ak.A);
    }

    @Override // com.huawei.hms.ads.ah, com.huawei.hms.ads.ae
    public void execute(Context context, String str, RemoteCallResultCallback<String> remoteCallResultCallback) {
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Code(context, str, true, (ad) new a(context, str, remoteCallResultCallback, this.Code));
        } catch (Throwable th) {
            fh.I(Z, "execute ex: %s", th.getClass().getSimpleName());
        }
    }
}
