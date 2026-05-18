package com.hihonor.hianalytics.hnha;

import android.content.ContentValues;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.huawei.hms.framework.common.BundleUtil;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class p0 extends i0 {

    @NonNull
    public final String b;
    public final int c;
    private long d;

    @NonNull
    public o0 e;

    public p0(long j, long j2, @NonNull String str, int i, @NonNull o0 o0Var) {
        super(j);
        this.d = j2;
        this.b = str;
        this.c = i;
        this.e = o0Var;
    }

    @NonNull
    public ContentValues a(@NonNull ContentValues contentValues) {
        contentValues.clear();
        contentValues.put("_ttpId", Long.valueOf(this.e.a()));
        contentValues.put("_cTime", Long.valueOf(this.d));
        contentValues.put("_tag", this.b);
        contentValues.put("_type", Integer.valueOf(this.c));
        return contentValues;
    }

    public String c() {
        return this.b + BundleUtil.UNDERLINE_TAG + this.c + BundleUtil.UNDERLINE_TAG + this.f5087a + BundleUtil.UNDERLINE_TAG + com.hihonor.hianalytics.util.b.b(this.e.c) + BundleUtil.UNDERLINE_TAG + this.e.a();
    }

    public boolean d() {
        return this.f5087a > 0 && this.e.e();
    }

    public boolean e() {
        return TextUtils.isEmpty(this.b);
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof p0)) {
            return false;
        }
        p0 p0Var = (p0) obj;
        long j = this.f5087a;
        if (j > 0) {
            long j2 = p0Var.f5087a;
            if (j2 > 0) {
                return j == j2;
            }
        }
        return this.c == p0Var.c && Objects.equals(this.b, p0Var.b) && Objects.equals(this.e, p0Var.e);
    }

    public boolean f() {
        return this.f5087a > 0;
    }

    public int hashCode() {
        return ((((this.c + 527) * 31) + this.b.hashCode()) * 31) + this.e.hashCode();
    }

    @NonNull
    public String toString() {
        return "TagTypeInfo#" + hashCode() + "{id=" + this.f5087a + ",type=" + this.c + ",tag=" + this.b + ",createTime=" + com.hihonor.hianalytics.util.r.a(this.d) + ",processInfo=" + this.e + '}';
    }

    public p0(String str, int i) {
        this(0L, System.currentTimeMillis(), str, i, j.b());
    }

    public void a(@NonNull o0 o0Var) {
        this.e = o0Var;
    }

    public boolean a(p0 p0Var) {
        return p0Var != null && this.c == p0Var.c && Objects.equals(this.b, p0Var.b);
    }
}
