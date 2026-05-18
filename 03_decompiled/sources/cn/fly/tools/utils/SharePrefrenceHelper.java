package cn.fly.tools.utils;

import android.content.Context;
import android.os.Build;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.Base64;
import cn.fly.commons.C1257r;
import cn.fly.commons.m;
import cn.fly.tools.FlyLog;
import cn.fly.tools.log.NLog;
import cn.fly.tools.proguard.PublicMemberKeeper;
import cn.fly.tools.utils.FlyPersistence;
import com.huawei.hms.framework.common.BundleUtil;
import com.igexin.push.g.s;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.ObjectInputStream;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.regex.Pattern;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class SharePrefrenceHelper implements PublicMemberKeeper {
    public static final String SP_CACHE_FOLDER = m.a("005-ieffffgn,l");

    /* renamed from: a, reason: collision with root package name */
    private Context f1533a;
    private volatile FlyPersistence b;

    public SharePrefrenceHelper(Context context) {
        if (context != null) {
            this.f1533a = context.getApplicationContext();
        }
    }

    private int b(h hVar) {
        int b;
        int i = 0;
        try {
            b = hVar.b("key_o_verin", 0);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (b != 0) {
            return b;
        }
        i = a();
        hVar.a("key_o_verin", i);
        return i;
    }

    private String c(h hVar) {
        String b;
        String str = "";
        try {
            b = hVar.b("key_o_cdnm", "");
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
        if (!b.equals("")) {
            return b;
        }
        str = b();
        hVar.a("key_o_cdnm", str);
        return str;
    }

    public static boolean isMbSpFileExist(Context context, String str, int i) {
        return a.a(context, str + BundleUtil.UNDERLINE_TAG + i);
    }

    public static boolean isMpfFileExist(Context context, String str, int i) {
        return FlyPersistence.a(context, str + BundleUtil.UNDERLINE_TAG + i);
    }

    public void clear() {
        if (this.b != null) {
            try {
                this.b.a();
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    public Object get(String str) {
        return get(str, null);
    }

    @Deprecated
    public HashMap<String, Object> getAll() {
        if (this.b != null) {
            try {
                return this.b.b();
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return new HashMap<>();
    }

    public boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public boolean getBooleanThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getBooleanThrowable(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public double getDoubleThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getDoubleThrowable(str, 0.0d);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public int getIntThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getIntThrowable(str, 0);
    }

    public long getLong(String str) {
        return getLong(str, 0L);
    }

    public long getLongThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getLongThrowable(str, 0L);
    }

    @Deprecated
    public Object getObj(String str, Object obj) {
        return get(str, obj);
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls) {
        return (T) getParcel(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls) {
        return (T[]) getParcelArray(str, cls, null);
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T[]) getParcelArrayThrowable(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls) {
        return getParcelList(str, cls, null);
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return getParcelListThrowable(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls) {
        return getParcelMap(str, cls, null);
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return getParcelMapThrowable(str, cls, null);
    }

    public <T extends Parcelable> T getParcelThrowable(String str, Class<T> cls) throws FlyPersistence.NoValidDataException {
        return (T) getParcelThrowable(str, cls, null);
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public String getStringThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getStringThrowable(str, "");
    }

    public Object getThrowable(String str) throws FlyPersistence.NoValidDataException {
        return getThrowable(str, null);
    }

    public void open(String str) {
        open(str, 0);
    }

    public void put(String str, Object obj) {
        put(str, obj, 0L);
    }

    @Deprecated
    public void putAll(HashMap<String, Object> hashMap) {
        if (hashMap == null || hashMap.isEmpty()) {
            return;
        }
        for (Map.Entry<String, Object> entry : hashMap.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    public void putBoolean(String str, Boolean bool) {
        putBoolean(str, bool, 0L);
    }

    public void putDouble(String str, Double d) {
        putDouble(str, d, 0L);
    }

    public void putInt(String str, Integer num) {
        putInt(str, num, 0L);
    }

    public void putLong(String str, Long l) {
        putLong(str, l, 0L);
    }

    @Deprecated
    public void putObj(String str, Object obj) {
        if (obj == null && this.b != null) {
            remove(str);
        } else if (this.b != null) {
            put(str, obj);
        }
    }

    public void putParcel(String str, Parcelable parcelable) {
        putParcel(str, parcelable, 0L);
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr) {
        putParcelArray(str, tArr, 0L);
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list) {
        putParcelList(str, list, 0L);
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map) {
        putParcelMap(str, map, 0L);
    }

    public void putString(String str, String str2) {
        putString(str, str2, 0L);
    }

    public void remove(String str) {
        if (this.b != null) {
            try {
                this.b.a(str);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    public Object get(String str, Object obj) {
        try {
            return getThrowable(str, obj);
        } catch (FlyPersistence.NoValidDataException unused) {
            return obj;
        }
    }

    public boolean getBoolean(String str, boolean z) {
        try {
            return getBooleanThrowable(str, z);
        } catch (FlyPersistence.NoValidDataException unused) {
            return z;
        }
    }

    public boolean getBooleanThrowable(String str, boolean z) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                Object a2 = this.b.a((FlyPersistence.e<Object>) new FlyPersistence.e(str));
                return a2 != null ? a2 instanceof Boolean ? ((Boolean) a2).booleanValue() : ((Number) a2).byteValue() == 1 : z;
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return z;
    }

    public double getDouble(String str, double d) {
        try {
            return getDoubleThrowable(str, d);
        } catch (FlyPersistence.NoValidDataException unused) {
            return d;
        }
    }

    public double getDoubleThrowable(String str, double d) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                Double d2 = (Double) this.b.a(new FlyPersistence.e(str));
                return d2 == null ? d : d2.doubleValue();
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return d;
    }

    public int getInt(String str, int i) {
        try {
            return getIntThrowable(str, i);
        } catch (FlyPersistence.NoValidDataException unused) {
            return i;
        }
    }

    public int getIntThrowable(String str, int i) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                Integer num = (Integer) this.b.a(new FlyPersistence.e(str));
                return num == null ? i : num.intValue();
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return i;
    }

    public long getLong(String str, long j) {
        try {
            return getLongThrowable(str, j);
        } catch (FlyPersistence.NoValidDataException unused) {
            return j;
        }
    }

    public long getLongThrowable(String str, long j) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                Long l = (Long) this.b.a(new FlyPersistence.e(str));
                return l == null ? j : l.longValue();
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return j;
    }

    public <T extends Parcelable> T getParcel(String str, Class<T> cls, T t) {
        try {
            return (T) getParcelThrowable(str, cls, t);
        } catch (FlyPersistence.NoValidDataException unused) {
            return t;
        }
    }

    public <T extends Parcelable> T[] getParcelArray(String str, Class<T> cls, T[] tArr) {
        try {
            return (T[]) getParcelArrayThrowable(str, cls, tArr);
        } catch (FlyPersistence.NoValidDataException unused) {
            return tArr;
        }
    }

    public <T extends Parcelable> T[] getParcelArrayThrowable(String str, final Class<T> cls, final T[] tArr) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                T[] tArr2 = (T[]) ((Parcelable[]) this.b.a((FlyPersistence.e) new FlyPersistence.e<T[]>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.8
                    /* JADX WARN: Incorrect return type in method signature: (Ljava/lang/Object;)[TT; */
                    @Override // cn.fly.tools.utils.FlyPersistence.e
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Parcelable[] a(Object obj) {
                        if (obj == null) {
                            return tArr;
                        }
                        HashMap[] hashMapArr = (HashMap[]) obj;
                        Parcelable[] parcelableArr = (Parcelable[]) Array.newInstance((Class<?>) cls, hashMapArr.length);
                        for (int i = 0; i < parcelableArr.length; i++) {
                            parcelableArr[i] = FlyPersistence.b.a((HashMap<Byte, Object>) hashMapArr[i]).a((FlyPersistence.b) null);
                        }
                        return parcelableArr;
                    }
                }));
                return tArr2 != null ? tArr2 : tArr;
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return tArr;
    }

    public <T extends Parcelable> List<T> getParcelList(String str, Class<T> cls, List<T> list) {
        try {
            return getParcelListThrowable(str, cls, list);
        } catch (FlyPersistence.NoValidDataException unused) {
            return list;
        }
    }

    public <T extends Parcelable> List<T> getParcelListThrowable(String str, Class<T> cls, final List<T> list) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                List<T> list2 = (List) this.b.a((FlyPersistence.e) new FlyPersistence.e<List<T>>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.6
                    @Override // cn.fly.tools.utils.FlyPersistence.e
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public List<T> a(Object obj) {
                        if (obj == null) {
                            return list;
                        }
                        List list3 = (List) obj;
                        ArrayList arrayList = list3 instanceof ArrayList ? new ArrayList() : list3 instanceof LinkedList ? new LinkedList() : new ArrayList();
                        Iterator it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(FlyPersistence.b.a((HashMap<Byte, Object>) it.next()).a((FlyPersistence.b) null));
                        }
                        return arrayList;
                    }
                });
                return list2 != null ? list2 : list;
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return list;
    }

    public <T extends Parcelable> Map<String, T> getParcelMap(String str, Class<T> cls, Map<String, T> map) {
        try {
            return getParcelMapThrowable(str, cls, map);
        } catch (FlyPersistence.NoValidDataException unused) {
            return map;
        }
    }

    public <T extends Parcelable> Map<String, T> getParcelMapThrowable(String str, Class<T> cls, final Map<String, T> map) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                Map<String, T> map2 = (Map) this.b.a((FlyPersistence.e) new FlyPersistence.e<Map<String, T>>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.4
                    @Override // cn.fly.tools.utils.FlyPersistence.e
                    /* renamed from: b, reason: merged with bridge method [inline-methods] */
                    public Map<String, T> a(Object obj) {
                        if (obj == null) {
                            return map;
                        }
                        Map map3 = (Map) obj;
                        HashMap hashMap = map3 instanceof HashMap ? new HashMap() : map3 instanceof Hashtable ? new Hashtable() : map3 instanceof TreeMap ? new TreeMap() : new HashMap();
                        for (Map.Entry entry : map3.entrySet()) {
                            hashMap.put(entry.getKey(), FlyPersistence.b.a((HashMap<Byte, Object>) entry.getValue()).a((FlyPersistence.b) null));
                        }
                        return (Map<String, T>) hashMap;
                    }
                });
                return map2 != null ? map2 : map;
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return map;
    }

    public <T> T getParcelThrowable(String str, Class<T> cls, final T t) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                T t2 = (T) this.b.a(new FlyPersistence.e<T>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.2
                    @Override // cn.fly.tools.utils.FlyPersistence.e
                    public T a(Object obj) {
                        return obj != null ? (T) FlyPersistence.b.a((HashMap<Byte, Object>) obj).a((FlyPersistence.b) t) : (T) t;
                    }
                });
                return t2 != null ? t2 : t;
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return t;
    }

    public String getString(String str, String str2) {
        try {
            return getStringThrowable(str, str2);
        } catch (FlyPersistence.NoValidDataException unused) {
            return str2;
        }
    }

    public String getStringThrowable(String str, String str2) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                String str3 = (String) this.b.a(new FlyPersistence.e(str));
                return TextUtils.isEmpty(str3) ? str2 : str3;
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
        return str2;
    }

    public Object getThrowable(String str, final Object obj) throws FlyPersistence.NoValidDataException {
        if (this.b != null) {
            try {
                Object a2 = this.b.a(new FlyPersistence.e<Object>(str) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.9
                    @Override // cn.fly.tools.utils.FlyPersistence.e
                    public Object a(Object obj2) {
                        if (obj2 == null) {
                            return obj;
                        }
                        if (!(obj2 instanceof String) || !SharePrefrenceHelper.this.b((String) obj2)) {
                            return obj2;
                        }
                        try {
                            return SharePrefrenceHelper.this.a(Base64.decode((String) obj2, 2));
                        } catch (Throwable th) {
                            FlyLog.getInstance().d("Expected exc: " + th.getMessage(), new Object[0]);
                            return obj2;
                        }
                    }
                });
                if (a2 == null) {
                    return obj;
                }
                if (!(a2 instanceof String) || !b((String) a2)) {
                    return a2;
                }
                try {
                    return a(Base64.decode((String) a2, 2));
                } catch (Throwable th) {
                    FlyLog.getInstance().d("Expected exc: " + th.getMessage(), new Object[0]);
                    return a2;
                }
            } catch (FlyPersistence.NoValidDataException e) {
                throw e;
            } catch (Throwable th2) {
                FlyLog.getInstance().d(th2);
            }
        }
        return obj;
    }

    public void open(String str, int i) {
        open(str, i, null);
    }

    public void put(String str, Object obj, long j) {
        if (this.b != null) {
            try {
                this.b.a(new FlyPersistence.j(str, obj, j));
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    public void putBoolean(String str, Boolean bool, long j) {
        if (this.b == null || bool == null) {
            return;
        }
        try {
            this.b.a(new FlyPersistence.j(str, Byte.valueOf(bool.booleanValue() ? (byte) 1 : (byte) 0), j));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void putDouble(String str, Double d, long j) {
        if (this.b == null || d == null) {
            return;
        }
        try {
            this.b.a(new FlyPersistence.j(str, d, j));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void putInt(String str, Integer num, long j) {
        if (this.b == null || num == null) {
            return;
        }
        try {
            this.b.a(new FlyPersistence.j(str, num, j));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void putLong(String str, Long l, long j) {
        if (this.b == null || l == null) {
            return;
        }
        try {
            this.b.a(new FlyPersistence.j(str, l, j));
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void putParcel(String str, Parcelable parcelable, long j) {
        if (this.b != null) {
            try {
                this.b.a(new FlyPersistence.j(str, parcelable, j) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.1
                    @Override // cn.fly.tools.utils.FlyPersistence.j
                    public Object c() {
                        Object b = b();
                        if (b != null) {
                            return new FlyPersistence.b((Parcelable) b).b();
                        }
                        return null;
                    }
                });
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    public <T extends Parcelable> void putParcelArray(String str, T[] tArr, long j) {
        if (this.b == null || tArr == null || tArr.length <= 0) {
            return;
        }
        try {
            this.b.a(new FlyPersistence.j(str, tArr, j) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.7
                @Override // cn.fly.tools.utils.FlyPersistence.j
                public Object c() {
                    Object b = b();
                    if (b == null) {
                        return null;
                    }
                    Parcelable[] parcelableArr = (Parcelable[]) b;
                    int length = parcelableArr.length;
                    HashMap[] hashMapArr = new HashMap[length];
                    for (int i = 0; i < length; i++) {
                        hashMapArr[i] = new FlyPersistence.b(parcelableArr[i]).b();
                    }
                    return hashMapArr;
                }
            });
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public <T extends Parcelable> void putParcelList(String str, List<T> list, long j) {
        if (this.b == null || list == null || list.isEmpty()) {
            return;
        }
        this.b.a(new FlyPersistence.j(str, list, j) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.5
            @Override // cn.fly.tools.utils.FlyPersistence.j
            public Object c() {
                Object b = b();
                if (b == null) {
                    return null;
                }
                List arrayList = b instanceof ArrayList ? new ArrayList() : b instanceof LinkedList ? new LinkedList() : new ArrayList();
                Iterator it = ((List) b).iterator();
                while (it.hasNext()) {
                    arrayList.add(new FlyPersistence.b((Parcelable) it.next()).b());
                }
                return arrayList;
            }
        });
    }

    public <T extends Parcelable> void putParcelMap(String str, Map<String, T> map, long j) {
        if (this.b == null || map == null || map.isEmpty()) {
            return;
        }
        try {
            this.b.a(new FlyPersistence.j(str, map, j) { // from class: cn.fly.tools.utils.SharePrefrenceHelper.3
                @Override // cn.fly.tools.utils.FlyPersistence.j
                public Object c() {
                    Object b = b();
                    if (b == null) {
                        return null;
                    }
                    Map hashMap = b instanceof HashMap ? new HashMap() : b instanceof Hashtable ? new Hashtable() : b instanceof TreeMap ? new TreeMap() : new HashMap();
                    for (Map.Entry entry : ((Map) b).entrySet()) {
                        hashMap.put(entry.getKey(), new FlyPersistence.b((Parcelable) entry.getValue()).b());
                    }
                    return hashMap;
                }
            });
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
        }
    }

    public void putString(String str, String str2, long j) {
        if (this.b != null) {
            try {
                this.b.a(new FlyPersistence.j(str, str2, j));
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
            }
        }
    }

    public static final class a {
        private static File c;

        /* renamed from: a, reason: collision with root package name */
        private File f1543a;
        private HashMap<String, Object> b = new HashMap<>();

        public a(Context context, String str) {
            if (context != null) {
                try {
                    File file = new File(a(context), str);
                    this.f1543a = file;
                    if (!file.getParentFile().exists()) {
                        this.f1543a.getParentFile().mkdirs();
                    }
                    if (!this.f1543a.exists()) {
                        this.f1543a.createNewFile();
                    }
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                    return;
                }
            }
            b();
        }

        private static synchronized File a(Context context) {
            File file;
            synchronized (a.class) {
                try {
                    if (c == null) {
                        c = new File(context.getFilesDir(), SharePrefrenceHelper.SP_CACHE_FOLDER);
                    }
                    file = c;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return file;
        }

        private void b() {
            InputStreamReader inputStreamReader;
            BufferedReader bufferedReader;
            Throwable th;
            FileInputStream fileInputStream;
            synchronized (this.b) {
                File file = this.f1543a;
                if (file != null && file.exists()) {
                    try {
                        fileInputStream = new FileInputStream(this.f1543a);
                        try {
                            inputStreamReader = new InputStreamReader(fileInputStream, s.b);
                            try {
                                bufferedReader = new BufferedReader(inputStreamReader);
                                try {
                                    StringBuilder sb = new StringBuilder();
                                    for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                                        if (sb.length() > 0) {
                                            sb.append("\n");
                                        }
                                        sb.append(readLine);
                                    }
                                    this.b = HashonHelper.fromJson(sb.toString());
                                    C1257r.a(bufferedReader, inputStreamReader, fileInputStream);
                                } catch (Throwable th2) {
                                    th = th2;
                                    try {
                                        FlyLog.getInstance().w(th);
                                        C1257r.a(bufferedReader, inputStreamReader, fileInputStream);
                                    } catch (Throwable th3) {
                                        C1257r.a(bufferedReader, inputStreamReader, fileInputStream);
                                        throw th3;
                                    }
                                }
                            } catch (Throwable th4) {
                                bufferedReader = null;
                                th = th4;
                            }
                        } catch (Throwable th5) {
                            bufferedReader = null;
                            th = th5;
                            inputStreamReader = null;
                        }
                    } catch (Throwable th6) {
                        inputStreamReader = null;
                        bufferedReader = null;
                        th = th6;
                        fileInputStream = null;
                    }
                }
            }
        }

        public static synchronized boolean a(Context context, String str) {
            synchronized (a.class) {
                return new File(a(context), str).exists();
            }
        }

        public HashMap<String, Object> a() {
            HashMap<String, Object> hashMap;
            synchronized (this.b) {
                hashMap = new HashMap<>();
                hashMap.putAll(this.b);
            }
            return hashMap;
        }
    }

    public void a(String str, int i) {
        String str2 = str + BundleUtil.UNDERLINE_TAG + i;
        FlyLog.getInstance().d("[CKCMP] mpf ck os, f: " + str2, new Object[0]);
        h hVar = new h(this.f1533a, "ovsp_" + str2);
        if (a(hVar) && FlyPersistence.b(this.f1533a, str2)) {
            hVar.b();
        }
    }

    public void open(String str, int i, String str2) {
        String str3 = str + BundleUtil.UNDERLINE_TAG + i;
        this.b = new FlyPersistence(this.f1533a, str3, str2);
        a(str3);
    }

    private String b() {
        return cn.fly.tools.b.e.a(this.f1533a).a("ro.build.version.release_or_codename");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean b(String str) {
        try {
            return Pattern.matches("^([A-Za-z0-9+/]{4})*([A-Za-z0-9+/]{4}|[A-Za-z0-9+/]{3}=|[A-Za-z0-9+/]{2}==)$", str);
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    private boolean a(h hVar) {
        try {
            String c = c(hVar);
            String b = b();
            int b2 = b(hVar);
            int a2 = a();
            FlyLog.getInstance().d("[CKCMP] mpf ck os, c_cn: " + c + ", r_cn: " + b + ", c_ov: " + b2 + ", r_ov: " + a2, new Object[0]);
            return (c.equals(b) && b2 == a2) ? false : true;
        } catch (Throwable th) {
            FlyLog.getInstance().d(th);
            return false;
        }
    }

    private int a() {
        return Build.VERSION.SDK_INT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Object a(byte[] bArr) throws Throwable {
        ByteArrayInputStream byteArrayInputStream;
        Throwable th;
        ObjectInputStream objectInputStream;
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        try {
            byteArrayInputStream = new ByteArrayInputStream(bArr);
            try {
                objectInputStream = new ObjectInputStream(byteArrayInputStream);
                try {
                    Object readObject = objectInputStream.readObject();
                    C1257r.a(objectInputStream, byteArrayInputStream);
                    return readObject;
                } catch (Throwable th2) {
                    th = th2;
                    C1257r.a(objectInputStream, byteArrayInputStream);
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

    private void a(String str) {
        HashMap<String, Object> hashMap;
        if (getBoolean("k_m_sp_cpt_dn") || !a.a(this.f1533a, str)) {
            return;
        }
        FlyLog.getInstance().d("[MPF][" + str + "]Compat acquire", new Object[0]);
        a aVar = new a(this.f1533a, str);
        if (this.b != null) {
            hashMap = aVar.a();
            if (hashMap != null && !hashMap.isEmpty()) {
                putAll(hashMap);
            }
            putBoolean("k_m_sp_cpt_dn", Boolean.TRUE);
        } else {
            hashMap = null;
        }
        NLog flyLog = FlyLog.getInstance();
        StringBuilder sb = new StringBuilder();
        sb.append("[MPF][");
        sb.append(str);
        sb.append("]Compat done, mv: ");
        sb.append(hashMap != null ? Integer.valueOf(hashMap.size()) : null);
        flyLog.d(sb.toString(), new Object[0]);
    }
}
