package com.kwad.sdk.api;

import androidx.annotation.Nullable;
import com.kwad.sdk.api.core.IKsAdSDK;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    private static List<Throwable> Pe;
    private static IKsAdSDK aGO;
    public static Set<String> aGP;

    public static IKsAdSDK Hq() {
        return aGO;
    }

    public static boolean Hr() {
        Boolean bool = (Boolean) g("enableDynamic", new Object[0]);
        return (bool == null || bool.booleanValue()) ? false : true;
    }

    public static int Hs() {
        Integer num = (Integer) g("getAutoRevertTime", new Object[0]);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    private static void Ht() {
        try {
            aGP = (Set) g("getThrowClassNotFoundSet", new Object[0]);
        } catch (Throwable unused) {
            aGP = null;
        }
    }

    public static void a(IKsAdSDK iKsAdSDK) {
        aGO = iKsAdSDK;
        Ht();
    }

    private static void b(Throwable th) {
        try {
            if (Pe == null) {
                Pe = new CopyOnWriteArrayList();
            }
            Pe.add(th);
        } catch (Throwable unused) {
        }
    }

    public static String cT(String str) {
        return (String) g("TRANSFORM_API_HOST", str);
    }

    @Nullable
    public static <T> T g(String str, Object... objArr) {
        try {
            T t = (T) aGO.dM(str, objArr);
            if (t != null) {
                return t;
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static void oS() {
        try {
            com.kwad.sdk.api.a.a.a(new com.kwad.sdk.api.a.b() { // from class: com.kwad.sdk.api.c.1
                @Override // com.kwad.sdk.api.a.b
                public final void doTask() {
                    try {
                        if (c.Pe == null) {
                            return;
                        }
                        for (Throwable th : c.Pe) {
                            if (c.aGO != null && KsAdSDK.haseInit()) {
                                c.aGO.re(th);
                            }
                        }
                        c.Pe.clear();
                        c.z(null);
                    } catch (Throwable unused) {
                    }
                }
            });
        } catch (Throwable unused) {
        }
    }

    public static void t(Throwable th) {
        try {
            if (aGO == null || !KsAdSDK.haseInit()) {
                b(th);
            } else {
                aGO.re(th);
            }
        } catch (Throwable unused) {
        }
    }

    public static /* synthetic */ List z(List list) {
        Pe = null;
        return null;
    }
}
