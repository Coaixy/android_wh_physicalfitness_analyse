package com.byazt.iv;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.alibaba.idst.nui.FileUtil;
import com.hihonor.adsdk.base.g.j.e.a;
import com.umeng.socialize.net.utils.SocializeProtocolConstants;
import java.lang.reflect.Field;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

@com.byazt.od.st(st = {0, 1, 111, 105})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class q {
    public static volatile String dm;
    public static volatile String eb;
    public static volatile String k;
    public static volatile String l;
    public static volatile long lg;
    public static volatile long mi;
    public static volatile String re;
    public static AtomicBoolean st = new AtomicBoolean(false);
    public static AtomicBoolean ix = new AtomicBoolean(false);
    public static final Map<String, String> m = new ConcurrentHashMap();
    public static volatile long v = 0;
    public static final AtomicBoolean sl = new AtomicBoolean(false);

    private static boolean dm() {
        return (ix.get() || sl.st(mi, 1800000L) || TextUtils.isEmpty(l)) ? false : true;
    }

    public static JSONArray eb() {
        JSONArray jSONArray = new JSONArray();
        try {
            Map<String, String> st2 = st(false);
            if (st2 == null) {
                return jSONArray;
            }
            String str = st2.get("register_ipv6");
            return !TextUtils.isEmpty(str) ? new JSONArray(str) : jSONArray;
        } catch (Exception e) {
            com.byazt.hd.ax.st(e);
            return jSONArray;
        }
    }

    public static String ix() {
        Map<String, String> st2 = st(false);
        String str = st2 != null ? st2.get("zaid_ipv6") : null;
        return TextUtils.isEmpty(str) ? "" : str;
    }

    private static Map<String, String> k(boolean z) {
        Enumeration<NetworkInterface> networkInterfaces;
        long elapsedRealtime = SystemClock.elapsedRealtime() + 300000;
        if (!z) {
            if (st.get()) {
                v = 0L;
                st.set(false);
            }
            if (elapsedRealtime - v < 300000) {
                sl.set(true);
                return m;
            }
        }
        try {
            networkInterfaces = NetworkInterface.getNetworkInterfaces();
        } catch (Throwable unused) {
        }
        if (networkInterfaces == null) {
            v = elapsedRealtime;
            sl.set(true);
            return null;
        }
        HashMap hashMap = new HashMap();
        while (networkInterfaces.hasMoreElements()) {
            NetworkInterface nextElement = networkInterfaces.nextElement();
            if (nextElement != null) {
                hashMap.put(nextElement.getName(), nextElement);
            }
        }
        ix(hashMap);
        st(hashMap);
        v = elapsedRealtime;
        sl.set(true);
        return m;
    }

    public static String l() {
        return dm() ? l : v.ix(false)[0];
    }

    private static String[] lg() {
        String[] re2 = re();
        if (TextUtils.isEmpty(re2[0]) && TextUtils.isEmpty(re2[1])) {
            com.byazt.eb.k.st().t("");
        }
        return re2;
    }

    private static String[] m() {
        String[] strArr = {"", ""};
        Map<String, String> st2 = st(false);
        if (st2 != null) {
            strArr[0] = st2.get("local_ipv4");
            strArr[1] = st2.get("local_ipv6");
        }
        return strArr;
    }

    public static boolean mi() {
        if (!com.byazt.hmk.l.st().l()) {
            return false;
        }
        if (!com.byazt.hv.jf.ix().bv()) {
            return true;
        }
        try {
            JSONArray jSONArray = new JSONArray(com.byazt.hv.dm.iy().gi());
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null && !optJSONObject.isNull("name") && "tt_inner_isw".equals(optJSONObject.optString("name"))) {
                    return optJSONObject.optBoolean("value", true);
                }
            }
        } catch (JSONException unused) {
        }
        return true;
    }

    public static String[] re() {
        return !mi() ? new String[]{"", ""} : m();
    }

    public static String st() {
        Map<String, String> st2 = st(false);
        String str = st2 != null ? st2.get(SocializeProtocolConstants.PROTOCOL_KEY_MAC) : "";
        return str == null ? "" : str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0070 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] ix(boolean r16) {
        /*
            boolean r0 = dm()
            if (r0 == 0) goto Lf
            java.lang.String r0 = com.byazt.iv.q.l
            java.lang.String r1 = com.byazt.iv.q.eb
            java.lang.String[] r0 = new java.lang.String[]{r0, r1}
            return r0
        Lf:
            r0 = 2
            java.lang.String[] r0 = new java.lang.String[r0]
            r1 = 0
            java.lang.String r2 = ""
            r0[r1] = r2
            r3 = 1
            r0[r3] = r2
            com.byazt.eb.k r4 = com.byazt.eb.k.st()
            java.lang.String r4 = r4.f()
            java.lang.String r5 = "time"
            java.lang.String r6 = "value"
            r7 = 0
            r9 = 0
            if (r4 == 0) goto L43
            org.json.JSONObject r10 = new org.json.JSONObject     // Catch: org.json.JSONException -> L3f
            r10.<init>(r4)     // Catch: org.json.JSONException -> L3f
            java.lang.String r4 = r10.getString(r6)     // Catch: org.json.JSONException -> L3f
            java.lang.String r4 = com.byazt.hd.st.l(r4)     // Catch: org.json.JSONException -> L3f
            long r10 = r10.getLong(r5)     // Catch: org.json.JSONException -> L3d
            goto L45
        L3d:
            r10 = r7
            goto L61
        L3f:
            r10 = r7
            r4 = r9
            r6 = r4
            goto L62
        L43:
            r10 = r7
            r4 = r9
        L45:
            com.byazt.eb.k r12 = com.byazt.eb.k.st()     // Catch: org.json.JSONException -> L61
            java.lang.String r12 = r12.q()     // Catch: org.json.JSONException -> L61
            if (r12 == 0) goto L61
            org.json.JSONObject r13 = new org.json.JSONObject     // Catch: org.json.JSONException -> L61
            r13.<init>(r12)     // Catch: org.json.JSONException -> L61
            java.lang.String r6 = r13.getString(r6)     // Catch: org.json.JSONException -> L61
            java.lang.String r6 = com.byazt.hd.st.l(r6)     // Catch: org.json.JSONException -> L61
            long r7 = r13.getLong(r5)     // Catch: org.json.JSONException -> L62
            goto L62
        L61:
            r6 = r9
        L62:
            if (r4 != 0) goto L66
            if (r6 == 0) goto L71
        L66:
            r0[r1] = r4
            com.byazt.iv.q.k = r4
            r0[r3] = r6
            com.byazt.iv.q.re = r6
            if (r16 == 0) goto L71
            return r0
        L71:
            java.util.concurrent.atomic.AtomicBoolean r5 = com.byazt.iv.q.ix
            boolean r5 = r5.getAndSet(r1)
            if (r5 == 0) goto L99
            java.lang.String[] r0 = lg()
            r5 = r0[r1]
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto Lcb
            r5 = r0[r3]
            boolean r5 = android.text.TextUtils.isEmpty(r5)
            if (r5 == 0) goto Lcb
            if (r4 != 0) goto L90
            r4 = r2
        L90:
            r0[r1] = r4
            if (r6 != 0) goto L95
            goto L96
        L95:
            r2 = r6
        L96:
            r0[r3] = r2
            goto Lcb
        L99:
            r12 = 3600000(0x36ee80, double:1.7786363E-317)
            if (r4 == 0) goto La8
            long r14 = java.lang.System.currentTimeMillis()
            long r14 = r14 - r10
            int r2 = (r14 > r12 ? 1 : (r14 == r12 ? 0 : -1))
            if (r2 <= 0) goto La8
            r4 = r9
        La8:
            if (r6 == 0) goto Lb4
            long r10 = java.lang.System.currentTimeMillis()
            long r10 = r10 - r7
            int r2 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r2 <= 0) goto Lb4
            goto Lb5
        Lb4:
            r9 = r6
        Lb5:
            boolean r2 = android.text.TextUtils.isEmpty(r4)
            if (r2 == 0) goto Lc7
            boolean r2 = android.text.TextUtils.isEmpty(r9)
            if (r2 != 0) goto Lc2
            goto Lc7
        Lc2:
            java.lang.String[] r0 = lg()
            goto Lcb
        Lc7:
            r0[r1] = r4
            r0[r3] = r9
        Lcb:
            r1 = r0[r1]
            com.byazt.iv.q.l = r1
            r1 = r0[r3]
            com.byazt.iv.q.eb = r1
            long r1 = java.lang.System.currentTimeMillis()
            com.byazt.iv.q.mi = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.q.ix(boolean):java.lang.String[]");
    }

    public static Map<String, String> st(boolean z) {
        Map<String, String> k2;
        if (!mi()) {
            return m;
        }
        if (sl.get()) {
            return k(z);
        }
        synchronized (q.class) {
            k2 = k(z);
        }
        return k2;
    }

    public static String[] l(boolean z) {
        String[] strArr = {"", ""};
        try {
            Map<String, String> st2 = st(z);
            if (st2 != null) {
                strArr[0] = st2.get("enc_ipv4");
                strArr[1] = st2.get("enc_ipv6");
                return strArr;
            }
        } catch (Throwable th) {
            com.byazt.hd.ax.st(th);
        }
        return strArr;
    }

    private static boolean l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        char charAt = str.charAt(0);
        if ((charAt != '2' && charAt != '3' && charAt != '5') || str.length() < 2) {
            return false;
        }
        char charAt2 = str.charAt(1);
        if (charAt2 >= '0' && charAt2 <= '9') {
            return true;
        }
        if (charAt2 < 'a' || charAt2 > 'f') {
            return charAt2 >= 'A' && charAt2 <= 'F';
        }
        return true;
    }

    public static String st(String str) {
        if (!TextUtils.isEmpty(dm) && !sl.st(lg, 1800000L)) {
            return dm;
        }
        String l2 = com.byazt.eb.k.st().l("dev14", 1800000L);
        if (TextUtils.isEmpty(l2)) {
            if (str == null) {
                str = v.ax();
            }
            dm = str;
        } else {
            dm = com.byazt.hd.st.l(l2);
        }
        lg = System.currentTimeMillis();
        return dm;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x011a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static void st(java.util.Map<java.lang.String, java.net.NetworkInterface> r18) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.byazt.iv.q.st(java.util.Map):void");
    }

    public static String k() {
        if (dm()) {
            return eb;
        }
        return v.ix(false)[1];
    }

    public static void ix(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        com.byazt.eb.k.st().k("dev14", com.byazt.hd.st.ix(str));
        dm = str;
        lg = System.currentTimeMillis();
    }

    private static void ix(Map<String, NetworkInterface> map) {
        String[] strArr = {"", ""};
        Iterator<Map.Entry<String, NetworkInterface>> it = map.entrySet().iterator();
        boolean z = false;
        boolean z2 = false;
        while (it.hasNext()) {
            NetworkInterface value = it.next().getValue();
            if (value != null) {
                for (InetAddress inetAddress : ix(value)) {
                    boolean z3 = inetAddress instanceof Inet4Address;
                    if (!z3 || !z) {
                        if (z3 || !z2) {
                            if (st(z3, inetAddress, strArr)) {
                                if (!TextUtils.isEmpty(strArr[0]) && !TextUtils.isEmpty(strArr[1])) {
                                    Map<String, String> map2 = m;
                                    map2.put("local_ipv4", strArr[0]);
                                    map2.put("local_ipv6", strArr[1]);
                                    return;
                                }
                            } else {
                                String hostAddress = inetAddress.getHostAddress();
                                if (!TextUtils.isEmpty(hostAddress) && !hostAddress.startsWith("127")) {
                                    if (z3) {
                                        com.byazt.eb.k.st().t(com.byazt.hd.st.ix(hostAddress));
                                        strArr[0] = hostAddress;
                                        k = hostAddress;
                                        l = hostAddress;
                                        if (z2) {
                                            Map<String, String> map3 = m;
                                            map3.put("local_ipv4", hostAddress);
                                            map3.put("local_ipv6", strArr[1]);
                                            return;
                                        }
                                        z = true;
                                    } else {
                                        int indexOf = hostAddress.indexOf(37);
                                        if (indexOf >= 0) {
                                            hostAddress = hostAddress.substring(0, indexOf);
                                        }
                                        if (l(hostAddress)) {
                                            com.byazt.eb.k.st().ax(com.byazt.hd.st.ix(hostAddress));
                                            strArr[1] = hostAddress;
                                            re = hostAddress;
                                            eb = hostAddress;
                                            if (z) {
                                                Map<String, String> map4 = m;
                                                map4.put("local_ipv4", strArr[0]);
                                                map4.put("local_ipv6", hostAddress);
                                                return;
                                            }
                                            z2 = true;
                                        } else {
                                            continue;
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private static String st(NetworkInterface networkInterface) throws SocketException {
        com.byazt.cy.k f = com.byazt.hv.dm.iy().f();
        if (f != null && !f.k()) {
            return f.v();
        }
        byte[] hardwareAddress = networkInterface.getHardwareAddress();
        if (hardwareAddress == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (byte b : hardwareAddress) {
            sb.append(String.format("%02X:", Byte.valueOf(b)));
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private static List<InetAddress> ix(NetworkInterface networkInterface) {
        if (networkInterface == null) {
            return Collections.emptyList();
        }
        try {
            Object st2 = gi.st(networkInterface, "java.net.NetworkInterface", "addrs", null);
            if (!(st2 instanceof InetAddress[])) {
                return Collections.list(networkInterface.getInetAddresses());
            }
            return Arrays.asList((InetAddress[]) st2);
        } catch (Throwable unused) {
            return Collections.list(networkInterface.getInetAddresses());
        }
    }

    private static String ix(byte[] bArr) {
        return (bArr[0] & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + (bArr[1] & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + (bArr[2] & 255) + FileUtil.FILE_EXTENSION_SEPARATOR + (bArr[3] & 255);
    }

    private static boolean st(boolean z, InetAddress inetAddress, String[] strArr) {
        Field declaredField;
        if (z) {
            try {
                if (!TextUtils.isEmpty(strArr[0])) {
                    return true;
                }
            } catch (Throwable unused) {
                return false;
            }
        }
        if (!z && !TextUtils.isEmpty(strArr[1])) {
            return true;
        }
        if (z) {
            declaredField = InetAddress.class.getDeclaredField("holder");
        } else {
            declaredField = Inet6Address.class.getDeclaredField("holder6");
        }
        declaredField.setAccessible(true);
        Object obj = declaredField.get(inetAddress);
        Class<?> cls = obj.getClass();
        if (z) {
            Field declaredField2 = cls.getDeclaredField(a.G0);
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            int intValue = obj2 instanceof Integer ? ((Integer) obj2).intValue() : 0;
            byte[] bArr = {(byte) ((intValue >>> 24) & 255), (byte) ((intValue >>> 16) & 255), (byte) ((intValue >>> 8) & 255), (byte) (intValue & 255)};
            String ix2 = ix(bArr);
            if (bArr[0] != Byte.MAX_VALUE) {
                strArr[0] = ix2;
            }
        } else {
            Field declaredField3 = cls.getDeclaredField("ipaddress");
            declaredField3.setAccessible(true);
            Object obj3 = declaredField3.get(obj);
            if (obj3 instanceof byte[]) {
                String st2 = st((byte[]) obj3);
                if (!l(st2)) {
                    return true;
                }
                strArr[1] = st2;
            }
        }
        return true;
    }

    private static String st(byte[] bArr) {
        StringBuilder sb = new StringBuilder(39);
        for (int i = 0; i < 8; i++) {
            int i2 = i << 1;
            sb.append(Integer.toHexString(((bArr[i2] << 8) & MotionEventCompat.ACTION_POINTER_INDEX_MASK) | (bArr[i2 + 1] & 255)));
            if (i < 7) {
                sb.append(":");
            }
        }
        return sb.toString();
    }
}
