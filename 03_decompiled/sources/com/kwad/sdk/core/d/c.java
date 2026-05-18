package com.kwad.sdk.core.d;

import android.util.Log;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.ksad.annotation.invoker.ForInvoker;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class c {
    public static boolean aSb = true;
    private static boolean aSc = com.kwad.sdk.core.d.a.oF.booleanValue();
    private static final com.kwad.sdk.core.d.a.a aSd = new b();
    private static final List<com.kwad.sdk.core.d.a.a> aSe = new CopyOnWriteArrayList();

    public interface a {
        void b(com.kwad.sdk.core.d.a.a aVar);
    }

    private static String DG() {
        int i;
        String str;
        if (!aSc) {
            return "";
        }
        StackTraceElement[] stackTrace = new Throwable().getStackTrace();
        if (stackTrace.length > 3) {
            str = stackTrace[3].getFileName();
            i = stackTrace[3].getLineNumber();
        } else {
            i = -1;
            str = "unknown";
        }
        return "(" + str + ':' + i + ')';
    }

    @ForInvoker(methodId = "registerLogger")
    private static void LY() {
        com.kwad.sdk.commercial.g.a.register();
    }

    private static void T(final String str, final String str2) {
        a(new a() { // from class: com.kwad.sdk.core.d.c.1
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.d(str, str2);
            }
        });
    }

    private static void U(String str, String str2) {
        if (str2 == null || str2.length() <= 4000) {
            T(str, str2);
        } else {
            T(str, str2.substring(0, 4000));
            U(str, str2.substring(4000));
        }
    }

    public static void V(final String str, String str2) {
        final String eH = eH(str2);
        a(new a() { // from class: com.kwad.sdk.core.d.c.5
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.v(c.eG(str), eH, true);
            }
        });
    }

    public static void a(com.kwad.sdk.core.d.a.a aVar) {
        List<com.kwad.sdk.core.d.a.a> list = aSe;
        if (list.contains(aVar)) {
            return;
        }
        list.add(aVar);
    }

    public static void c(final String str, String str2, String str3) {
        final String eH = eH(str2 + '\n' + str3);
        a(new a() { // from class: com.kwad.sdk.core.d.c.10
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.e(c.eG(str), eH);
            }
        });
    }

    public static void d(String str, String str2) {
        U(eG(str), eH(str2));
    }

    public static void e(final String str, String str2) {
        final String eH = eH(str2);
        a(new a() { // from class: com.kwad.sdk.core.d.c.9
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.e(c.eG(str), eH);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String eG(String str) {
        return "KSAd_" + str;
    }

    private static String eH(String str) {
        return str + PPSLabelView.Code + DG();
    }

    public static void i(final String str, String str2) {
        final String eH = eH(str2);
        a(new a() { // from class: com.kwad.sdk.core.d.c.6
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.i(c.eG(str), eH);
            }
        });
    }

    public static void init(boolean z) {
        aSb = z;
        List<com.kwad.sdk.core.d.a.a> list = aSe;
        list.clear();
        list.add(aSd);
        LY();
    }

    public static void printStackTrace(final Throwable th) {
        if (th != null) {
            a(new a() { // from class: com.kwad.sdk.core.d.c.2
                @Override // com.kwad.sdk.core.d.c.a
                public final void b(com.kwad.sdk.core.d.a.a aVar) {
                    aVar.printStackTraceOnly(th);
                }
            });
        }
        if (com.kwad.sdk.core.d.a.oF.booleanValue()) {
            throw new RuntimeException(th);
        }
    }

    public static void printStackTraceOnly(final Throwable th) {
        if (th != null) {
            a(new a() { // from class: com.kwad.sdk.core.d.c.3
                @Override // com.kwad.sdk.core.d.c.a
                public final void b(com.kwad.sdk.core.d.a.a aVar) {
                    aVar.printStackTraceOnly(th);
                }
            });
        }
    }

    public static void v(final String str, String str2) {
        final String eH = eH(str2);
        a(new a() { // from class: com.kwad.sdk.core.d.c.4
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.v(c.eG(str), eH);
            }
        });
    }

    public static void w(final String str, String str2) {
        final String eH = eH(str2);
        a(new a() { // from class: com.kwad.sdk.core.d.c.7
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.w(c.eG(str), eH);
            }
        });
    }

    public static void d(String str, Throwable th) {
        d(str, th.getMessage());
    }

    private static void a(a aVar) {
        for (com.kwad.sdk.core.d.a.a aVar2 : aSe) {
            if (aVar2 != null) {
                try {
                    aVar.b(aVar2);
                } catch (Exception unused) {
                }
            }
        }
    }

    public static void e(final String str, String str2, Throwable th) {
        final String eH = eH(str2 + '\n' + Log.getStackTraceString(th));
        a(new a() { // from class: com.kwad.sdk.core.d.c.11
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.e(c.eG(str), eH);
            }
        });
    }

    public static void w(final String str, Throwable th) {
        final String eH = eH(Log.getStackTraceString(th));
        a(new a() { // from class: com.kwad.sdk.core.d.c.8
            @Override // com.kwad.sdk.core.d.c.a
            public final void b(com.kwad.sdk.core.d.a.a aVar) {
                aVar.w(c.eG(str), eH, com.kwad.sdk.core.d.a.oF.booleanValue());
            }
        });
    }
}
