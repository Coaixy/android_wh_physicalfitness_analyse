package cn.fly.commons;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FlyRSA;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import java.io.BufferedOutputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.math.BigInteger;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class af {

    /* renamed from: a, reason: collision with root package name */
    private static final String f1186a = cn.fly.commons.a.l.a("002Agdhd");
    private static final String b = cn.fly.commons.a.l.a("005VemelJkjf");
    private static final String c = cn.fly.commons.a.l.a("005EemelMkMed5f");
    private static final String d = cn.fly.commons.a.l.a("016Bigifkgimijiijlieikgi'e4ggPdAedfgej");
    private static af e;
    private String f;
    private Context g = FlySDK.getContext();
    private TreeMap<String, Object> h;

    private af() {
    }

    public static af a() {
        if (e == null) {
            synchronized (af.class) {
                try {
                    if (e == null) {
                        e = new af();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    private String d() {
        this.h = new TreeMap<>();
        String str = null;
        try {
            String e2 = e();
            boolean a2 = a(f());
            if (TextUtils.isEmpty(e2)) {
                str = a(this.h);
            } else {
                FlyLog.getInstance().d("[%s] %s", f1186a, "tk status: " + a2);
                str = !a2 ? e2 : a(this.h);
            }
            e.f = str;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        return str;
    }

    private String e() {
        DataInputStream dataInputStream;
        FileInputStream fileInputStream;
        String str;
        DataInputStream dataInputStream2 = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.g, b);
            if (!dataCacheFile.exists() || dataCacheFile.length() <= 0) {
                str = null;
                fileInputStream = null;
            } else {
                fileInputStream = new FileInputStream(dataCacheFile);
                try {
                    dataInputStream = new DataInputStream(fileInputStream);
                } catch (Throwable th) {
                    th = th;
                    dataInputStream = null;
                }
                try {
                    str = dataInputStream.readUTF();
                    dataInputStream2 = dataInputStream;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        FlyLog.getInstance().d(th);
                        C1257r.a(dataInputStream, fileInputStream);
                        return null;
                    } catch (Throwable th3) {
                        C1257r.a(dataInputStream, fileInputStream);
                        throw th3;
                    }
                }
            }
            C1257r.a(dataInputStream2, fileInputStream);
            return str;
        } catch (Throwable th4) {
            th = th4;
            dataInputStream = null;
            fileInputStream = null;
        }
    }

    private HashMap<String, Object> f() {
        return a(d, ResHelper.readFromFileNoCompress(ResHelper.getDataCacheFile(this.g, c)));
    }

    public String b() {
        if (TextUtils.isEmpty(this.f)) {
            synchronized (af.class) {
                try {
                    if (TextUtils.isEmpty(this.f)) {
                        return d();
                    }
                } finally {
                }
            }
        }
        return this.f;
    }

    public String c() {
        String str = this.f;
        return TextUtils.isEmpty(str) ? e() : str;
    }

    private boolean a(HashMap<String, Object> hashMap) {
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final String[] strArr = new String[1];
        DH.requester(FlySDK.getContext()).getDeviceKey().request(new DH.DHResponder() { // from class: cn.fly.commons.af.1
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                strArr[0] = dHResponse.getDeviceKey();
                countDownLatch.countDown();
            }
        });
        try {
            this.h.put(cn.fly.commons.a.l.a("007 fgOedjGelekfd"), DH.SyncMtd.getManufacturerForFly());
            this.h.put(cn.fly.commons.a.l.a("005@egeled?gh"), DH.SyncMtd.getModelForFly());
            this.h.put(cn.fly.commons.a.l.a("006_gjfdgjee]gHek"), Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
            countDownLatch.await(100L, TimeUnit.MILLISECONDS);
            String str = strArr[0];
            if (!TextUtils.isEmpty(str)) {
                this.h.put(cn.fly.commons.a.l.a("008Ied-gTeeejYdgPffed"), str);
            }
            this.h.put(cn.fly.commons.a.l.a("004!edehejed"), f.a((FlyProduct) null));
            String MD5 = Data.MD5(new JSONObject(this.h).toString());
            TreeMap<String, Object> treeMap = new TreeMap<>();
            treeMap.put(cn.fly.commons.a.l.a("010MfkKgfgBek;eh7idedij"), MD5);
            b(treeMap);
            if (hashMap == null || hashMap.isEmpty() || !MD5.equals((String) hashMap.get(cn.fly.commons.a.l.a("010RfkJgfgMekIeh:idedij")))) {
                return true;
            }
            FlyLog.getInstance().d("[%s] %s", f1186a, "No changes");
            return false;
        } catch (Throwable th) {
            FlyLog.getInstance().e(th);
            return false;
        }
    }

    private void b(String str) {
        FileOutputStream fileOutputStream;
        DataOutputStream dataOutputStream = null;
        try {
            File dataCacheFile = ResHelper.getDataCacheFile(this.g, b);
            if (dataCacheFile != null) {
                fileOutputStream = new FileOutputStream(dataCacheFile);
                try {
                    DataOutputStream dataOutputStream2 = new DataOutputStream(fileOutputStream);
                    try {
                        dataOutputStream2.writeUTF(str);
                        dataOutputStream2.flush();
                        dataOutputStream = dataOutputStream2;
                    } catch (Throwable th) {
                        th = th;
                        dataOutputStream = dataOutputStream2;
                        try {
                            FlyLog.getInstance().d(th);
                            C1257r.a(dataOutputStream, fileOutputStream);
                            return;
                        } catch (Throwable th2) {
                            C1257r.a(dataOutputStream, fileOutputStream);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } else {
                fileOutputStream = null;
            }
            C1257r.a(dataOutputStream, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    private void b(TreeMap<String, Object> treeMap) {
        ResHelper.writeToFileNoCompress(ResHelper.getDataCacheFile(this.g, c), a(d, treeMap));
    }

    private String a(TreeMap<String, Object> treeMap) {
        HashMap hashMap;
        String str = null;
        if (!c.d() || treeMap == null || treeMap.isEmpty()) {
            return null;
        }
        try {
            HashMap hashMap2 = new HashMap();
            hashMap2.put(cn.fly.commons.a.l.a("007=fg[edjVelekfd"), treeMap.get(cn.fly.commons.a.l.a("007=fg[edjVelekfd")));
            hashMap2.put(cn.fly.commons.a.l.a("005@egeled7gh"), treeMap.get(cn.fly.commons.a.l.a("005@egeled7gh")));
            hashMap2.put(cn.fly.commons.a.l.a("006.gjfdgjee9g!ek"), treeMap.get(cn.fly.commons.a.l.a("006.gjfdgjee9g!ek")));
            hashMap2.put(cn.fly.commons.a.l.a("008IedMgBeeej3dgIffed"), treeMap.get(cn.fly.commons.a.l.a("008IedMgBeeej3dgIffed")));
            hashMap2.put(cn.fly.commons.a.l.a("004Oedehejed"), treeMap.get(cn.fly.commons.a.l.a("004Oedehejed")));
            HashMap<String, Object> hashMap3 = new HashMap<>();
            hashMap3.put(cn.fly.commons.a.l.a("006ekk@fi^gWfd"), q.a());
            hashMap3.put("m", a(HashonHelper.fromHashMap(hashMap2)));
            HashMap<String, String> hashMap4 = new HashMap<>();
            hashMap4.put(cn.fly.commons.a.l.a("013_flgj3gQekilffed[gfj*ej1j>fd"), ad.e());
            hashMap4.put(cn.fly.commons.a.l.a("004Hegelejed"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ap());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            HashMap fromJson = HashonHelper.fromJson(new NetworkHelper().httpPostNew(j.a().a("gclg") + cn.fly.commons.a.l.a("007m$elVkgf$ejed"), hashMap3, hashMap4, networkTimeOut));
            if (!"200".equals(String.valueOf(fromJson.get(cn.fly.commons.a.l.a("004dVeledQg")))) || (hashMap = (HashMap) fromJson.get(cn.fly.commons.a.l.a("0044edTeje"))) == null) {
                return null;
            }
            String str2 = (String) hashMap.get(cn.fly.commons.a.l.a("005j@elfiFgf"));
            try {
                e.f = str2;
                b(str2);
                return str2;
            } catch (Throwable th) {
                th = th;
                str = str2;
                FlyLog.getInstance().e(th);
                return str;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private String a(String str) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        ByteArrayOutputStream byteArrayOutputStream2;
        DataOutputStream dataOutputStream;
        byte[] c2 = C1257r.c();
        BufferedOutputStream bufferedOutputStream = null;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(gZIPOutputStream);
                    try {
                        bufferedOutputStream2.write(str.getBytes(com.igexin.push.g.s.b));
                        bufferedOutputStream2.flush();
                        C1257r.a(bufferedOutputStream2, gZIPOutputStream, byteArrayOutputStream);
                        byte[] AES128Encode = Data.AES128Encode(c2, byteArrayOutputStream.toByteArray());
                        byte[] encode = new FlyRSA(1024).encode(c2, new BigInteger("ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", 16), new BigInteger("191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", 16));
                        try {
                            byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                dataOutputStream = new DataOutputStream(byteArrayOutputStream2);
                            } catch (Throwable th) {
                                th = th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            byteArrayOutputStream2 = null;
                        }
                        try {
                            dataOutputStream.writeInt(encode.length);
                            dataOutputStream.write(encode);
                            dataOutputStream.writeInt(AES128Encode.length);
                            dataOutputStream.write(AES128Encode);
                            dataOutputStream.flush();
                            C1257r.a(dataOutputStream, byteArrayOutputStream2);
                            return Base64.encodeToString(byteArrayOutputStream2.toByteArray(), 2);
                        } catch (Throwable th3) {
                            th = th3;
                            bufferedOutputStream = dataOutputStream;
                            C1257r.a(bufferedOutputStream, byteArrayOutputStream2);
                            throw th;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        bufferedOutputStream = bufferedOutputStream2;
                        C1257r.a(bufferedOutputStream, gZIPOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
            } catch (Throwable th6) {
                th = th6;
                gZIPOutputStream = null;
            }
        } catch (Throwable th7) {
            th = th7;
            byteArrayOutputStream = null;
            gZIPOutputStream = null;
        }
    }

    private byte[] a(String str, TreeMap<String, Object> treeMap) {
        try {
            return Data.EncodeNoPadding(str, new JSONObject(treeMap).toString());
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return null;
        }
    }

    private HashMap<String, Object> a(String str, byte[] bArr) {
        try {
            return HashonHelper.fromJson(Data.AES128Decode(str, bArr));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return new HashMap<>();
        }
    }
}
