package com.kwai.adclient.kscommerciallogger.model;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.kwad.components.offline.api.core.api.ILoggerReporter;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private final d aJg;
    private final BusinessType biz;
    private final String category;
    private final String eventId;
    private final JSONObject extraParam;
    private final JSONObject msg;
    private final SubBusinessType subBiz;
    private final String tag;

    public static class a {
        private final String btN;
        private BusinessType btO;
        private SubBusinessType btP;
        private d btQ;
        private JSONObject btR;
        private String btS;
        private String mTag;
        private JSONObject msg;

        private a(@NonNull String str) {
            this.btN = str;
        }

        public static a Yc() {
            return new a(ILoggerReporter.Category.ERROR_LOG);
        }

        public static a Yd() {
            return new a(ILoggerReporter.Category.APM_LOG);
        }

        public final a B(JSONObject jSONObject) {
            this.msg = jSONObject;
            return this;
        }

        public final c Ye() {
            if (com.kwai.adclient.kscommerciallogger.a.XT().isDebug()) {
                if (TextUtils.isEmpty(this.btN) || TextUtils.isEmpty(this.mTag) || TextUtils.isEmpty(this.btS)) {
                    throw new IllegalArgumentException("param is error, please check it");
                }
                if (com.kwai.adclient.kscommerciallogger.a.XT().XV() && !com.kwai.adclient.kscommerciallogger.b.iC(this.btS)) {
                    throw new IllegalArgumentException("event_id format error, please check it");
                }
            } else {
                if (TextUtils.isEmpty(this.btN) || TextUtils.isEmpty(this.mTag) || TextUtils.isEmpty(this.btS)) {
                    return null;
                }
                if (com.kwai.adclient.kscommerciallogger.a.XT().XV() && !com.kwai.adclient.kscommerciallogger.b.iC(this.btS)) {
                    return null;
                }
            }
            if (com.kwai.adclient.kscommerciallogger.a.XT().XU() != null) {
                this.btR = com.kwai.adclient.kscommerciallogger.a.XT().XU();
            }
            return new c(this, (byte) 0);
        }

        public final a iD(@NonNull String str) {
            this.mTag = str;
            return this;
        }

        public final a iE(@NonNull String str) {
            this.btS = str;
            return this;
        }

        public final a b(SubBusinessType subBusinessType) {
            this.btP = subBusinessType;
            return this;
        }

        public final a c(BusinessType businessType) {
            this.btO = businessType;
            return this;
        }

        public final a b(d dVar) {
            this.btQ = dVar;
            return this;
        }
    }

    public /* synthetic */ c(a aVar, byte b) {
        this(aVar);
    }

    public final String XW() {
        return this.category;
    }

    public final SubBusinessType XX() {
        return this.subBiz;
    }

    public final d XY() {
        return this.aJg;
    }

    public final JSONObject XZ() {
        return this.msg;
    }

    public final JSONObject Ya() {
        return this.extraParam;
    }

    public final String Yb() {
        return this.eventId;
    }

    public final String toString() {
        JSONObject jSONObject = new JSONObject();
        try {
            BusinessType businessType = this.biz;
            if (businessType != null) {
                jSONObject.put(com.alipay.sdk.app.statistic.b.b, businessType.value);
            }
            SubBusinessType subBusinessType = this.subBiz;
            if (subBusinessType != null) {
                jSONObject.put("sub_biz", subBusinessType.value);
            }
            jSONObject.put("tag", this.tag);
            d dVar = this.aJg;
            if (dVar != null) {
                jSONObject.put("type", dVar.getValue());
            }
            JSONObject jSONObject2 = this.msg;
            if (jSONObject2 != null) {
                jSONObject.put("msg", jSONObject2);
            }
            JSONObject jSONObject3 = this.extraParam;
            if (jSONObject3 != null) {
                jSONObject.put("extra_param", jSONObject3);
            }
            jSONObject.put(com.hihonor.adsdk.base.g.j.e.a.v, this.eventId);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    private c(a aVar) {
        this.category = aVar.btN;
        this.biz = aVar.btO;
        this.subBiz = aVar.btP;
        this.tag = aVar.mTag;
        this.aJg = aVar.btQ;
        this.extraParam = aVar.btR;
        this.eventId = aVar.btS;
        this.msg = aVar.msg == null ? new JSONObject() : aVar.msg;
    }
}
