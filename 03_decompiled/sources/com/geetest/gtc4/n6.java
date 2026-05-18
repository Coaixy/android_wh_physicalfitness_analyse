package com.geetest.gtc4;

import java.security.PrivilegedAction;
import java.security.Security;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public final class n6 implements PrivilegedAction {
    @Override // java.security.PrivilegedAction
    public final Object run() {
        return Security.getProperty("com.geetest.gtc4.asn1.allow_unsafe_integer");
    }
}
