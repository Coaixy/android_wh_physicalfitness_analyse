package com.hihonor.adsdk.base.mediation;

import androidx.annotation.Keep;
import org.json.JSONObject;

@Keep
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class ServerSideVerificationOptions {
    public static final String TRANS_ID = "transId";

    /* renamed from: a, reason: collision with root package name */
    private String f4948a;
    private String b;
    private final JSONObject c;

    public static class b {
        private String hnadsa;
        private String hnadsb;

        public ServerSideVerificationOptions hnadsa() {
            return new ServerSideVerificationOptions(this);
        }

        public b hnadsb(String str) {
            this.hnadsb = str;
            return this;
        }

        public b hnadsa(String str) {
            this.hnadsa = str;
            return this;
        }
    }

    public String getCustomData() {
        return this.f4948a;
    }

    public JSONObject getOptions() {
        return this.c;
    }

    public String getUserId() {
        return this.b;
    }

    private ServerSideVerificationOptions(b bVar) {
        this.c = new JSONObject();
        this.f4948a = bVar.hnadsa;
        this.b = bVar.hnadsb;
    }
}
