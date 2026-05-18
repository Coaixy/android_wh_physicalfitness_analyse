package cn.fly.commons;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import android.security.NetworkSecurityPolicy;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import cn.fly.FlySDK;
import cn.fly.tools.FlyLog;
import cn.fly.tools.utils.DH;
import cn.fly.tools.utils.Data;
import cn.fly.tools.utils.ReflectHelper;
import cn.fly.tools.utils.UIHandler;
import com.alibaba.idst.nui.FileUtil;
import com.tianmu.http.constant.HttpConstant;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: cn.fly.commons.r, reason: case insensitive filesystem */
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class C1257r {

    /* renamed from: a, reason: collision with root package name */
    private static volatile String f1284a;
    private static final byte[] b = new byte[0];

    /* renamed from: cn.fly.commons.r$4, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass4 {

        /* renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f1287a;

        static {
            int[] iArr = new int[InternationalDomain.values().length];
            f1287a = iArr;
            try {
                iArr[InternationalDomain.JP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1287a[InternationalDomain.US.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static Context a() {
        try {
            Object b2 = b();
            if (b2 != null) {
                return (Context) ReflectHelper.invokeInstanceMethod(b2, x.b("014^diEehHecFiif9chHbch'chcjFd"), new Object[0]);
            }
            return null;
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    public static Object b() {
        final ReflectHelper.a<Void, Object> aVar = new ReflectHelper.a<Void, Object>() { // from class: cn.fly.commons.r.1
            @Override // cn.fly.tools.utils.ReflectHelper.a
            public Object a(Void r4) {
                return ReflectHelper.invokeStaticMethodNoThrow(ReflectHelper.importClassNoThrow(x.b("026cd cbcicjchcbck$cii2ckecWbhJchccchPh2dbebZg9ci:ec)cb"), null), x.b("021bCcfciciMedh0ecGbh%chccchLhLdbebWg8ciBecRcb"), null, new Object[0]);
            }
        };
        Object a2 = aVar.a(null);
        if (a2 != null) {
            return a2;
        }
        final Object obj = new Object();
        final Object[] objArr = new Object[1];
        synchronized (obj) {
            UIHandler.sendEmptyMessage(0, new Handler.Callback() { // from class: cn.fly.commons.r.2
                @Override // android.os.Handler.Callback
                public boolean handleMessage(Message message) {
                    Object obj2;
                    synchronized (obj) {
                        try {
                            objArr[0] = aVar.a(null);
                            obj2 = obj;
                        } catch (Throwable th) {
                            try {
                                FlyLog.getInstance().w(th);
                                obj2 = obj;
                            } catch (Throwable th2) {
                                obj.notify();
                                throw th2;
                            }
                        }
                        obj2.notify();
                    }
                    return false;
                }
            });
            try {
                obj.wait();
            } catch (Throwable th) {
                FlyLog.getInstance().w(th);
            }
        }
        return objArr[0];
    }

    public static Object c(String str) throws Throwable {
        return ReflectHelper.invokeInstanceMethod(ReflectHelper.invokeStaticMethod(ReflectHelper.importClass(x.b("017[gf+c4cc0c*ck7fcd<dickficf=dh(chceYe")), x.b("010<diZehHficf@dhLchce e"), new Object[0]), x.b("004eLdhZeb"), new Object[]{str}, new Class[]{String.class});
    }

    public static Object d(String str) {
        try {
            return FlySDK.getContext().getSystemService(str);
        } catch (Throwable th) {
            FlyLog.getInstance().w(th);
            return null;
        }
    }

    public static boolean e() {
        if (DH.SyncMtd.getOSVersionInt() >= 36) {
            return true;
        }
        try {
            String systemProperties = DH.SyncMtd.getSystemProperties("ro.build.version.release_or_codename");
            if (TextUtils.equals("Baklava", systemProperties)) {
                return true;
            }
            return Integer.parseInt(systemProperties) >= 16;
        } catch (Throwable unused) {
            return true;
        }
    }

    public static String d() {
        if (TextUtils.isEmpty(f1284a)) {
            synchronized (b) {
                try {
                    if (TextUtils.isEmpty(f1284a)) {
                        f1284a = new cn.fly.tools.utils.c(FlySDK.getContext()).a();
                    }
                } finally {
                }
            }
        }
        return f1284a;
    }

    public static void a(Closeable... closeableArr) {
        for (Closeable closeable : closeableArr) {
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
        }
    }

    public static byte[] c() throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        DataOutputStream dataOutputStream;
        Throwable th;
        try {
            SecureRandom secureRandom = new SecureRandom();
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                dataOutputStream = new DataOutputStream(byteArrayOutputStream);
                try {
                    dataOutputStream.writeLong(secureRandom.nextLong());
                    dataOutputStream.writeLong(secureRandom.nextLong());
                    dataOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    a(dataOutputStream, byteArrayOutputStream);
                    return byteArray;
                } catch (Throwable th2) {
                    th = th2;
                    a(dataOutputStream, byteArrayOutputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                dataOutputStream = null;
                th = th;
                a(dataOutputStream, byteArrayOutputStream);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            byteArrayOutputStream = null;
            dataOutputStream = null;
        }
    }

    public static void a(final cn.fly.tools.utils.d<ArrayList<HashMap<String, Object>>> dVar) {
        DH.requester(FlySDK.getContext()).getMwlfo().getMbcdi().request(new DH.DHResponder() { // from class: cn.fly.commons.r.3
            @Override // cn.fly.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                ArrayList arrayList = new ArrayList();
                try {
                    ArrayList<HashMap<String, Object>> mwlfo = dHResponse.getMwlfo();
                    if (mwlfo != null && !mwlfo.isEmpty()) {
                        ArrayList<String> h = c.h();
                        if (h != null && !h.isEmpty()) {
                            String mbcdi = dHResponse.getMbcdi();
                            Iterator<HashMap<String, Object>> it = mwlfo.iterator();
                            while (it.hasNext()) {
                                HashMap<String, Object> next = it.next();
                                Object obj = next.get(x.b("005Eeidkdkddek"));
                                if (obj != null && String.valueOf(obj).equals(mbcdi)) {
                                    next.put(x.b("010KcgcgcgWb'cfcidccj?dd"), Boolean.TRUE);
                                    mbcdi = null;
                                }
                                HashMap hashMap = new HashMap();
                                Iterator<String> it2 = h.iterator();
                                while (it2.hasNext()) {
                                    String next2 = it2.next();
                                    Object obj2 = next.get(next2);
                                    if (obj2 != null) {
                                        hashMap.put(next2, obj2);
                                    }
                                }
                                if (!hashMap.isEmpty()) {
                                    arrayList.add(hashMap);
                                }
                            }
                        }
                        cn.fly.tools.utils.d.this.a(null);
                        return;
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().w(th);
                }
                cn.fly.tools.utils.d dVar2 = cn.fly.tools.utils.d.this;
                if (arrayList.isEmpty()) {
                    arrayList = null;
                }
                dVar2.a(arrayList);
            }
        });
    }

    public static String a(String str) {
        return a(str, false);
    }

    public static String a(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = "";
        if (str.startsWith(x.b("007ghhijkk"))) {
            str = str.replace(x.b("007ghhijkk"), "");
        }
        if (str.startsWith(HttpConstant.HTTPS)) {
            str = str.replace(HttpConstant.HTTPS, "");
        }
        if (FlySDK.checkV6()) {
            str2 = x.b("002Mccgg");
        } else {
            int i = AnonymousClass4.f1287a[FlySDK.getDmn().ordinal()];
            if (i == 1) {
                str2 = "jp";
            } else if (i == 2) {
                str2 = x.b("002*cfeh");
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return b(x.b("007ghhijkk") + str, z);
        }
        if (str.startsWith(str2 + FileUtil.FILE_EXTENSION_SEPARATOR)) {
            return b(x.b("007ghhijkk") + str, z);
        }
        return b(x.b("007ghhijkk") + str2 + "-" + str, z);
    }

    public static String b(String str) {
        return b(str, false);
    }

    public static String b(String str, boolean z) {
        Uri parse;
        String scheme;
        String str2;
        try {
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        boolean checkFH = FlySDK.checkFH(z);
        if (!checkFH) {
            if (DH.SyncMtd.getOSVersionIntForFly() >= 23 && !NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted()) {
            }
            return str;
        }
        str = str.trim();
        if (str.startsWith(x.b("007ghhijkk")) && (parse = Uri.parse(str.trim())) != null && (scheme = parse.getScheme()) != null && scheme.equals(x.b("004ghhi"))) {
            String host = parse.getHost();
            String path = parse.getPath();
            String query = parse.getQuery();
            String str3 = "";
            if (host != null) {
                int port = parse.getPort();
                StringBuilder sb = new StringBuilder();
                sb.append(host);
                if (port > 0 && port != 80) {
                    str2 = ":" + port;
                    sb.append(str2);
                    host = sb.toString();
                    if (!checkFH && DH.SyncMtd.getOSVersionIntForFly() >= 24 && ((Boolean) ReflectHelper.invokeInstanceMethod(NetworkSecurityPolicy.getInstance(), x.b("027<chehdc)fec+ciVheIdhHhIebci;c[dedechFb-fkFeDcicech=hheHcb"), host)).booleanValue()) {
                        return str;
                    }
                }
                str2 = "";
                sb.append(str2);
                host = sb.toString();
                if (!checkFH) {
                    return str;
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(HttpConstant.HTTPS);
            sb2.append(host);
            if (path == null) {
                path = "";
            }
            sb2.append(path);
            if (query != null) {
                str3 = "?" + query;
            }
            sb2.append(str3);
            return sb2.toString();
        }
        return str;
    }

    public static void a(File file) throws Throwable {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isFile()) {
            b(file);
            return;
        }
        String[] list = file.list();
        if (list != null && list.length != 0) {
            for (String str : list) {
                File file2 = new File(file, str);
                if (file2.isDirectory()) {
                    a(file2);
                } else {
                    b(file2);
                }
            }
            b(file);
            return;
        }
        b(file);
    }

    public static void b(View view) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).toggleSoftInputFromWindow(view.getWindowToken(), 2, 0);
    }

    private static void b(File file) {
        ReflectHelper.invokeInstanceMethod(file, x.b("006]cb=efehe"), null, null, null);
    }

    public static void a(View view) {
        Object systemServiceSafe = DH.SyncMtd.getSystemServiceSafe("input_method");
        if (systemServiceSafe == null) {
            return;
        }
        ((InputMethodManager) systemServiceSafe).hideSoftInputFromWindow(view.getWindowToken(), 0);
    }

    public static Intent a(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (DH.SyncMtd.getOSVersionIntForFly() < 33) {
            return (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), x.b("0169ciFe2dichehRhe[cifiUebeQchccOeZci"), new Object[]{broadcastReceiver, intentFilter}, new Class[]{BroadcastReceiver.class, IntentFilter.class}, null);
        }
        return (Intent) ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), x.b("016Zci7eBdicheh3he!cifiCebeAchcc0e ci"), new Object[]{broadcastReceiver, intentFilter, 4}, new Class[]{BroadcastReceiver.class, IntentFilter.class, Integer.TYPE}, null);
    }

    public static void a(BroadcastReceiver broadcastReceiver) {
        ReflectHelper.invokeInstanceMethod(FlySDK.getContext(), x.b("018EcfUd]ciLeTdicheh:heXcifi(ebe)chcc6eRci"), new Object[]{broadcastReceiver}, new Class[]{BroadcastReceiver.class}, null);
    }

    public static boolean a(long j, long j2) {
        if (j <= 0 || j2 <= 0) {
            return false;
        }
        try {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
            return simpleDateFormat.format(new Date(j)).equals(simpleDateFormat.format(new Date(j2)));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    public static Object a(File file, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Throwable th) {
                th = th;
                byteArrayOutputStream = null;
            }
        } catch (Throwable th2) {
            th = th2;
            byteArrayOutputStream = null;
            fileInputStream = null;
        }
        try {
            byte[] bArr2 = new byte[1024];
            while (true) {
                int read = fileInputStream.read(bArr2);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr2, 0, read);
                } else {
                    Object a2 = a(bArr, byteArrayOutputStream.toByteArray());
                    a(byteArrayOutputStream, fileInputStream);
                    return a2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            try {
                FlyLog.getInstance().d(th);
                a(byteArrayOutputStream, fileInputStream);
                return null;
            } catch (Throwable th4) {
                a(byteArrayOutputStream, fileInputStream);
                throw th4;
            }
        }
    }

    public static Object a(byte[] bArr, byte[] bArr2) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        if (bArr2 == null || bArr2.length == 0) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(Data.paddingDecode(bArr, bArr2));
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object readObject = objectInputStream.readObject();
                    a(objectInputStream, byteArrayInputStream);
                    return readObject;
                } catch (Throwable th2) {
                    th = th2;
                    a(objectInputStream, byteArrayInputStream);
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                objectInputStream = null;
            }
        } catch (Throwable th4) {
            byteArrayInputStream = null;
            th = th4;
            objectInputStream = null;
        }
    }

    public static byte[] a(byte[] bArr, Object obj) throws Throwable {
        ByteArrayOutputStream byteArrayOutputStream;
        if (obj != null) {
            ObjectOutputStream objectOutputStream = null;
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ObjectOutputStream objectOutputStream2 = new ObjectOutputStream(byteArrayOutputStream);
                    try {
                        objectOutputStream2.writeObject(obj);
                        byte[] AES128Encode = Data.AES128Encode(bArr, byteArrayOutputStream.toByteArray());
                        a(objectOutputStream2, byteArrayOutputStream);
                        return AES128Encode;
                    } catch (Throwable th) {
                        th = th;
                        objectOutputStream = objectOutputStream2;
                        a(objectOutputStream, byteArrayOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                byteArrayOutputStream = null;
            }
        } else {
            return new byte[0];
        }
    }

    public static void a(File file, byte[] bArr, Object obj) {
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        BufferedOutputStream bufferedOutputStream2 = null;
        try {
            byte[] a2 = a(bArr, obj);
            if (a2.length > 0) {
                fileOutputStream = new FileOutputStream(file);
                try {
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    bufferedOutputStream.write(a2);
                    bufferedOutputStream.flush();
                    bufferedOutputStream2 = bufferedOutputStream;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedOutputStream2 = bufferedOutputStream;
                    try {
                        FlyLog.getInstance().d(th);
                        a(bufferedOutputStream2, fileOutputStream);
                        return;
                    } catch (Throwable th3) {
                        a(bufferedOutputStream2, fileOutputStream);
                        throw th3;
                    }
                }
            } else {
                fileOutputStream = null;
            }
            a(bufferedOutputStream2, fileOutputStream);
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static String a(String str, int i) {
        int parseInt;
        int i2 = 0;
        int i3 = 3;
        if (str.startsWith("00")) {
            parseInt = Integer.parseInt(str.substring(2, 3));
        } else if (str.startsWith("0")) {
            parseInt = Integer.parseInt(str.substring(1, 3));
        } else {
            parseInt = Integer.parseInt(str.substring(0, 3));
        }
        char[] charArray = str.toCharArray();
        int[] iArr = new int[parseInt];
        boolean z = true;
        while (i3 < charArray.length) {
            char c = charArray[i3];
            if (c < 'a') {
                z = !z;
            } else {
                if (z) {
                    iArr[i2] = c - i;
                } else {
                    int i4 = (c - i) * 10;
                    iArr[i2] = i4;
                    i3++;
                    iArr[i2] = i4 + (charArray[i3] - i);
                }
                int i5 = iArr[i2];
                i2++;
            }
            i3++;
        }
        return d.a(iArr);
    }
}
