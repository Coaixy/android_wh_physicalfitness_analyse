package com.kwad.sdk.commercial;

import androidx.annotation.NonNull;
import com.kwai.adclient.kscommerciallogger.model.BusinessType;
import com.kwai.adclient.kscommerciallogger.model.SubBusinessType;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class d {
    public double aJb = 0.01d;
    public double aJc = 1.0d;
    public double aJd = 0.001d;
    public BusinessType aJe = BusinessType.OTHER;
    public SubBusinessType aJf = SubBusinessType.OTHER;
    public com.kwai.adclient.kscommerciallogger.model.d aJg;
    public String category;
    public String eventId;
    public JSONObject msg;
    public String primaryKey;
    public String tag;

    private d() {
    }

    public static d Ij() {
        return new d();
    }

    public final d A(com.kwad.sdk.commercial.c.a aVar) {
        this.msg = aVar.toJson();
        return this;
    }

    public final d P(String str, String str2) {
        this.eventId = str;
        this.primaryKey = str2;
        return this;
    }

    public final d a(SubBusinessType subBusinessType) {
        this.aJf = subBusinessType;
        return this;
    }

    public final d b(BusinessType businessType) {
        this.aJe = businessType;
        return this;
    }

    public final d dm(String str) {
        this.category = str;
        return this;
    }

    public final d dn(String str) {
        this.tag = str;
        return this;
    }

    public final d g(double d) {
        this.aJb = d;
        return this;
    }

    public final d h(double d) {
        this.aJc = d;
        return this;
    }

    public final d i(double d) {
        this.aJd = 0.001d;
        return this;
    }

    @NonNull
    public final String toString() {
        return "ReportItem{category='" + this.category + "', eventId='" + this.eventId + "', bizType='" + this.aJe + "', primaryKey='" + this.primaryKey + "', msg=" + this.msg + '}';
    }

    public final d a(com.kwai.adclient.kscommerciallogger.model.d dVar) {
        this.aJg = dVar;
        return this;
    }

    @Deprecated
    public final d i(JSONObject jSONObject) {
        this.msg = jSONObject;
        return this;
    }
}
