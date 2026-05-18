package com.xiaomi.push;

import java.net.UnknownHostException;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
final class en {

    public static class a {

        /* renamed from: a, reason: collision with root package name */
        ej f12179a;

        /* renamed from: a, reason: collision with other field name */
        String f421a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [java.lang.Throwable] */
    public static a a(Exception exc) {
        m463a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        String str = exc2.getClass().getSimpleName() + ":" + message;
        int a2 = fd.a(exc2);
        if (a2 != 0) {
            aVar.f12179a = ej.a(ej.GSLB_REQUEST_SUCCESS.a() + a2);
        }
        if (aVar.f12179a == null) {
            aVar.f12179a = ej.GSLB_TCP_ERR_OTHER;
        }
        if (aVar.f12179a == ej.GSLB_TCP_ERR_OTHER) {
            aVar.f421a = str;
        }
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Throwable] */
    public static a b(Exception exc) {
        ej ejVar;
        ej ejVar2;
        Throwable cause;
        m463a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a2 = fd.a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a2 != 0) {
            ej a3 = ej.a(ej.CONN_SUCCESS.a() + a2);
            aVar.f12179a = a3;
            if (a3 == ej.CONN_BOSH_ERR && (cause = exc2.getCause()) != null && (cause instanceof UnknownHostException)) {
                ejVar = ej.CONN_BOSH_UNKNOWNHOST;
            }
            ejVar2 = aVar.f12179a;
            if (ejVar2 != ej.CONN_TCP_ERR_OTHER || ejVar2 == ej.CONN_XMPP_ERR || ejVar2 == ej.CONN_BOSH_ERR) {
                aVar.f421a = str;
            }
            return aVar;
        }
        ejVar = ej.CONN_XMPP_ERR;
        aVar.f12179a = ejVar;
        ejVar2 = aVar.f12179a;
        if (ejVar2 != ej.CONN_TCP_ERR_OTHER) {
        }
        aVar.f421a = str;
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Throwable] */
    public static a c(Exception exc) {
        ej ejVar;
        ej ejVar2;
        m463a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        if (exc2.getCause() != null) {
            message = exc2.getCause().getMessage();
        }
        int a2 = fd.a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a2 == 105) {
            ejVar = ej.BIND_TCP_READ_TIMEOUT;
        } else if (a2 == 199) {
            ejVar = ej.BIND_TCP_ERR;
        } else {
            if (a2 == 499) {
                aVar.f12179a = ej.BIND_BOSH_ERR;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    ejVar = ej.BIND_BOSH_ITEM_NOT_FOUND;
                }
                ejVar2 = aVar.f12179a;
                if (ejVar2 != ej.BIND_TCP_ERR || ejVar2 == ej.BIND_XMPP_ERR || ejVar2 == ej.BIND_BOSH_ERR) {
                    aVar.f421a = str;
                }
                return aVar;
            }
            ejVar = a2 != 109 ? a2 != 110 ? ej.BIND_XMPP_ERR : ej.BIND_TCP_BROKEN_PIPE : ej.BIND_TCP_CONNRESET;
        }
        aVar.f12179a = ejVar;
        ejVar2 = aVar.f12179a;
        if (ejVar2 != ej.BIND_TCP_ERR) {
        }
        aVar.f421a = str;
        return aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.lang.Throwable] */
    public static a d(Exception exc) {
        ej ejVar;
        ej ejVar2;
        m463a(exc);
        boolean z = exc instanceof fj;
        Exception exc2 = exc;
        if (z) {
            fj fjVar = (fj) exc;
            exc2 = exc;
            if (fjVar.a() != null) {
                exc2 = fjVar.a();
            }
        }
        a aVar = new a();
        String message = exc2.getMessage();
        int a2 = fd.a(exc2);
        String str = exc2.getClass().getSimpleName() + ":" + message;
        if (a2 == 105) {
            ejVar = ej.CHANNEL_TCP_READTIMEOUT;
        } else if (a2 == 199) {
            ejVar = ej.CHANNEL_TCP_ERR;
        } else {
            if (a2 == 499) {
                aVar.f12179a = ej.CHANNEL_BOSH_EXCEPTION;
                if (message.startsWith("Terminal binding condition encountered: item-not-found")) {
                    ejVar = ej.CHANNEL_BOSH_ITEMNOTFIND;
                }
                ejVar2 = aVar.f12179a;
                if (ejVar2 != ej.CHANNEL_TCP_ERR || ejVar2 == ej.CHANNEL_XMPPEXCEPTION || ejVar2 == ej.CHANNEL_BOSH_EXCEPTION) {
                    aVar.f421a = str;
                }
                return aVar;
            }
            ejVar = a2 != 109 ? a2 != 110 ? ej.CHANNEL_XMPPEXCEPTION : ej.CHANNEL_TCP_BROKEN_PIPE : ej.CHANNEL_TCP_CONNRESET;
        }
        aVar.f12179a = ejVar;
        ejVar2 = aVar.f12179a;
        if (ejVar2 != ej.CHANNEL_TCP_ERR) {
        }
        aVar.f421a = str;
        return aVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    private static void m463a(Exception exc) {
        exc.getClass();
    }
}
