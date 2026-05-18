package com.geetest.core;

import java.security.PrivilegedAction;
import java.security.Security;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class f3 implements PrivilegedAction {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f4298a;

    public f3(String str) {
        this.f4298a = str;
    }

    @Override // java.security.PrivilegedAction
    public Object run() {
        return Security.getProperty(this.f4298a);
    }
}
