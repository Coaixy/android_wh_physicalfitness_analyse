package com.acse.ottn;

import android.accessibilityservice.AccessibilityService;
import android.app.Service;
import com.acse.ottn.service.MainService;
import java.io.ObjectStreamException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class h4 {

    /* renamed from: a, reason: collision with root package name */
    public static h4 f2009a = null;
    public static String b = "ServiceUtils";

    public static h4 a() {
        if (f2009a == null) {
            synchronized (h4.class) {
                try {
                    if (f2009a == null) {
                        f2009a = new h4();
                    }
                } finally {
                }
            }
        }
        return f2009a;
    }

    public final Object b() throws ObjectStreamException {
        return f2009a;
    }

    public boolean a(Service service) {
        if (service instanceof AccessibilityService) {
            return false;
        }
        boolean z = service instanceof MainService;
        return true;
    }
}
