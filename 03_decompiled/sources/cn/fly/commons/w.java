package cn.fly.commons;

import android.content.Intent;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.a;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ReflectHelper;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class w {

    /* renamed from: a, reason: collision with root package name */
    public static volatile boolean f1290a = false;
    private static w b;
    private File c;
    private final AtomicBoolean f = new AtomicBoolean(false);
    private volatile List<Pair<Integer, String>> g = new ArrayList();
    private AtomicInteger h = new AtomicInteger(100);
    private BigInteger d = new BigInteger("f53c224aefb38daa0825c1b8ea691b16d2e16db10880548afddd780c6670a091a11dafa954ea4a9483797fda1045d2693a08daa48cf9cedce1e8733b857304cb", 16);
    private BigInteger e = new BigInteger("27749621e6ca022469645faed16e8261acf6af822467382d55c24bb9bc02356ab16e76ddc799dc8ba6b4f110411996eeb63505c9dcf969d3fc085d712f0f1a9713b67aa1128d7cc41bda363afb0ec7ade60e542a4e22869395331cc0096de412034551e98bb2629ae1b7168b8bc82006d064ab335d8567283e70beb6a49e9423", 16);

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private int f1292a;
        private int b;
        private String c;
        private String d;

        private a() {
        }

        private void b(final int i, final int i2, final String str, final String str2) {
            FlyLog.getInstance().d("[LGSM] SLR: onL", new Object[0]);
            if (w.a().a(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.w.a.1
                @Override // cn.fly.tools.utils.i
                public void a() throws Throwable {
                    FlyLog.getInstance().d("[LGSM] SLR: Ins", new Object[0]);
                    HashMap hashMap = new HashMap();
                    hashMap.put(n.a("010=dgbacfeiKdQbhdgbgbiWc"), Integer.valueOf(i));
                    hashMap.put(n.a("006;dgbacfdaHbEch"), str);
                    hashMap.put(n.a("004gJca1hd"), Integer.valueOf(i2));
                    hashMap.put(n.a("005d'bhbhBbg"), Long.valueOf(System.currentTimeMillis()));
                    String encode = URLEncoder.encode(str2);
                    if (TextUtils.isEmpty(encode)) {
                        encode = str2;
                    }
                    hashMap.put(n.a("003@bddgch"), Base64.encodeToString(encode.getBytes(com.igexin.push.g.s.b), 2));
                    hashMap.put(n.a("005gSbgbdAd%dg"), 1);
                    FlyLog.getInstance().d("[LGSM] W l " + hashMap, new Object[0]);
                    w.b(i2).a(HashonHelper.fromHashMap(hashMap));
                }
            }) && aa.b()) {
                FlyLog.getInstance().d("[LGSM] SLR: U", new Object[0]);
                ac.b.execute(new c());
            }
        }

        public a a(int i, int i2, String str, String str2) {
            this.f1292a = i;
            this.b = i2;
            this.c = str;
            this.d = str2;
            return this;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                b(this.f1292a, this.b, this.c, this.d);
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
            }
        }
    }

    public static class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (cn.fly.commons.c.d()) {
                    DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.w.c.1
                        @Override // cn.fly.tools.utils.DH.DHResponder
                        public void onResponse(DH.DHResponse dHResponse) {
                            if (n.a("004c*biJcd").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                return;
                            }
                            w.a().a(new cn.fly.tools.utils.i() { // from class: cn.fly.commons.w.c.1.1
                                @Override // cn.fly.tools.utils.i
                                public void a() throws Throwable {
                                    FlyLog.getInstance().d("[LGSM] UCLR", new Object[0]);
                                    w.b(1).a(new b());
                                    w.b(4).a(new b());
                                }
                            });
                        }
                    });
                } else {
                    FlyLog.getInstance().d("[LGSM] ULR Ck nt: FBDN", new Object[0]);
                }
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    private w() {
    }

    public void b() {
        if (this.f.compareAndSet(false, true)) {
            FlyLog.getInstance().d("[LGSM] Sd last", new Object[0]);
            ac.b.execute(new c());
        }
    }

    public static synchronized w a() {
        w wVar;
        synchronized (w.class) {
            try {
                if (b == null) {
                    b = new w();
                }
                wVar = b;
            } catch (Throwable th) {
                throw th;
            }
        }
        return wVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static cn.fly.tools.a b(int i) {
        return new cn.fly.tools.a(n.a("005AbjbdRae+ch"), n.a("005AbjbdRae+ch") + "-" + i, 50);
    }

    public static class b implements a.InterfaceC0028a {

        /* renamed from: a, reason: collision with root package name */
        ArrayList<HashMap<String, Object>> f1294a;
        int b;
        String c;

        private b() {
            this.f1294a = new ArrayList<>();
            this.b = -1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        private String b(String str) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            byte[] bArr;
            GZIPOutputStream gZIPOutputStream;
            Throwable th2;
            try {
                bArr = str.getBytes();
                byteArrayInputStream = new ByteArrayInputStream(bArr);
                try {
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        try {
                            gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                            try {
                                byte[] bArr2 = new byte[1024];
                                while (true) {
                                    int read = byteArrayInputStream.read(bArr2, 0, 1024);
                                    if (read == -1) {
                                        gZIPOutputStream.flush();
                                        C1257r.a(gZIPOutputStream);
                                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                                        byteArrayOutputStream.flush();
                                        String encodeToString = Base64.encodeToString(byteArray, 2);
                                        C1257r.a(byteArrayOutputStream, byteArrayInputStream);
                                        return encodeToString;
                                    }
                                    gZIPOutputStream.write(bArr2, 0, read);
                                }
                            } catch (Throwable th3) {
                                th2 = th3;
                                C1257r.a(gZIPOutputStream);
                                throw th2;
                            }
                        } catch (Throwable th4) {
                            gZIPOutputStream = null;
                            th2 = th4;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        bArr = null;
                        C1257r.a(bArr, byteArrayInputStream);
                        throw th;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    C1257r.a(bArr, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th7) {
                byteArrayInputStream = null;
                th = th7;
                bArr = null;
            }
        }

        @Override // cn.fly.tools.a.InterfaceC0028a
        public void a(String str) {
            FlyLog.getInstance().d("[LGSM] ULL onRd " + str, new Object[0]);
            HashMap<String, Object> fromJson = HashonHelper.fromJson(str);
            try {
                this.b = Integer.parseInt(String.valueOf(fromJson.get(n.a("010SdgbacfeiVdMbhdgbgbi1c"))));
            } catch (Throwable unused) {
            }
            this.c = (String) fromJson.get(n.a("006;dgbacfda%b(ch"));
            this.f1294a.add(fromJson);
        }

        @Override // cn.fly.tools.a.InterfaceC0028a
        public boolean a(DH.DHResponse dHResponse) {
            Object obj;
            FlyLog.getInstance().d("[LGSM] ULL onUd", new Object[0]);
            HashMap<String, Object> a2 = a(dHResponse, this.b, this.c);
            a2.put(n.a("006d1bhbhbddgch"), this.f1294a);
            try {
                String b = b(HashonHelper.fromHashMap(a2));
                this.f1294a.clear();
                HashMap<String, Object> hashMap = new HashMap<>();
                hashMap.put("m", b);
                NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                networkTimeOut.readTimout = 10000;
                networkTimeOut.connectionTimeout = 10000;
                HashMap<String, String> hashMap2 = new HashMap<>();
                hashMap2.put(n.a("013.cidg(dFbhficcbaWdcg:bgMg%ca"), ad.e());
                hashMap2.put(n.a("004Ebdbibgba"), dHResponse.getODH());
                String str = j.a().a(com.kuaishou.weapon.p0.t.n) + "/errlog";
                FlyLog.getInstance().d("[LGSM] ULL onUd: Req", new Object[0]);
                String httpPostNew = new NetworkHelper().httpPostNew(str, hashMap, hashMap2, networkTimeOut);
                FlyLog.getInstance().d("[LGSM] ULL onUd: " + String.format("Resp(%s): %s", str, httpPostNew), new Object[0]);
                obj = HashonHelper.fromJson(httpPostNew).get(n.a("006QdgDgbgHbedg"));
            } catch (Throwable th) {
                FlyLog.getInstance().d("[LGSM] ULL onUd: E", new Object[0]);
                FlyLog.getInstance().d(th);
            }
            return (obj != null ? ((Integer) obj).intValue() : 0) == 200;
        }

        private HashMap<String, Object> a(DH.DHResponse dHResponse, int i, String str) {
            HashMap<String, Object> hashMap = new HashMap<>();
            hashMap.put(n.a("003.cfCd]ca"), q.a());
            hashMap.put(n.a("004*babebgba"), f.a((FlyProduct) null));
            hashMap.put(n.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
            hashMap.put(n.a("003[dgbacf"), str);
            hashMap.put(n.a("006!dgbacfbb-d8bh"), Integer.valueOf(i));
            hashMap.put(n.a("007bhhcb6bdWd"), dHResponse.getAppName());
            hashMap.put(n.a("006bhhhMcfch"), DH.SyncMtd.getPackageName());
            hashMap.put(n.a("006bhhCbb?d(bh"), String.valueOf(DH.SyncMtd.getAppVersion()));
            hashMap.put(n.a("005:bdbibaDde"), DH.SyncMtd.getModelForFly());
            if (cn.fly.commons.c.c()) {
                hashMap.put(n.a("008*ba6d1bbbgBadLbgba"), dHResponse.getDeviceKey());
            }
            hashMap.put(n.a("006^dgcadgbbOd+bh"), String.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
            hashMap.put(n.a("011cdgCdebibhcfIg9caKhd"), dHResponse.getDetailNetworkTypeForStatic());
            return hashMap;
        }
    }

    private void b(int i, String str) {
        Intent intent = new Intent();
        intent.setPackage(n.a("015ac1bjdg_fb-bhZd:dgbacfbj3e4bich"));
        intent.putExtra(n.a("007hbaBcfAb?chJd"), FlySDK.getContext().getPackageName());
        intent.putExtra(n.a("008h'bhbgbibhbg'g8ca"), i);
        intent.putExtra("ver", FlySDK.SDK_VERSION_CODE);
        intent.putExtra(n.a("003_bddgch"), a(str));
        ReflectHelper.invokeInstanceMethod(FlySDK.getContextSafely(), n.a("0131dgBdcJbadhbhbiJb!baHab%dgJg"), new Object[]{intent}, new Class[]{Intent.class}, 0);
    }

    public void a(int i, String str, int i2, String str2) {
        FlyLog.getInstance().d("[LGSM] Sd curr", new Object[0]);
        new a().a(i2, i, str, str2).run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(final Runnable runnable) {
        if (this.c == null) {
            File file = new File(FlySDK.getContext().getFilesDir(), n.a("005Ubj^e+bi4aZcf"));
            this.c = file;
            if (!file.exists()) {
                try {
                    this.c.createNewFile();
                } catch (Throwable unused) {
                }
            }
        }
        return v.a(this.c, new u() { // from class: cn.fly.commons.w.1
            @Override // cn.fly.commons.u
            public boolean a(FileLocker fileLocker) {
                runnable.run();
                return false;
            }
        });
    }

    public int a(int i, String str) {
        if (FlySDK.getContextSafely() == null) {
            return 0;
        }
        if (!f1290a) {
            if (this.h.get() < 0) {
                return 0;
            }
            if (this.h.getAndDecrement() > 0) {
                this.g.add(new Pair<>(Integer.valueOf(i), str));
                return 0;
            }
            this.g.clear();
            return 0;
        }
        if (!this.g.isEmpty()) {
            synchronized (this.g) {
                try {
                    if (!this.g.isEmpty()) {
                        for (Pair<Integer, String> pair : this.g) {
                            b(((Integer) pair.first).intValue(), (String) pair.second);
                        }
                        this.g.clear();
                    }
                } finally {
                }
            }
        }
        b(i, str);
        return 0;
    }

    private String a(String str) {
        DataOutputStream dataOutputStream;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] c2 = C1257r.c();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    byte[] encode = new FlyRSA(1024).encode(c2, this.d, this.e);
                    dataOutputStream.writeInt(encode.length);
                    dataOutputStream.write(encode);
                    byte[] AES128Encode = Data.AES128Encode(c2, str.getBytes(com.igexin.push.g.s.b));
                    dataOutputStream.writeInt(AES128Encode.length);
                    dataOutputStream.write(AES128Encode);
                    dataOutputStream.flush();
                    C1257r.a(dataOutputStream, byteArrayOutputStream);
                    return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
                } catch (Throwable th) {
                    th = th;
                    C1257r.a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                dataOutputStream = null;
            }
        } catch (Throwable th3) {
            FlyLog.getInstance().d(th3);
            return null;
        }
    }
}
