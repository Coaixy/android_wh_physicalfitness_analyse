package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class j3 extends h3 {
    private final int m;
    private final int n;
    private final int o;
    private final String p;

    public j3(int i, int i2, int i3, int i4, String str, long j, String str2, String str3) {
        super(0L, i3, com.hihonor.hianalytics.util.r.d(j), str2, str3, "1.0.5.300", g.d(), null);
        this.m = i;
        this.n = i2;
        this.o = i4;
        this.p = str;
    }

    @Override // com.hihonor.hianalytics.hnha.h3
    @NonNull
    public ContentValues a(@NonNull ContentValues contentValues) {
        ContentValues a2 = super.a(contentValues);
        a2.put("_url", this.p);
        a2.put("_netCode", Integer.valueOf(this.o));
        a2.put("_type", Integer.valueOf(this.m));
        a2.put("_reportType", Integer.valueOf(this.n));
        return a2;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof j3)) {
            return false;
        }
        j3 j3Var = (j3) obj;
        long j = this.f5087a;
        if (j > 0) {
            long j2 = j3Var.f5087a;
            if (j2 > 0) {
                return j == j2;
            }
        }
        return this.m == j3Var.m && this.b == j3Var.b && this.n == j3Var.n && this.o == j3Var.o && this.c == j3Var.c && Objects.equals(this.d, j3Var.d) && Objects.equals(this.p, j3Var.p) && Objects.equals(this.e, j3Var.e) && Objects.equals(this.f, j3Var.f) && Objects.equals(this.g, j3Var.g) && Objects.equals(this.j, j3Var.j);
    }

    public int hashCode() {
        int i = (((((((this.m + 527) * 31) + this.b) * 31) + this.n) * 31) + this.o) * 31;
        long j = this.c;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.d;
        int hashCode = (i2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.p;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.e;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.g;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.j;
        return hashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public int i() {
        return this.n;
    }

    public boolean j() {
        return this.o == 200;
    }

    @NonNull
    public String toString() {
        return "NetSendStatInfo#" + hashCode() + "{id=" + this.f5087a + ",reportType=" + this.n + ",type=" + this.m + ",netCode=" + this.o + ",statType=" + this.b + ",statState=" + this.i + ",count=" + this.h + ",url=" + this.p + ",appId=" + this.e + ",reportTime=" + com.hihonor.hianalytics.util.r.a(this.c) + ",reportTimeZone=" + this.d + '}';
    }

    public j3(long j, int i, int i2, int i3, int i4, String str, long j2, String str2, String str3, String str4, String str5, int i5, int i6, String str6) {
        super(j, i3, j2, str2, str3, str4, str5, str6);
        this.m = i;
        this.n = i2;
        this.o = i4;
        this.p = str;
        this.h = i5;
        this.i = i6;
    }

    @Override // com.hihonor.hianalytics.hnha.h3
    public void a(@NonNull JSONObject jSONObject) {
        super.a(jSONObject);
        jSONObject.put("haStatUrl", this.p);
        jSONObject.put("haStatNetCode", String.valueOf(this.o));
        jSONObject.put("haStatEventType", String.valueOf(this.m));
        jSONObject.put("haStatReportType", String.valueOf(this.n));
    }
}
