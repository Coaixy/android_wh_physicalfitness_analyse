package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class i3 extends h3 {
    private final String m;
    private final int n;
    private final String o;
    private final int p;

    public i3(long j, String str, int i, String str2, int i2, int i3, long j2, String str3, String str4, String str5, String str6, int i4, int i5, String str7) {
        super(j, i3, j2, str3, str4, str5, str6, str7);
        this.m = str;
        this.n = i;
        this.o = str2;
        this.p = i2;
        this.h = i4;
        this.i = i5;
    }

    @Override // com.hihonor.hianalytics.hnha.h3
    @NonNull
    public ContentValues a(@NonNull ContentValues contentValues) {
        ContentValues a2 = super.a(contentValues);
        a2.put("_tag", this.m);
        a2.put("_type", Integer.valueOf(this.n));
        a2.put("_evtId", this.o);
        a2.put("_sourceType", Integer.valueOf(this.p));
        return a2;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof i3)) {
            return false;
        }
        i3 i3Var = (i3) obj;
        long j = this.f5087a;
        if (j > 0) {
            long j2 = i3Var.f5087a;
            if (j2 > 0) {
                return j == j2;
            }
        }
        return this.n == i3Var.n && this.b == i3Var.b && this.p == i3Var.p && this.c == i3Var.c && Objects.equals(this.d, i3Var.d) && Objects.equals(this.m, i3Var.m) && Objects.equals(this.o, i3Var.o) && Objects.equals(this.e, i3Var.e) && Objects.equals(this.f, i3Var.f) && Objects.equals(this.g, i3Var.g) && Objects.equals(this.j, i3Var.j);
    }

    public int hashCode() {
        int i = (((((this.n + 527) * 31) + this.b) * 31) + this.p) * 31;
        long j = this.c;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.d;
        int hashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.m;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.o;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.e;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.f;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.g;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.j;
        return hashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return "EventStatInfo#" + hashCode() + "{id=" + this.f5087a + ",eventId=" + this.o + ",tag=" + this.m + ",type=" + this.n + ",statType=" + this.b + ",statState=" + this.i + ",sourceType=" + this.p + ",count=" + this.h + ",appId=" + this.e + ",eventTime=" + com.hihonor.hianalytics.util.r.a(this.c) + ",eventTimeZone=" + this.d + '}';
    }

    public i3(String str, int i, String str2, int i2, int i3, long j, String str3) {
        super(0L, i3, com.hihonor.hianalytics.util.r.d(j), str3, g.a(str), "1.0.5.300", g.d(), null);
        this.m = str;
        this.n = i;
        this.o = str2;
        this.p = i2;
    }

    @Override // com.hihonor.hianalytics.hnha.h3
    public void a(@NonNull JSONObject jSONObject) {
        super.a(jSONObject);
        jSONObject.put("servicetag", this.m);
        jSONObject.put("haStatEventType", String.valueOf(this.n));
        jSONObject.put("event", this.o);
        jSONObject.put("haStatSourceType", String.valueOf(this.p));
        jSONObject.put("haTagUid", h.i(this.m));
    }

    public i3(String str, int i, String str2, int i2, String str3, int i3, long j, String str4) {
        super(0L, i3, com.hihonor.hianalytics.util.r.d(j), str4, str3, "1.0.5.300", g.d(), null);
        this.m = str;
        this.n = i;
        this.o = str2;
        this.p = i2;
    }
}
