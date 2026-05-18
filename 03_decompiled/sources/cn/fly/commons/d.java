package cn.fly.commons;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.MDP;
import cn.fly.tools.network.NetCommunicator;
import cn.fly.tools.network.NetworkHelper;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.FileLocker;
import cn.fly.tools.utils.FileUtils;
import cn.fly.tools.utils.HashonHelper;
import cn.fly.tools.utils.ResHelper;
import cn.fly.tools.utils.SQLiteHelper;
import com.huawei.hms.framework.common.BundleUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileFilter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    private static d f1242a;
    private static volatile SQLiteHelper.SingleTableDB b;

    public static class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        private static final a[] f1248a = new a[3];
        private long b;
        private HashMap<String, Object> c;

        private a(long j, HashMap<String, Object> hashMap) {
            this.b = j;
            this.c = hashMap;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                v.a(v.a(v.b), new u() { // from class: cn.fly.commons.d.a.1
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        DH.requester(FlySDK.getContext()).getDetailNetworkTypeForStatic().request(new DH.DHResponder() { // from class: cn.fly.commons.d.a.1.1
                            @Override // cn.fly.tools.utils.DH.DHResponder
                            public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                                b b;
                                ContentValues contentValues = new ContentValues();
                                contentValues.put(n.a("004g0bgbdSd"), String.valueOf(a.this.b));
                                if (a.this.c != null) {
                                    a.this.c.put(n.a("006bhhQcf(d$ca"), q.a());
                                    a.this.c.put(n.a("006bhhhLcfch"), DH.SyncMtd.getPackageName());
                                    a.this.c.put(n.a("006bhhHbbHd$bh"), DH.SyncMtd.getAppVersionName());
                                    Long l = (Long) c.a(n.a("010Wdg+gHbh*bgd*chcaccba"), 0L);
                                    if (l.longValue() != 0) {
                                        a.this.c.put(n.a("010?dg=g:bh7bgd,chcaccba"), l);
                                    }
                                }
                                contentValues.put(n.a("004Tba>bgb"), Base64.encodeToString(Data.AES128Encode(Data.rawMD5(DH.SyncMtd.getManufacturerForFly()), HashonHelper.fromHashMap(a.this.c).getBytes(com.igexin.push.g.s.b)), 2));
                                SQLiteHelper.insert(d.b, contentValues);
                                long longValue = ((Long) c.a(n.a("0042baGd1be$h"), 2L)).longValue();
                                if (n.a("004c;bi>cd").equals(dHResponse.getDetailNetworkTypeForStatic())) {
                                    longValue = 120;
                                }
                                if (!c.d() || (b = b.b()) == null) {
                                    return;
                                }
                                if (longValue <= 0) {
                                    b.run();
                                } else {
                                    if (cn.fly.commons.a.l.a().a(longValue, b)) {
                                        return;
                                    }
                                    b.c();
                                }
                            }
                        });
                        return false;
                    }
                });
            } finally {
                try {
                } finally {
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static a b(long j, HashMap<String, Object> hashMap) {
            a[] aVarArr = f1248a;
            synchronized (aVarArr) {
                for (int i = 0; i < 3; i++) {
                    try {
                        a aVar = aVarArr[i];
                        if (aVar != null) {
                            aVar.b = j;
                            HashMap<String, Object> hashMap2 = aVar.c;
                            if (hashMap2 != null) {
                                hashMap2.clear();
                            }
                            aVar.c = hashMap;
                            aVarArr[i] = null;
                            return aVar;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return new a(j, hashMap);
            }
        }

        private void a() {
            try {
                a[] aVarArr = f1248a;
                synchronized (aVarArr) {
                    for (int i = 0; i < 3; i++) {
                        try {
                            if (aVarArr[i] == null) {
                                this.b = 0L;
                                HashMap<String, Object> hashMap = this.c;
                                if (hashMap != null) {
                                    hashMap.clear();
                                }
                                this.c = null;
                                aVarArr[i] = this;
                                return;
                            }
                        } finally {
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public static class b implements Runnable {
        private static final b[] b = {new b()};

        /* renamed from: a, reason: collision with root package name */
        public boolean f1251a = false;

        /* JADX INFO: Access modifiers changed from: private */
        public static b b() {
            b[] bVarArr = b;
            synchronized (bVarArr) {
                try {
                    b bVar = bVarArr[0];
                    if (bVar == null) {
                        return null;
                    }
                    bVarArr[0] = null;
                    if (bVar.f1251a) {
                        bVar.f1251a = false;
                    }
                    return bVar;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void c() {
            b[] bVarArr = b;
            synchronized (bVarArr) {
                try {
                    if (bVarArr[0] == null) {
                        bVarArr[0] = this;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            this.f1251a = false;
        }

        @Override // java.lang.Runnable
        public void run() {
            v.a(v.a(v.b), new u() { // from class: cn.fly.commons.d.b.1
                @Override // cn.fly.commons.u
                public boolean a(FileLocker fileLocker) {
                    DH.requester(FlySDK.getContext()).getDeviceKey().getDetailNetworkTypeForStatic().getDataNtTypeStrict().request(new DH.DHResponder() { // from class: cn.fly.commons.d.b.1.1
                        /* JADX WARN: Code restructure failed: missing block: B:10:0x0024, code lost:
                        
                            cn.fly.commons.a.l.a().d();
                         */
                        @Override // cn.fly.tools.utils.DH.DHResponder
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public void onResponse(cn.fly.tools.utils.DH.DHResponse r6) {
                            /*
                                r5 = this;
                                r0 = 50
                                java.lang.String[][] r1 = new java.lang.String[r0][]     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d$b$1 r2 = cn.fly.commons.d.b.AnonymousClass1.this     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d$b r2 = cn.fly.commons.d.b.this     // Catch: java.lang.Throwable -> L2c
                                int r2 = cn.fly.commons.d.b.a(r2, r1)     // Catch: java.lang.Throwable -> L2c
                            Lc:
                                if (r2 <= 0) goto L47
                                cn.fly.commons.d$b$1 r3 = cn.fly.commons.d.b.AnonymousClass1.this     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d$b r3 = cn.fly.commons.d.b.this     // Catch: java.lang.Throwable -> L2c
                                android.util.SparseArray r3 = cn.fly.commons.d.b.a(r3, r1, r2, r6)     // Catch: java.lang.Throwable -> L2c
                                int r4 = r3.size()     // Catch: java.lang.Throwable -> L2c
                                if (r4 != 0) goto L2e
                                cn.fly.commons.d$b$1 r4 = cn.fly.commons.d.b.AnonymousClass1.this     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d$b r4 = cn.fly.commons.d.b.this     // Catch: java.lang.Throwable -> L2c
                                boolean r4 = r4.f1251a     // Catch: java.lang.Throwable -> L2c
                                if (r4 == 0) goto L2e
                                cn.fly.commons.a.l r6 = cn.fly.commons.a.l.a()     // Catch: java.lang.Throwable -> L2c
                                r6.d()     // Catch: java.lang.Throwable -> L2c
                                goto L47
                            L2c:
                                r6 = move-exception
                                goto L4f
                            L2e:
                                int r4 = r3.size()     // Catch: java.lang.Throwable -> L2c
                                if (r4 <= 0) goto L3b
                                cn.fly.commons.d$b$1 r4 = cn.fly.commons.d.b.AnonymousClass1.this     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d$b r4 = cn.fly.commons.d.b.this     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d.b.a(r4, r3)     // Catch: java.lang.Throwable -> L2c
                            L3b:
                                if (r2 >= r0) goto L3e
                                goto L47
                            L3e:
                                cn.fly.commons.d$b$1 r2 = cn.fly.commons.d.b.AnonymousClass1.this     // Catch: java.lang.Throwable -> L2c
                                cn.fly.commons.d$b r2 = cn.fly.commons.d.b.this     // Catch: java.lang.Throwable -> L2c
                                int r2 = cn.fly.commons.d.b.a(r2, r1)     // Catch: java.lang.Throwable -> L2c
                                goto Lc
                            L47:
                                cn.fly.commons.d$b$1 r6 = cn.fly.commons.d.b.AnonymousClass1.this
                                cn.fly.commons.d$b r6 = cn.fly.commons.d.b.this
                                cn.fly.commons.d.b.a(r6)
                                return
                            L4f:
                                cn.fly.commons.d$b$1 r0 = cn.fly.commons.d.b.AnonymousClass1.this
                                cn.fly.commons.d$b r0 = cn.fly.commons.d.b.this
                                cn.fly.commons.d.b.a(r0)
                                throw r6
                            */
                            throw new UnsupportedOperationException("Method not decompiled: cn.fly.commons.d.b.AnonymousClass1.C00211.onResponse(cn.fly.tools.utils.DH$DHResponse):void");
                        }
                    });
                    return false;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(String[][] strArr) {
            long j;
            int i = 0;
            Cursor cursor = null;
            try {
                cursor = SQLiteHelper.query(d.b, new String[]{n.a("004gZbgbd$d"), n.a("004=ba.bgb")}, null, null, "time desc");
                if (cursor == null) {
                    if (cursor != null) {
                        try {
                            cursor.close();
                        } catch (Throwable unused) {
                        }
                    }
                    return 0;
                }
                if (!cursor.moveToFirst()) {
                    try {
                        cursor.close();
                    } catch (Throwable unused2) {
                    }
                    return 0;
                }
                long currentTimeMillis = System.currentTimeMillis();
                int i2 = 0;
                try {
                    do {
                        try {
                            String[] strArr2 = {cursor.getString(0), cursor.getString(1)};
                            try {
                                j = Long.parseLong(strArr2[0]);
                            } catch (Throwable unused3) {
                                j = -1;
                            }
                            if (j <= currentTimeMillis) {
                                strArr[i2] = strArr2;
                                i2++;
                            }
                            if (i2 < strArr.length) {
                            }
                            cursor.close();
                            return i2;
                        } catch (Throwable th) {
                            th = th;
                            i = i2;
                            try {
                                FlyLog.getInstance().w(th);
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Throwable unused4) {
                                    }
                                }
                                return i;
                            } catch (Throwable th2) {
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Throwable unused5) {
                                    }
                                }
                                throw th2;
                            }
                        }
                    } while (cursor.moveToNext());
                    cursor.close();
                    return i2;
                } catch (Throwable unused6) {
                    return i2;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public int a(SparseArray<String> sparseArray) {
            try {
                StringBuilder sb = new StringBuilder();
                int size = sparseArray.size();
                for (int i = 0; i < size; i++) {
                    if (sb.length() > 0) {
                        sb.append(", ");
                    }
                    sb.append('\'');
                    sb.append(sparseArray.valueAt(i));
                    sb.append('\'');
                }
                try {
                    return SQLiteHelper.delete(d.b, "time in (" + sb.toString() + ")", null);
                } catch (Throwable th) {
                    FlyLog.getInstance().w(th);
                    return SQLiteHelper.delete(d.b, "time in (" + sb.toString() + ")", null);
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().w(th2);
                return 0;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public SparseArray<String> a(String[][] strArr, int i, DH.DHResponse dHResponse) {
            HashMap<String, Object> hashMap;
            ArrayList arrayList;
            HashMap fromJson;
            String str;
            SparseArray<String> sparseArray = new SparseArray<>();
            try {
                hashMap = new HashMap<>();
                hashMap.put(n.a("004hebg"), Integer.valueOf(DH.SyncMtd.getPlatformCode()));
                hashMap.put(n.a("0061ba=dQbbbg-ad"), dHResponse.getDeviceKey());
                hashMap.put(n.a("005Sbdbiba.de"), DH.SyncMtd.getModelForFly());
                hashMap.put(n.a("004,babebgba"), f.a((FlyProduct) null));
                hashMap.put(n.a("011cdg@debibhcf[gEca>hd"), dHResponse.getDetailNetworkTypeForStatic());
                hashMap.put(n.a("015Kba)bgbEceNdg^debibhcfdacaQhd"), Integer.valueOf(dHResponse.getDataNtTypeStrict()));
                arrayList = new ArrayList();
                byte[] rawMD5 = Data.rawMD5(DH.SyncMtd.getManufacturerForFly());
                for (int i2 = 0; i2 < i; i2++) {
                    String[] strArr2 = strArr[i2];
                    try {
                        fromJson = HashonHelper.fromJson(new String(Data.AES128Decode(rawMD5, Base64.decode(strArr2[1], 2)), com.igexin.push.g.s.b).trim());
                        sparseArray.put(i2, strArr2[0]);
                        str = (String) fromJson.get(n.a("004gIca_hd"));
                    } catch (Throwable th) {
                        FlyLog.getInstance().w(th);
                    }
                    if (!TextUtils.equals(str, "ALSAMT")) {
                        if (!TextUtils.equals(str, "LCMT")) {
                            if (!TextUtils.equals(str, "O_LCMT")) {
                                if (!TextUtils.equals(str, "WIMT")) {
                                    if (!TextUtils.equals(str, "WLMT")) {
                                        if (TextUtils.equals(str, "BSIOMT")) {
                                        }
                                        arrayList.add(fromJson);
                                    }
                                }
                            }
                        }
                    }
                    cn.fly.commons.b.a().a(str, fromJson);
                    arrayList.add(fromJson);
                }
            } catch (Throwable th2) {
                FlyLog.getInstance().w(th2);
            }
            if (arrayList.isEmpty()) {
                return new SparseArray<>();
            }
            hashMap.put(n.a("005ObaIbgbQdg"), arrayList);
            hashMap.put(n.a("005gSbicfNdc"), af.a().b());
            HashMap<String, String> hashMap2 = new HashMap<>();
            hashMap2.put(n.a("0130cidgTd;bhficcba_dcg1bgMgYca"), ad.e());
            hashMap2.put(n.a("004)bdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ap());
            NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
            networkTimeOut.readTimout = 30000;
            networkTimeOut.connectionTimeout = 30000;
            if (!"200".equals(String.valueOf(HashonHelper.fromJson((String) new NetCommunicator(1024, "ceeef5035212dfe7c6a0acdc0ef35ce5b118aab916477037d7381f85c6b6176fcf57b1d1c3296af0bb1c483fe5e1eb0ce9eb2953b44e494ca60777a1b033cc07", "191737288d17e660c4b61440d5d14228a0bf9854499f9d68d8274db55d6d954489371ecf314f26bec236e58fac7fffa9b27bcf923e1229c4080d49f7758739e5bd6014383ed2a75ce1be9b0ab22f283c5c5e11216c5658ba444212b6270d629f2d615b8dfdec8545fb7d4f935b0cc10b6948ab4fc1cb1dd496a8f94b51e888dd", networkTimeOut).requestWithoutEncode(false, hashMap2, hashMap, j.a().a("gclg") + "/v6/gcl", false)).get(n.a("0067dgBgbg+bedg"))))) {
                sparseArray.clear();
            }
            return sparseArray;
        }
    }

    private d() {
        try {
            Context context = FlySDK.getContext();
            String str = n.f1279a;
            File dataCacheFile = ResHelper.getDataCacheFile(context, str, true);
            if (dataCacheFile.exists() && dataCacheFile.length() > 209715200) {
                dataCacheFile.delete();
                dataCacheFile = ResHelper.getDataCacheFile(FlySDK.getContext(), str, true);
            }
            b = SQLiteHelper.getDatabase(dataCacheFile.getAbsolutePath(), n.a("008_dj:bgbUdi*dbh") + BundleUtil.UNDERLINE_TAG + 1);
            b.addField(n.a("004g2bgbdVd"), n.a("004gd%cgHg"), true);
            b.addField(n.a("004Jba-bgb"), n.a("004gd1cg(g"), true);
            b b2 = b.b();
            if (b2 != null) {
                cn.fly.commons.a.l.a().a(0L, 180, b2);
            }
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
        }
    }

    private static File b(Object... objArr) throws Throwable {
        int i;
        InputStream inputStream;
        File file;
        FileOutputStream fileOutputStream;
        i a2;
        String str = (String) objArr[0];
        String str2 = (String) objArr[1];
        String str3 = (String) objArr[4];
        String str4 = (String) objArr[5];
        InputStream inputStream2 = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        try {
            File file2 = new File(FlySDK.getContext().getFilesDir(), n.a("003_dg aa"));
            byte[] bArr = (byte[]) objArr[2];
            try {
                i = Integer.parseInt(String.valueOf(objArr[3]));
            } catch (Throwable unused) {
                i = 0;
            }
            if (bArr == null || i <= 0 || bArr.length < i || !str.equals(Data.MD5(bArr, 0, i))) {
                File file3 = new File(file2, n.a("008a5biBc4cdbjdg)aa"));
                if (file3.exists() && str.equals(Data.MD5(file3))) {
                    inputStream = new FileInputStream(file3);
                } else {
                    i.a().a(20);
                    file3.delete();
                    inputStream = null;
                }
            } else {
                inputStream = new ByteArrayInputStream(bArr, 0, i);
            }
            if (inputStream != null) {
                try {
                    file = new File(file2, String.valueOf(System.currentTimeMillis()));
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    File file4 = new File(file, file.getName() + n.a("004PbjebbgWh"));
                    try {
                        fileOutputStream = new FileOutputStream(file4);
                        try {
                            Data.AES128Decode(str2, inputStream, fileOutputStream);
                            C1257r.a(inputStream, fileOutputStream);
                            try {
                                if (k.a().b()) {
                                    i.a().a(14);
                                    cn.fly.commons.a.c.a(str, file4, str3, str4);
                                } else {
                                    i.a().a(19);
                                }
                                try {
                                    ResHelper.deleteFileAndFolder(file);
                                } catch (Throwable th) {
                                    th = th;
                                    a2 = i.a();
                                    a2.a(4, th);
                                    C1257r.a(inputStream2);
                                    return file;
                                }
                            } catch (Throwable th2) {
                                try {
                                    i.a().a(6, th2);
                                    try {
                                        ResHelper.deleteFileAndFolder(file);
                                    } catch (Throwable th3) {
                                        th = th3;
                                        a2 = i.a();
                                        a2.a(4, th);
                                        C1257r.a(inputStream2);
                                        return file;
                                    }
                                } finally {
                                }
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            C1257r.a(inputStream, fileOutputStream);
                            throw th;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        fileOutputStream = null;
                    }
                } catch (Throwable th6) {
                    th = th6;
                    inputStream2 = inputStream;
                    C1257r.a(inputStream2);
                    throw th;
                }
            } else {
                file = null;
                inputStream2 = inputStream;
            }
            C1257r.a(inputStream2);
            return file;
        } catch (Throwable th7) {
            th = th7;
            C1257r.a(inputStream2);
            throw th;
        }
    }

    public static synchronized d a() {
        d dVar;
        synchronized (d.class) {
            try {
                if (f1242a == null) {
                    f1242a = new d();
                }
                dVar = f1242a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dVar;
    }

    public void a(long j, HashMap<String, Object> hashMap) {
        boolean b2 = c.b();
        FlyLog.getInstance().d("DH PD: " + hashMap.get(n.a("004g,caPhd")) + ", to: " + b2, new Object[0]);
        if (b2) {
            ac.b.execute(a.b(j, hashMap));
        }
    }

    public static void a(Object... objArr) {
        try {
            try {
                i.a().a(13);
                ResHelper.deleteFileAndFolder(b(objArr));
            } catch (Throwable th) {
                i.a().a(4, th);
            }
        } catch (Throwable th2) {
            try {
                i.a().a(5, th2);
                ResHelper.deleteFileAndFolder(null);
            } catch (Throwable th3) {
                try {
                    ResHelper.deleteFileAndFolder(null);
                } catch (Throwable th4) {
                    i.a().a(4, th4);
                }
                throw th3;
            }
        }
    }

    public static void a(final ArrayList<HashMap<String, Object>> arrayList, final cn.fly.tools.utils.d<Void> dVar) throws Throwable {
        if (arrayList != null && !arrayList.isEmpty()) {
            DH.requester(FlySDK.getContext()).getDeviceKey().getMIUIVersionForFly().getAdvertisingID().request(new DH.DHResponder() { // from class: cn.fly.commons.d.1
                /* JADX WARN: Finally extract failed */
                @Override // cn.fly.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    try {
                        File file = new File(FlySDK.getContext().getFilesDir(), n.a("0035dgddCe"));
                        if (!file.exists()) {
                            file.mkdirs();
                        }
                        final ArrayList arrayList2 = new ArrayList();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            HashMap hashMap = (HashMap) it.next();
                            try {
                                Boolean bool = (Boolean) hashMap.get(n.a("002bXdg"));
                                boolean booleanValue = bool != null ? bool.booleanValue() : false;
                                String str = (String) hashMap.get(n.a("002^cd%e"));
                                String str2 = (String) hashMap.get("m");
                                String str3 = (String) hashMap.get("args");
                                Object obj = hashMap.get(n.a("002Ebgba"));
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                                    String a2 = f.a((FlyProduct) null);
                                    HashMap hashMap2 = new HashMap();
                                    hashMap2.put(n.a("004Kbabebgba"), a2);
                                    hashMap2.put(n.a("005g?bicfQdc"), af.a().b());
                                    hashMap2.put(n.a("004Vbdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ao());
                                    hashMap2.put(n.a("0102dgbacfei3dNbhdgbgbiYc"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                                    hashMap2.put(n.a("006bhh%cfUd>ca"), q.a());
                                    hashMap2.put(n.a("009bhhRcj)da^bhXdg"), FlySDK.getAppSecret());
                                    hashMap2.put(n.a("006BbabibdKbWbg7c"), FlySDK.getDmn().getDomain());
                                    hashMap2.put(n.a("010Gcdbibh9ad5di.ggh7dg"), Boolean.valueOf(FlySDK.checkForceHttps()));
                                    hashMap2.put(n.a("009 cdbibh^ad5cc,h-bbff"), Boolean.valueOf(FlySDK.checkV6()));
                                    Long l = (Long) c.a(n.a("004dadQcg"), 5L);
                                    l.longValue();
                                    hashMap2.put(n.a("004dadQcg"), l);
                                    hashMap2.put(n.a("002aKba"), (String) c.a(n.a("002a9ba"), n.a("006Pfcfcfdfdfdfd")));
                                    hashMap2.put("usridt", ad.g());
                                    hashMap2.put(n.a("002:bgba"), obj);
                                    if (!TextUtils.isEmpty(str3)) {
                                        hashMap2.put("args", HashonHelper.fromJson(str3));
                                    }
                                    hashMap2.put(n.a("008Rba!d=bbbg adTccba"), dHResponse.getDeviceKey());
                                    hashMap2.put("imei", null);
                                    hashMap2.put("imsi", null);
                                    hashMap2.put("sno", null);
                                    hashMap2.put("ssno", null);
                                    hashMap2.put("miui", dHResponse.getMIUIVersionForFly());
                                    hashMap2.put(n.a("005Ebdbiba$de"), DH.SyncMtd.getModelForFly());
                                    hashMap2.put(n.a("007DcdCbag[bibhca"), DH.SyncMtd.getManufacturerForFly());
                                    hashMap2.put(n.a("005(ddbhBbcMba"), DH.SyncMtd.getBrandForFly());
                                    hashMap2.put(n.a("005bCbadgbgba"), dHResponse.getAdvertisingID());
                                    hashMap2.put(n.a("006bhhZbb d[bh"), DH.SyncMtd.getAppVersionName());
                                    hashMap2.put("appVerCode", Integer.valueOf(DH.SyncMtd.getAppVersion()));
                                    hashMap2.put(n.a("011hba5cf=bEch3d]ce5bLbd:d"), DH.SyncMtd.getPackageName());
                                    hashMap2.put(n.a("005!dddgdgbgba"), null);
                                    hashMap2.put("osint", Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
                                    hashMap2.put("osname", DH.SyncMtd.getOSVersionNameForFly());
                                    hashMap2.put("mdpName", MDP.class.getName());
                                    String fromHashMap = HashonHelper.fromHashMap(hashMap2);
                                    String checkHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
                                    if (!TextUtils.isEmpty(str2)) {
                                        File file2 = new File(file, str2);
                                        if (booleanValue) {
                                            arrayList2.add(file2.getAbsolutePath());
                                        }
                                        d.b(String.valueOf(obj), file2, booleanValue, checkHttpRequestUrl, str2, fromHashMap);
                                    }
                                }
                            } catch (Throwable th) {
                                h.a().a(2, 50, th, ResHelper.forceCast(hashMap.get(n.a("002;bgba")), -1) + "");
                            }
                        }
                        FileUtils.deleteFilesInDirWithFilter(file, new FileFilter() { // from class: cn.fly.commons.d.1.1
                            @Override // java.io.FileFilter
                            public boolean accept(File file3) {
                                return !arrayList2.contains(file3.getAbsolutePath());
                            }
                        });
                    } catch (Throwable th2) {
                        try {
                            h.a().a(2, -1, th2, "-1");
                            FlyLog.getInstance().d(th2);
                        } finally {
                            dVar.a(null);
                        }
                    }
                }
            });
        } else {
            dVar.a(null);
        }
    }

    public static String a(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iArr.length; i++) {
            if (iArr[i] < aa.f().length()) {
                sb.append((char) (r2.charAt(iArr[i]) - 2));
            }
        }
        return sb.toString();
    }

    public static void a(HashMap<String, String> hashMap) {
        FileFilter fileFilter;
        try {
            File file = new File(FlySDK.getContext().getFilesDir(), "sblf");
            if (!file.exists()) {
                file.mkdirs();
            }
            String str = hashMap.get(n.a("0024cd^e"));
            String str2 = hashMap.get("m");
            if (TextUtils.isEmpty(str2) || TextUtils.isEmpty(str)) {
                return;
            }
            final ArrayList arrayList = new ArrayList();
            File file2 = new File(file, str2);
            arrayList.add(file2.getAbsolutePath());
            if (file2.exists() && str2.equals(Data.MD5(file2))) {
                return;
            }
            String checkHttpRequestUrl = NetCommunicator.checkHttpRequestUrl(str);
            FileOutputStream fileOutputStream = null;
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
                try {
                    NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                    networkTimeOut.readTimout = 60000;
                    networkTimeOut.connectionTimeout = com.xiaomi.onetrack.g.b.b;
                    new NetworkHelper().download(checkHttpRequestUrl, fileOutputStream2, networkTimeOut);
                    C1257r.a(fileOutputStream2);
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    try {
                        h.a().a(6, -1, th, "-10");
                        C1257r.a(fileOutputStream);
                        if (file2.length() <= 0 || !TextUtils.equals(str2, Data.MD5(file2))) {
                            return;
                        }
                        fileFilter = new FileFilter() { // from class: cn.fly.commons.d.3
                            @Override // java.io.FileFilter
                            public boolean accept(File file3) {
                                return !arrayList.contains(file3.getAbsolutePath());
                            }
                        };
                        FileUtils.deleteFilesInDirWithFilter(file, fileFilter);
                    } catch (Throwable th2) {
                        C1257r.a(fileOutputStream);
                        if (file2.length() > 0 && TextUtils.equals(str2, Data.MD5(file2))) {
                            FileUtils.deleteFilesInDirWithFilter(file, new FileFilter() { // from class: cn.fly.commons.d.3
                                @Override // java.io.FileFilter
                                public boolean accept(File file3) {
                                    return !arrayList.contains(file3.getAbsolutePath());
                                }
                            });
                        }
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
            if (file2.length() <= 0 || !TextUtils.equals(str2, Data.MD5(file2))) {
                return;
            }
            fileFilter = new FileFilter() { // from class: cn.fly.commons.d.3
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    return !arrayList.contains(file3.getAbsolutePath());
                }
            };
            FileUtils.deleteFilesInDirWithFilter(file, fileFilter);
        } catch (Throwable th4) {
            h.a().a(5, -1, th4, "-10");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(final String str, final File file, final boolean z, final String str2, final String str3, final String str4) {
        new Thread(new Runnable() { // from class: cn.fly.commons.d.2
            @Override // java.lang.Runnable
            public void run() {
                FileOutputStream fileOutputStream;
                int i = 13;
                try {
                    ByteArrayOutputStream byteArrayOutputStream = null;
                    if (z) {
                        try {
                            if (file.exists() && str3.equals(Data.MD5(file))) {
                                if (d.b(str, 5, file.getAbsolutePath(), null, str4)) {
                                    return;
                                }
                                file.delete();
                                return;
                            }
                            if (file.exists()) {
                                file.delete();
                            }
                            try {
                                try {
                                    fileOutputStream = new FileOutputStream(file);
                                    try {
                                        NetworkHelper.NetworkTimeOut networkTimeOut = new NetworkHelper.NetworkTimeOut();
                                        networkTimeOut.readTimout = 60000;
                                        networkTimeOut.connectionTimeout = com.xiaomi.onetrack.g.b.b;
                                        new NetworkHelper().download(str2, fileOutputStream, networkTimeOut);
                                        C1257r.a(fileOutputStream);
                                        if (file.length() <= 0 || !TextUtils.equals(str3, Data.MD5(file))) {
                                            if (file.exists()) {
                                                file.delete();
                                            }
                                        } else {
                                            if (d.b(str, 7, file.getAbsolutePath(), null, str4)) {
                                                return;
                                            }
                                            file.delete();
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        C1257r.a(fileOutputStream);
                                        if (file.length() <= 0 || !TextUtils.equals(str3, Data.MD5(file))) {
                                            if (file.exists()) {
                                                file.delete();
                                            }
                                        } else if (!d.b(str, 7, file.getAbsolutePath(), null, str4)) {
                                            file.delete();
                                        }
                                        throw th;
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    i = 7;
                                    h.a().a(5, i, th, str);
                                    FlyLog.getInstance().d(th);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                fileOutputStream = null;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            i = 5;
                        }
                    } else {
                        if (file.exists()) {
                            file.delete();
                        }
                        try {
                            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                            try {
                                NetworkHelper.NetworkTimeOut networkTimeOut2 = new NetworkHelper.NetworkTimeOut();
                                networkTimeOut2.readTimout = 60000;
                                networkTimeOut2.connectionTimeout = com.xiaomi.onetrack.g.b.b;
                                new NetworkHelper().download(str2, byteArrayOutputStream2, networkTimeOut2);
                                C1257r.a(byteArrayOutputStream2);
                                byte[] byteArray = byteArrayOutputStream2.toByteArray();
                                if (byteArray.length <= 0 || !TextUtils.equals(str3, Data.MD5(byteArray))) {
                                    return;
                                }
                                d.b(str, 9, null, byteArray, str4);
                            } catch (Throwable th5) {
                                th = th5;
                                byteArrayOutputStream = byteArrayOutputStream2;
                                C1257r.a(byteArrayOutputStream);
                                throw th;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean b(String str, int i, String str2, byte[] bArr, String str3) {
        try {
            Method method = null;
            boolean z = false;
            for (Method method2 : cn.fly.tools.c.a.class.getMethods()) {
                Annotation[] annotations = method2.getAnnotations();
                if (annotations != null) {
                    int length = annotations.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            break;
                        }
                        Annotation annotation = annotations[i2];
                        if (annotation != null && annotation.annotationType() == cn.fly.tools.c.b.class) {
                            z = true;
                            method = method2;
                            break;
                        }
                        i2++;
                    }
                    if (z) {
                        break;
                    }
                }
            }
            if (bArr != null) {
                cn.fly.commons.cc.a.a(FlySDK.getContext(), bArr, str3, method);
            } else {
                cn.fly.commons.cc.a.a(FlySDK.getContext(), str2, str3, method);
            }
            return true;
        } catch (Throwable th) {
            try {
                h.a().a(6, i, th, str);
                FlyLog.getInstance().d(th);
            } catch (Throwable unused) {
            }
            return false;
        }
    }

    public static void b() {
        File[] listFiles;
        try {
            File file = new File(FlySDK.getContext().getFilesDir(), "sblf");
            File file2 = null;
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FileFilter() { // from class: cn.fly.commons.d.4
                @Override // java.io.FileFilter
                public boolean accept(File file3) {
                    return file3.isFile();
                }
            })) != null && listFiles.length > 0) {
                long j = 0;
                for (File file3 : listFiles) {
                    long lastModified = file3.lastModified();
                    if (lastModified > j) {
                        file2 = file3;
                        j = lastModified;
                    }
                }
            }
            if (file2 != null) {
                if (file2.getName().equals(Data.MD5(file2))) {
                    final String absolutePath = file2.getAbsolutePath();
                    DH.requester(FlySDK.getContext()).getDeviceKey().getMIUIVersionForFly().getAdvertisingID().request(new DH.DHResponder() { // from class: cn.fly.commons.d.5
                        @Override // cn.fly.tools.utils.DH.DHResponder
                        public void onResponse(DH.DHResponse dHResponse) {
                            try {
                                boolean z = false;
                                Method method = null;
                                for (Method method2 : cn.fly.tools.c.a.class.getMethods()) {
                                    Annotation[] annotations = method2.getAnnotations();
                                    if (annotations != null) {
                                        int length = annotations.length;
                                        int i = 0;
                                        while (true) {
                                            if (i >= length) {
                                                break;
                                            }
                                            Annotation annotation = annotations[i];
                                            if (annotation != null && annotation.annotationType() == cn.fly.tools.c.b.class) {
                                                z = true;
                                                method = method2;
                                                break;
                                            }
                                            i++;
                                        }
                                        if (z) {
                                            break;
                                        }
                                    }
                                }
                                String a2 = f.a((FlyProduct) null);
                                HashMap hashMap = new HashMap();
                                hashMap.put(n.a("004,babebgba"), a2);
                                hashMap.put(n.a("005g(bicfYdc"), af.a().b());
                                hashMap.put(n.a("004_bdbibgba"), cn.fly.tools.b.c.a(FlySDK.getContext()).d().ao());
                                hashMap.put(n.a("0100dgbacfeiSdIbhdgbgbiVc"), Integer.valueOf(FlySDK.SDK_VERSION_CODE));
                                hashMap.put(n.a("006bhh(cfUd)ca"), q.a());
                                hashMap.put(n.a("009bhhXcjHda4bhVdg"), FlySDK.getAppSecret());
                                hashMap.put(n.a("006*babibd.bIbg:c"), FlySDK.getDmn().getDomain());
                                hashMap.put(n.a("010+cdbibh<adGdi5ggh8dg"), Boolean.valueOf(FlySDK.checkForceHttps()));
                                hashMap.put(n.a("009)cdbibhIadCcc?h+bbff"), Boolean.valueOf(FlySDK.checkV6()));
                                Long l = (Long) c.a(n.a("004dadAcg"), 5L);
                                l.longValue();
                                hashMap.put(n.a("004dadWcg"), l);
                                hashMap.put(n.a("002aFba"), (String) c.a(n.a("002a6ba"), n.a("0065fcfcfdfdfdfd")));
                                hashMap.put("usridt", ad.g());
                                hashMap.put(n.a("002>bgba"), "-10");
                                hashMap.put(n.a("008Gba@d5bbbg@ad7ccba"), dHResponse.getDeviceKey());
                                hashMap.put("imei", null);
                                hashMap.put("imsi", null);
                                hashMap.put("sno", null);
                                hashMap.put("ssno", null);
                                hashMap.put("miui", dHResponse.getMIUIVersionForFly());
                                hashMap.put(n.a("005Hbdbiba7de"), DH.SyncMtd.getModelForFly());
                                hashMap.put(n.a("007)cdUbag;bibhca"), DH.SyncMtd.getManufacturerForFly());
                                hashMap.put(n.a("005[ddbh4bc.ba"), DH.SyncMtd.getBrandForFly());
                                hashMap.put(n.a("005bDbadgbgba"), dHResponse.getAdvertisingID());
                                hashMap.put(n.a("006bhh%bb^d=bh"), DH.SyncMtd.getAppVersionName());
                                hashMap.put("appVerCode", Integer.valueOf(DH.SyncMtd.getAppVersion()));
                                hashMap.put(n.a("011hbaOcf(b!chHdYce0b'bd;d"), DH.SyncMtd.getPackageName());
                                hashMap.put(n.a("0052dddgdgbgba"), null);
                                hashMap.put("osint", Integer.valueOf(DH.SyncMtd.getOSVersionIntForFly()));
                                hashMap.put("osname", DH.SyncMtd.getOSVersionNameForFly());
                                hashMap.put("mdpName", MDP.class.getName());
                                cn.fly.commons.cc.a.a(FlySDK.getContext(), absolutePath, HashonHelper.fromHashMap(hashMap), method);
                            } catch (Throwable th) {
                                try {
                                    h.a().a(6, -1, th, "-10");
                                    FlyLog.getInstance().d(th);
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    });
                } else {
                    file2.delete();
                }
            }
        } catch (Throwable th) {
            h.a().a(6, -1, th, "-10");
        }
    }
}
