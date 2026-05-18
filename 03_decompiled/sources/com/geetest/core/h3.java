package com.geetest.core;

import java.security.AccessControlException;
import java.security.AccessController;
import java.util.Map;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class h3 {

    /* renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f4312a = new ThreadLocal();

    public static boolean a(String str) {
        Map map;
        try {
            String str2 = (String) AccessController.doPrivileged(new f3(str));
            if (str2 == null && ((map = (Map) f4312a.get()) == null || (str2 = (String) map.get(str)) == null)) {
                str2 = (String) AccessController.doPrivileged(new g3(str));
            }
            if (str2 != null && str2.length() == 4) {
                if (str2.charAt(0) != 't' && str2.charAt(0) != 'T') {
                    return false;
                }
                if (str2.charAt(1) != 'r' && str2.charAt(1) != 'R') {
                    return false;
                }
                if (str2.charAt(2) != 'u' && str2.charAt(2) != 'U') {
                    return false;
                }
                if (str2.charAt(3) != 'e') {
                    if (str2.charAt(3) != 'E') {
                        return false;
                    }
                }
                return true;
            }
            return false;
        } catch (AccessControlException unused) {
            return false;
        }
    }
}
