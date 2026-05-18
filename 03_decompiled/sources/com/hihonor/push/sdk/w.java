package com.hihonor.push.sdk;

import android.text.TextUtils;
import java.util.Arrays;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public final String f5211a;
    public final int b;

    public w(String str) {
        this.f5211a = str;
        this.b = a(str);
    }

    public static w a(String str) {
        return new w(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || w.class != obj.getClass()) {
            return false;
        }
        return TextUtils.equals(this.f5211a, ((w) obj).f5211a);
    }

    public final int hashCode() {
        return this.b;
    }

    public static int a(Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
