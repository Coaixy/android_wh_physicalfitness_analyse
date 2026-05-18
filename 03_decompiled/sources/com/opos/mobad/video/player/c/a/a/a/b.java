package com.opos.mobad.video.player.c.a.a.a;

import androidx.core.app.NotificationCompat;
import com.huawei.hms.framework.common.hianalytics.CrashHianalyticsData;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class b {
    private static String e = "TTNativeMessage";

    /* renamed from: a, reason: collision with root package name */
    public String f9677a;
    public String b;
    public String c;
    public a d;
    private JSONObject f;

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public int f9678a = 1;
        public JSONObject b;
        private JSONObject c;

        public JSONObject a() {
            if (this.c == null) {
                this.c = new JSONObject();
            }
            try {
                this.c.put("code", this.f9678a);
                JSONObject jSONObject = this.c;
                JSONObject jSONObject2 = this.b;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                jSONObject.put("__data", jSONObject2);
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.d(b.e, "toJson error", th);
            }
            return this.c;
        }

        public String toString() {
            return "TTNativeMessageParam{mCode=" + this.f9678a + ", mData=" + this.b + '}';
        }
    }

    /* renamed from: com.opos.mobad.video.player.c.a.a.a.b$b, reason: collision with other inner class name */
    public static class C1009b {

        /* renamed from: a, reason: collision with root package name */
        public int f9679a;
        public long b;
        private JSONObject c;

        public C1009b(int i, long j) {
            this.f9679a = i;
            this.b = j;
        }

        public JSONObject a() {
            if (this.c == null) {
                this.c = new JSONObject();
            }
            try {
                this.c.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, this.f9679a);
                this.c.put(CrashHianalyticsData.TIME, this.b);
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.d(b.e, "toJson error", th);
            }
            return this.c;
        }

        public String toString() {
            return "VideoStateParam{mState=" + this.f9679a + ", mTime=" + this.b + '}';
        }
    }

    public static class c {

        /* renamed from: a, reason: collision with root package name */
        public int f9680a;
        private JSONObject b;

        public c(int i) {
            this.f9680a = i;
        }

        public JSONObject a() {
            if (this.b == null) {
                this.b = new JSONObject();
            }
            try {
                this.b.put(CommonConstant.ReqAccessTokenParam.STATE_LABEL, this.f9680a);
            } catch (Throwable th) {
                com.opos.cmn.an.f.a.d(b.e, "toJson error", th);
            }
            return this.b;
        }

        public String toString() {
            return "VisibilityStateParams{mVisibleState=" + this.f9680a + '}';
        }
    }

    public b(com.opos.mobad.video.player.c.a.a.a.a aVar) {
        this.f9677a = NotificationCompat.CATEGORY_CALL;
        this.f9677a = aVar != null ? aVar.d : "event";
        this.b = aVar != null ? aVar.e : "";
    }

    public JSONObject a() {
        if (this.f == null) {
            this.f = new JSONObject();
        }
        try {
            this.f.put("__msg_type", this.f9677a);
            JSONObject jSONObject = this.f;
            a aVar = this.d;
            jSONObject.put("__params", aVar != null ? aVar.a() : new JSONObject());
            this.f.put("__callback_id", this.b);
            this.f.put("__event_id", this.c);
        } catch (Throwable th) {
            com.opos.cmn.an.f.a.d(e, "toJson error", th);
        }
        return this.f;
    }

    public String toString() {
        return "TTNativeMessage{mMsgType='" + this.f9677a + "', mCallbackId='" + this.b + "', mEventId='" + this.c + "', mParam=" + this.d + '}';
    }
}
