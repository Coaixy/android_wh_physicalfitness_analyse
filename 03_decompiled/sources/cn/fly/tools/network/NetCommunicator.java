package cn.fly.tools.network;

import android.os.Handler;
import android.os.Message;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.FlyProduct;
import cn.fly.commons.ad;
import cn.fly.commons.f;
import cn.fly.commons.n;
import cn.fly.commons.q;
import cn.fly.tools.FlyLog;
import cn.fly.tools.b.c;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.UIHandler;
import cn.fly.tools.utils.i;
import com.igexin.push.g.s;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.InputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class NetCommunicator implements PublicMemberKeeper {
    public static final String KEY_DUID_PREVIOUS = "duidPrevious";
    public static final String KEY_IS_MODIFIED = "isModified";
    private BigInteger b;
    private BigInteger c;
    private FlyRSA d;
    private NetworkHelper e;
    private NetworkHelper.NetworkTimeOut f;
    private ThreadPoolExecutor g;
    public static final String KEY_DUID = n.a("004?babebgba");

    /* renamed from: a, reason: collision with root package name */
    private static final ThreadPoolExecutor f1474a = new ThreadPoolExecutor(3, 20, 60, TimeUnit.SECONDS, new LinkedBlockingDeque());

    public static class Callback<T> implements PublicMemberKeeper {
        public void onResultError(Throwable th) {
        }

        public void onResultOk(T t) {
        }
    }

    public static class NetworkError extends Exception implements PublicMemberKeeper {
        private static final long serialVersionUID = -8447657431687664787L;

        public NetworkError(String str) {
            super(str);
        }
    }

    public NetCommunicator(int i, String str, String str2) {
        this(i, str, str2, null);
    }

    public static String checkHRU(String str) {
        return C1257r.b(str, true);
    }

    public static String checkHttpRequestUrl(String str) {
        return C1257r.b(str);
    }

    public static String dynaMU(String str) {
        return C1257r.a(str, true);
    }

    public static String dynamicModifyUrl(String str) {
        return C1257r.a(str);
    }

    public static HashMap<String, String> getCommonDefaultHeaders() throws Throwable {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put(n.a("003Zcf2d4ca"), q.a());
        hashMap.put(n.a("013Lcidg*dLbhficcbaWdcg bg,g.ca"), ad.e());
        hashMap.put(n.a("0049bdbibgba"), c.a(FlySDK.getContext()).d().ap());
        return hashMap;
    }

    public static synchronized String getDUID(FlyProduct flyProduct) {
        String a2;
        synchronized (NetCommunicator.class) {
            a2 = f.a(flyProduct);
        }
        return a2;
    }

    public static synchronized HashMap<String, Object> getDUIDWithModifyInfo(FlyProduct flyProduct) {
        HashMap<String, Object> b;
        synchronized (NetCommunicator.class) {
            b = f.b(flyProduct);
        }
        return b;
    }

    public void addTcpIntercept(String str) {
    }

    public void removeTcpIntercept(String str) {
    }

    public <T> void request(HashMap<String, Object> hashMap, String str, boolean z, Callback<T> callback) {
        request(true, null, hashMap, str, z, callback);
    }

    public <T> T requestSynchronized(HashMap<String, Object> hashMap, String str, boolean z) throws Throwable {
        return (T) requestSynchronized((HashMap<String, String>) null, hashMap, str, z);
    }

    public String requestSynchronizedGet(String str, HashMap<String, Object> hashMap, HashMap<String, String> hashMap2) throws Throwable {
        return this.e.httpGetNew(str, hashMap, hashMap2, this.f);
    }

    public <T> T requestWithoutEncode(boolean z, HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z2) throws Throwable {
        return (T) a(z, hashMap, a(hashMap2), str, true, false, z2);
    }

    public void setThreadPool(ThreadPoolExecutor threadPoolExecutor) {
        this.g = threadPoolExecutor;
    }

    public NetCommunicator(int i, String str, String str2, NetworkHelper.NetworkTimeOut networkTimeOut) {
        this.d = new FlyRSA(i);
        this.b = new BigInteger(str, 16);
        this.c = new BigInteger(str2, 16);
        this.e = new NetworkHelper();
        if (networkTimeOut != null) {
            this.f = networkTimeOut;
        } else {
            NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
            this.f = networkTimeOut2;
            networkTimeOut2.readTimout = 30000;
            networkTimeOut2.connectionTimeout = 5000;
        }
        this.g = f1474a;
    }

    public <T> void request(HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z, Callback<T> callback) {
        request(true, hashMap, hashMap2, str, z, callback);
    }

    public <T> T requestSynchronized(HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z) throws Throwable {
        return (T) requestSynchronized(true, hashMap, hashMap2, str, z);
    }

    private String a(HashMap<String, Object> hashMap) {
        if (hashMap == null) {
            return "{}";
        }
        String fromHashMap = HashonHelper.fromHashMap(hashMap);
        return fromHashMap.length() == 0 ? "{}" : fromHashMap;
    }

    public <T> void request(final boolean z, final HashMap<String, String> hashMap, final HashMap<String, Object> hashMap2, final String str, final boolean z2, final Callback<T> callback) {
        this.g.execute(new i() { // from class: cn.fly.tools.network.NetCommunicator.1
            @Override // cn.fly.tools.utils.i
            public void a() {
                try {
                    final Object requestSynchronized = NetCommunicator.this.requestSynchronized(z, hashMap, hashMap2, str, z2);
                    if (callback != null) {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.network.NetCommunicator.1.1
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                callback.onResultOk(requestSynchronized);
                                return false;
                            }
                        });
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    if (callback != null) {
                        UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.tools.network.NetCommunicator.1.2
                            @Override // android.os.Handler.Callback
                            public boolean handleMessage(Message message) {
                                callback.onResultError(th);
                                return false;
                            }
                        });
                    }
                }
            }
        });
    }

    public <T> T requestSynchronized(String str, String str2, boolean z) throws Throwable {
        return (T) requestSynchronized((HashMap<String, String>) null, str, str2, z);
    }

    public <T> T requestSynchronized(HashMap<String, String> hashMap, String str, String str2, boolean z) throws Throwable {
        return (T) requestSynchronized(true, hashMap, str, str2, z);
    }

    public <T> T requestSynchronized(boolean z, HashMap<String, String> hashMap, HashMap<String, Object> hashMap2, String str, boolean z2) throws Throwable {
        return (T) a(z, hashMap, a(hashMap2), str, z2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private <T> T a(boolean z, HashMap<String, String> hashMap, String str, String str2, boolean z2, boolean z3, boolean z4) throws Throwable {
        byte[] c = C1257r.c();
        byte[] a2 = a(c, str, z2);
        String[] strArr = new String[1];
        HttpResponseCallback a3 = a(c, strArr, z4);
        if (z3) {
            String encodeToString = Base64.encodeToString(a2, 2);
            HashMap<String, String> a4 = a(z, hashMap, str, encodeToString.getBytes(s.b).length);
            StringPart stringPart = new StringPart();
            stringPart.append(encodeToString);
            FlyLog.getInstance().d(">>>  request(" + str2 + "): " + str + "\nheader = " + a4.toString(), new Object[0]);
            this.e.rawPost(str2, a4, stringPart, -1, a3, this.f);
        } else {
            HashMap<String, String> a5 = a(z, hashMap, str, -1);
            FlyLog.getInstance().d(">>>  request(" + str2 + "): " + str + "\nheader = " + a5.toString(), new Object[0]);
            this.e.httpPostWithBytes(str2, a2, a5, -1, a3, this.f);
        }
        if (strArr[0] == 0) {
            return null;
        }
        FlyLog.getInstance().d(">>> response(" + str2 + "): " + strArr[0], new Object[0]);
        if (z4) {
            return (T) a(strArr[0]);
        }
        return (T) strArr[0];
    }

    public <T> T requestSynchronized(boolean z, HashMap<String, String> hashMap, String str, String str2, boolean z2) throws Throwable {
        return (T) a(z, hashMap, str, str2, z2, true, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private byte[] a(byte[] bArr, String str, boolean z) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        byte[] byteArray;
        ByteArrayOutputStream byteArrayOutputStream2;
        BufferedOutputStream bufferedOutputStream = null;
        if (z) {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    try {
                        BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(gZIPOutputStream);
                        try {
                            bufferedOutputStream2.write(str.getBytes(s.b));
                            bufferedOutputStream2.flush();
                            C1257r.a(bufferedOutputStream2, gZIPOutputStream, byteArrayOutputStream);
                            byteArray = byteArrayOutputStream.toByteArray();
                        } catch (Throwable th) {
                            th = th;
                            bufferedOutputStream = bufferedOutputStream2;
                            C1257r.a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    gZIPOutputStream = null;
                }
            } catch (Throwable th4) {
                th = th4;
                byteArrayOutputStream = null;
                gZIPOutputStream = null;
            }
        } else {
            byteArray = str.getBytes(s.b);
        }
        try {
            byteArrayOutputStream2 = new ByteArrayOutputStream();
            try {
                DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
                try {
                    byte[] encode = this.d.encode(bArr, this.b, this.c);
                    dataOutputStream.writeInt(encode.length);
                    dataOutputStream.write(encode);
                    byte[] AES128Encode = Data.AES128Encode(bArr, byteArray);
                    dataOutputStream.writeInt(AES128Encode.length);
                    dataOutputStream.write(AES128Encode);
                    dataOutputStream.flush();
                    C1257r.a(dataOutputStream, byteArrayOutputStream2);
                    return byteArrayOutputStream2.toByteArray();
                } catch (Throwable th5) {
                    th = th5;
                    bufferedOutputStream = dataOutputStream;
                    C1257r.a(bufferedOutputStream, byteArrayOutputStream2);
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream2 = null;
        }
    }

    private HashMap<String, String> a(boolean z, HashMap<String, String> hashMap, String str, int i) throws Throwable {
        HashMap<String, String> hashMap2;
        if (!z) {
            hashMap2 = null;
        } else if (i > 0) {
            hashMap2 = a(str, i);
        } else {
            hashMap2 = getCommonDefaultHeaders();
        }
        if (hashMap2 == null) {
            hashMap2 = new HashMap<>();
        }
        if (hashMap != null) {
            hashMap2.putAll(hashMap);
        }
        return hashMap2;
    }

    private HashMap<String, String> a(String str, int i) throws Throwable {
        HashMap<String, String> commonDefaultHeaders = getCommonDefaultHeaders();
        commonDefaultHeaders.put(n.a("004FdgbgchAc"), Data.MD5(str + FlySDK.getAppSecret()));
        commonDefaultHeaders.put(n.a("014Qcbbi5cgdcgQfidc]dcGch1gf"), String.valueOf(i));
        return commonDefaultHeaders;
    }

    private HttpResponseCallback a(final byte[] bArr, final String[] strArr, final boolean z) {
        return new HttpResponseCallback() { // from class: cn.fly.tools.network.NetCommunicator.2
            @Override // cn.fly.tools.network.HttpResponseCallback
            public void onResponse(HttpConnection httpConnection) throws Throwable {
                InputStream inputStream;
                int responseCode = httpConnection.getResponseCode();
                ByteArrayOutputStream byteArrayOutputStream = null;
                try {
                    inputStream = responseCode == 200 ? httpConnection.getInputStream() : httpConnection.getErrorStream();
                    try {
                        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                        try {
                            byte[] bArr2 = new byte[1024];
                            for (int read = inputStream.read(bArr2); read != -1; read = inputStream.read(bArr2)) {
                                byteArrayOutputStream2.write(bArr2, 0, read);
                            }
                            byte[] byteArray = byteArrayOutputStream2.toByteArray();
                            if (responseCode != 200) {
                                HashMap fromJson = HashonHelper.fromJson(new String(byteArray, s.b));
                                fromJson.put(n.a("010fgghLcjMgbgVbedg"), Integer.valueOf(responseCode));
                                throw new NetworkError(HashonHelper.fromHashMap(fromJson));
                            }
                            if (z) {
                                long a2 = NetCommunicator.this.a(httpConnection);
                                if (a2 == -1 || a2 != byteArray.length) {
                                    HashMap hashMap = new HashMap();
                                    hashMap.put(n.a("010fggh;cj!gbg,bedg"), Integer.valueOf(responseCode));
                                    hashMap.put(n.a("0060dgOgbg0bedg"), -2);
                                    hashMap.put(n.a("005d$bhbhbibh"), "Illegal content length");
                                    throw new NetworkError(HashonHelper.fromHashMap(hashMap));
                                }
                                strArr[0] = NetCommunicator.this.a(bArr, byteArray);
                            } else {
                                strArr[0] = new String(byteArray, s.b);
                            }
                            C1257r.a(byteArrayOutputStream2, inputStream);
                        } catch (Throwable th) {
                            th = th;
                            byteArrayOutputStream = byteArrayOutputStream2;
                            C1257r.a(byteArrayOutputStream, inputStream);
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    inputStream = null;
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long a(HttpConnection httpConnection) throws Throwable {
        List<String> a2 = a(httpConnection, n.a("014!cbbi.cgdcg<fidc9dcUchQgf"));
        if (a2 == null || a2.size() <= 0) {
            return -1L;
        }
        return Long.parseLong(a2.get(0));
    }

    private List<String> a(HttpConnection httpConnection, String str) throws Throwable {
        Map<String, List<String>> headerFields = httpConnection.getHeaderFields();
        if (headerFields == null || headerFields.isEmpty()) {
            return null;
        }
        for (String str2 : headerFields.keySet()) {
            if (str2 != null && str2.equals(str)) {
                return headerFields.get(str2);
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String a(byte[] bArr, byte[] bArr2) throws Throwable {
        return new String(Data.AES128Decode(bArr, Base64.decode(bArr2, 2)), s.b);
    }

    private Object a(String str) throws Throwable {
        if (str != null) {
            HashMap fromJson = HashonHelper.fromJson(str.trim());
            if (!fromJson.isEmpty()) {
                Object obj = fromJson.get(n.a("003VbhOd7dg"));
                return obj == null ? fromJson.get(n.a("004Vba6bgb")) : obj;
            }
            HashMap hashMap = new HashMap();
            hashMap.put(n.a("006@dg-gbg^bedg"), -1);
            hashMap.put(n.a("005dNbhbhbibh"), "RS is empty");
            throw new NetworkError(HashonHelper.fromHashMap(hashMap));
        }
        HashMap hashMap2 = new HashMap();
        hashMap2.put(n.a("006 dgIgbg3bedg"), -1);
        hashMap2.put(n.a("005dJbhbhbibh"), "RS is empty");
        throw new NetworkError(HashonHelper.fromHashMap(hashMap2));
    }
}
