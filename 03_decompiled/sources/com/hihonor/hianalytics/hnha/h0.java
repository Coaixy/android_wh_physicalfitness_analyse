package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.Objects;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    private String f5084a;
    private String b;

    public String a() {
        return this.f5084a;
    }

    public String b() {
        return this.b;
    }

    public boolean equals(@Nullable Object obj) {
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return Objects.equals(this.f5084a, h0Var.f5084a) && Objects.equals(this.b, h0Var.b);
    }

    public int hashCode() {
        String str = this.f5084a;
        int hashCode = ((str == null ? 0 : str.hashCode()) + 527) * 31;
        String str2 = this.b;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    @NonNull
    public String toString() {
        return "AppIdUrlInfo#" + hashCode() + "{appId=" + this.f5084a + ",urlEmpty=" + TextUtils.isEmpty(this.b) + '}';
    }

    public void a(String str) {
        this.f5084a = str;
    }

    public void b(String str) {
        this.b = str;
    }
}
