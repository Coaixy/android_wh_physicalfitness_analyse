package org.repackage.com.meizu.flyme.openidsdk;

import android.text.TextUtils;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class SupportInfo {

    /* renamed from: a, reason: collision with root package name */
    String f12768a;
    Boolean b;

    public void a(boolean z) {
        this.b = Boolean.valueOf(z);
    }

    public void b(String str) {
        this.f12768a = str;
    }

    public boolean a() {
        return this.b != null;
    }

    public boolean b() {
        Boolean bool = this.b;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return TextUtils.equals(this.f12768a, str);
    }
}
