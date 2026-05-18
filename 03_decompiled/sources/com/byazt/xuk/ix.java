package com.byazt.xuk;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import com.byazt.cjq.eb;
import com.byazt.cjq.l;
import com.bytedance.pangle.Zeus;
import com.bytedance.pangle.log.ZeusLogger;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

@com.byazt.od.st(st = {0, 1, 213, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix {
    public static l re;
    public static final Object st = new Object();
    public static final Object ix = new Object();
    public static final Object l = new Object();
    public static final Map<String, Boolean> k = new ConcurrentHashMap();
    public static final Map<String, eb> eb = new ConcurrentHashMap();

    public static eb st(String str) {
        Boolean bool = k.get(str);
        if (bool == null || !bool.booleanValue()) {
            eb.remove(str);
        }
        Map<String, eb> map = eb;
        if (map.get(str) == null) {
            synchronized (ix) {
                try {
                    eb ebVar = (eb) st("service", str);
                    if (ebVar == null) {
                        ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getServiceManager failed!!!");
                        return null;
                    }
                    map.put(str, ebVar);
                } finally {
                }
            }
        }
        return map.get(str);
    }

    public static l st() {
        Boolean bool = k.get("main");
        if (bool == null || !bool.booleanValue()) {
            re = null;
        }
        if (re == null) {
            synchronized (l) {
                try {
                    l lVar = (l) st("package", "main");
                    if (lVar == null) {
                        ZeusLogger.errReport(ZeusLogger.TAG_SERVER, "getPackageManager failed!!!");
                        return null;
                    }
                    re = lVar;
                } finally {
                }
            }
        }
        return re;
    }

    private static IBinder st(Uri uri, String str) {
        Bundle call = Zeus.getAppApplication().getContentResolver().call(uri, AbsServerManager.METHOD_QUERY_BINDER, str, (Bundle) null);
        if (call != null) {
            call.setClassLoader(AbsServerManager.class.getClassLoader());
            st stVar = (st) call.getParcelable(AbsServerManager.BUNDLE_BINDER);
            if (stVar != null) {
                return stVar.st();
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072 A[Catch: RemoteException -> 0x005c, TRY_LEAVE, TryCatch #0 {RemoteException -> 0x005c, blocks: (B:10:0x0032, B:21:0x006d, B:23:0x0072, B:25:0x0052, B:28:0x005e), top: B:9:0x0032 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static android.os.IInterface st(java.lang.String r4, final java.lang.String r5) {
        /*
            boolean r0 = com.bytedance.pangle.Zeus.hasInit()
            if (r0 == 0) goto L90
            java.util.HashMap r0 = com.bytedance.pangle.Zeus.getServerManagerHashMap()
            java.lang.Object r0 = r0.get(r5)
            android.content.pm.ProviderInfo r0 = (android.content.pm.ProviderInfo) r0
            if (r0 == 0) goto L80
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "content://"
            r1.<init>(r2)
            java.lang.String r0 = r0.authority
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            android.net.Uri r0 = android.net.Uri.parse(r0)
            android.os.IBinder r0 = st(r0, r4)
            if (r0 == 0) goto L7e
            boolean r1 = r0.isBinderAlive()
            if (r1 == 0) goto L7e
            com.byazt.xuk.ix$1 r1 = new com.byazt.xuk.ix$1     // Catch: android.os.RemoteException -> L5c
            r1.<init>()     // Catch: android.os.RemoteException -> L5c
            r2 = 0
            r0.linkToDeath(r1, r2)     // Catch: android.os.RemoteException -> L5c
            java.util.Map<java.lang.String, java.lang.Boolean> r1 = com.byazt.xuk.ix.k     // Catch: android.os.RemoteException -> L5c
            java.lang.Boolean r3 = java.lang.Boolean.TRUE     // Catch: android.os.RemoteException -> L5c
            r1.put(r5, r3)     // Catch: android.os.RemoteException -> L5c
            int r5 = r4.hashCode()     // Catch: android.os.RemoteException -> L5c
            r1 = -807062458(0xffffffffcfe53446, float:-7.6908165E9)
            r3 = 1
            if (r5 == r1) goto L5e
            r1 = 1984153269(0x7643c6b5, float:9.927033E32)
            if (r5 == r1) goto L52
            goto L67
        L52:
            java.lang.String r5 = "service"
            boolean r4 = r4.equals(r5)     // Catch: android.os.RemoteException -> L5c
            if (r4 == 0) goto L67
            r2 = r3
            goto L68
        L5c:
            r4 = move-exception
            goto L77
        L5e:
            java.lang.String r5 = "package"
            boolean r4 = r4.equals(r5)     // Catch: android.os.RemoteException -> L5c
            if (r4 == 0) goto L67
            goto L68
        L67:
            r2 = -1
        L68:
            if (r2 == 0) goto L72
            if (r2 == r3) goto L6d
            goto L7e
        L6d:
            com.byazt.cjq.eb r4 = com.byazt.cjq.eb.st.st(r0)     // Catch: android.os.RemoteException -> L5c
            return r4
        L72:
            com.byazt.cjq.l r4 = com.byazt.cjq.l.st.st(r0)     // Catch: android.os.RemoteException -> L5c
            return r4
        L77:
            java.lang.String r5 = "Zeus/server_pangle"
            java.lang.String r0 = "generateServerManager failed."
            com.bytedance.pangle.log.ZeusLogger.errReport(r5, r0, r4)
        L7e:
            r4 = 0
            return r4
        L80:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "宿主中没有找对对应进程的serverManager "
            java.lang.String r5 = r0.concat(r5)
            r4.<init>(r5)
            throw r4
        L90:
            java.lang.RuntimeException r4 = new java.lang.RuntimeException
            java.lang.String r5 = java.lang.String.valueOf(r5)
            java.lang.String r0 = "generateServerManager 请先初始化Zeus, processName:"
            java.lang.String r5 = r0.concat(r5)
            r4.<init>(r5)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.xuk.ix.st(java.lang.String, java.lang.String):android.os.IInterface");
    }
}
