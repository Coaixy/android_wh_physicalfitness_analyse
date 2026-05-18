package cn.fly.tools.utils;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.text.TextUtils;
import cn.fly.FlySDK;
import cn.fly.commons.C1257r;
import cn.fly.commons.c;
import cn.fly.commons.m;
import cn.fly.commons.u;
import cn.fly.commons.v;
import cn.fly.tools.FlyLog;
import cn.fly.tools.proguard.EverythingKeeper;
import cn.fly.tools.utils.DH;
import com.alibaba.idst.nui.FileUtil;
import com.amap.api.col.p0003nsl.nt;
import com.google.android.exoplayer2.ExoPlayer;
import com.igexin.push.g.s;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes.dex */
public class FlyPersistence {
    private static final int h = Process.myPid();
    private static volatile HashSet<String> i = new HashSet<>();

    /* renamed from: a, reason: collision with root package name */
    private final i f1499a;
    private final ScheduledExecutorService b;
    private final Map<String, j> c = new HashMap();
    private final ReentrantReadWriteLock d;
    private final ReentrantReadWriteLock.WriteLock e;
    private final ReentrantReadWriteLock.ReadLock f;
    private final f g;

    public static final class KVEntry<T> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -1538971823189206429L;
        private String key;
        private T value;

        public KVEntry(String str, T t) {
            this.key = str;
            this.value = t;
        }

        public String getKey() {
            return this.key;
        }

        public T getValue() {
            return this.value;
        }

        public void setKey(String str) {
            this.key = str;
        }

        public void setValue(T t) {
            this.value = t;
        }
    }

    public static class NoValidDataException extends Exception {
        public NoValidDataException() {
            this(m.a("019HgifmkhffSfi@fkfekhfe7fkf khghfmfi1gYfe"));
        }

        public NoValidDataException(String str) {
            super(str);
        }
    }

    public static final class SerializableParcel<T extends Parcelable> implements EverythingKeeper, Serializable {
        private static final long serialVersionUID = -2769878423373647357L;
        private Class<T> clazz;
        private byte[] data;

        public SerializableParcel(Parcelable parcelable) {
            this.clazz = (Class<T>) parcelable.getClass();
            this.data = parcelable2Byte(parcelable);
        }

        private T byte2Parcelable(byte[] bArr, Class<T> cls, T t) {
            if (bArr != null && bArr.length != 0) {
                try {
                    Parcel obtain = Parcel.obtain();
                    obtain.unmarshall(bArr, 0, bArr.length);
                    obtain.setDataPosition(0);
                    return (T) ((Parcelable.Creator) cls.getDeclaredField(m.a("007Dgfilikhfheijil")).get(null)).createFromParcel(obtain);
                } catch (Throwable th) {
                    FlyLog.getInstance().d(th);
                }
            }
            return t;
        }

        private byte[] parcelable2Byte(Parcelable parcelable) {
            if (parcelable == null) {
                return new byte[0];
            }
            Parcel obtain = Parcel.obtain();
            parcelable.writeToParcel(obtain, 0);
            return obtain.marshall();
        }

        private void setClazz(Class cls) {
            this.clazz = cls;
        }

        private void setData(byte[] bArr) {
            this.data = bArr;
        }

        public Class getClazz() {
            return this.clazz;
        }

        public byte[] getData() {
            return this.data;
        }

        public T getParcel(T t) {
            return byte2Parcelable(this.data, this.clazz, t);
        }
    }

    public static final class a<T> {

        /* renamed from: a, reason: collision with root package name */
        private String f1501a;
        private T b;

        public a(String str, T t) {
            this.f1501a = str;
            this.b = t;
        }

        public HashMap<Byte, Object> b() {
            HashMap<Byte, Object> hashMap = new HashMap<>();
            hashMap.put((byte) 0, this.f1501a);
            hashMap.put((byte) 1, this.b);
            return hashMap;
        }

        public T a() {
            return this.b;
        }

        public static <T> a<T> a(HashMap<Byte, Object> hashMap) {
            if (hashMap != null) {
                return new a<>((String) hashMap.get((byte) 0), hashMap.get((byte) 1));
            }
            return null;
        }
    }

    public static final class b<T extends Parcelable> {

        /* renamed from: a, reason: collision with root package name */
        private Class<T> f1502a;
        private byte[] b;

        public b(Parcelable parcelable) {
            this.f1502a = (Class<T>) parcelable.getClass();
            this.b = b(parcelable);
        }

        public Class a() {
            return this.f1502a;
        }

        public HashMap<Byte, Object> b() {
            HashMap<Byte, Object> hashMap = new HashMap<>();
            hashMap.put((byte) 0, this.f1502a);
            hashMap.put((byte) 1, this.b);
            return hashMap;
        }

        public T a(T t) {
            return a(this.b, this.f1502a, t);
        }

        public static <T extends Parcelable> b<T> a(HashMap<Byte, Object> hashMap) {
            if (hashMap != null) {
                return new b<>((Class) hashMap.get((byte) 0), (byte[]) hashMap.get((byte) 1));
            }
            return null;
        }

        public b(Class<T> cls, byte[] bArr) {
            this.f1502a = cls;
            this.b = bArr;
        }

        private byte[] b(Parcelable parcelable) {
            if (parcelable == null) {
                return new byte[0];
            }
            Parcel obtain = Parcel.obtain();
            try {
                parcelable.writeToParcel(obtain, 0);
                return obtain.marshall();
            } finally {
                obtain.recycle();
            }
        }

        private T a(byte[] bArr, Class<T> cls, T t) {
            if (bArr == null || bArr.length == 0) {
                return t;
            }
            Parcel obtain = Parcel.obtain();
            try {
                obtain.unmarshall(bArr, 0, bArr.length);
                obtain.setDataPosition(0);
                Field declaredField = cls.getDeclaredField(m.a("007_gfilikhfheijil"));
                declaredField.setAccessible(true);
                return cls.cast(((Parcelable.Creator) declaredField.get(null)).createFromParcel(obtain));
            } catch (Throwable th) {
                try {
                    FlyLog.getInstance().d("Failed to convert bytes to Parcelable", th);
                    return t;
                } finally {
                    obtain.recycle();
                }
            }
        }
    }

    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        private long f1503a;
        private Object b;
        private long c;

        private c(long j, Object obj, long j2) {
            this.f1503a = j;
            this.b = obj;
            this.c = j2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a() {
            long j = this.f1503a;
            return j != 0 && j <= System.currentTimeMillis();
        }
    }

    public class d implements Runnable {
        private int b;

        private d() {
            this.b = 0;
        }

        /* JADX WARN: Removed duplicated region for block: B:27:0x00a7 A[Catch: all -> 0x00da, TRY_LEAVE, TryCatch #10 {all -> 0x00da, blocks: (B:25:0x0097, B:27:0x00a7, B:34:0x00d0, B:37:0x00dc, B:38:0x00e5, B:29:0x00b0, B:30:0x00b4, B:32:0x00ba), top: B:24:0x0097, outer: #5, inners: #11 }] */
        /* JADX WARN: Removed duplicated region for block: B:49:0x010d A[Catch: all -> 0x0119, TRY_LEAVE, TryCatch #9 {all -> 0x0119, blocks: (B:47:0x0103, B:49:0x010d), top: B:46:0x0103, outer: #5 }] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 403
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.utils.FlyPersistence.d.run():void");
        }
    }

    public static class e<T> {

        /* renamed from: a, reason: collision with root package name */
        private String f1505a;

        public e(String str) {
            this.f1505a = str;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public T a(Object obj) {
            return obj;
        }

        public String a() {
            return this.f1505a;
        }
    }

    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        private byte[] f1506a;
        private final boolean b;

        private static Object b(byte[] bArr) throws Throwable {
            ByteArrayInputStream byteArrayInputStream;
            Throwable th;
            ObjectInputStream objectInputStream;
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

        private f(String str) {
            if (TextUtils.isEmpty(str)) {
                this.b = false;
                return;
            }
            this.b = true;
            try {
                this.f1506a = str.getBytes(s.b);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Object a(byte[] bArr, Object obj) {
            try {
                return a(bArr);
            } catch (Throwable th) {
                FlyLog.getInstance().d(th);
                return obj;
            }
        }

        private Object a(byte[] bArr) throws Throwable {
            if (bArr == null || bArr.length == 0) {
                return null;
            }
            if (this.b) {
                if (bArr.length % 16 == 0) {
                    try {
                        return b(Data.paddingDecode(this.f1506a, bArr));
                    } catch (Throwable unused) {
                        FlyPersistence.d("decode fail ", "ENCIPER");
                        return b(bArr);
                    }
                }
                return b(bArr);
            }
            return b(bArr);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] a(Object obj) throws Throwable {
            ByteArrayOutputStream byteArrayOutputStream;
            ObjectOutputStream objectOutputStream;
            if (obj != null) {
                ObjectOutputStream objectOutputStream2 = null;
                try {
                    byteArrayOutputStream = new ByteArrayOutputStream();
                    try {
                        objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                    } catch (Throwable th) {
                        th = th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    byteArrayOutputStream = null;
                }
                try {
                    objectOutputStream.writeObject(obj);
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    if (!this.b) {
                        C1257r.a(objectOutputStream, byteArrayOutputStream);
                        return byteArray;
                    }
                    byte[] AES128Encode = Data.AES128Encode(this.f1506a, byteArray);
                    C1257r.a(objectOutputStream, byteArrayOutputStream);
                    return AES128Encode;
                } catch (Throwable th3) {
                    th = th3;
                    objectOutputStream2 = objectOutputStream;
                    C1257r.a(objectOutputStream2, byteArrayOutputStream);
                    throw th;
                }
            }
            return new byte[0];
        }
    }

    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        private final byte[] f1507a;

        public g(byte[] bArr) {
            this.f1507a = bArr;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || g.class != obj.getClass()) {
                return false;
            }
            return Arrays.equals(this.f1507a, ((g) obj).f1507a);
        }

        public int hashCode() {
            return Arrays.hashCode(this.f1507a);
        }
    }

    public static final class h {

        /* renamed from: a, reason: collision with root package name */
        private final int f1508a;
        private volatile LinkedHashMap<g, c> b;
        private volatile AtomicLong c;
        private long d;
        private long e;
        private final AtomicLong f;
        private double g;
        private double h;

        private h(int i, long j, long j2, double d, double d2) {
            this.f = new AtomicLong(0L);
            this.f1508a = i;
            this.c = new AtomicLong(j2);
            this.e = j;
            this.d = j2;
            this.g = d;
            this.h = d2;
            this.b = new LinkedHashMap<g, c>(i, 0.75f, true) { // from class: cn.fly.tools.utils.FlyPersistence.h.1
                @Override // java.util.LinkedHashMap
                public boolean removeEldestEntry(Map.Entry<g, c> entry) {
                    boolean z = size() > h.this.f1508a;
                    if (z) {
                        h.this.f.addAndGet(-entry.getValue().c);
                    }
                    return z;
                }
            };
        }

        private void c() {
            while (this.f.get() > this.c.get() && !this.b.isEmpty()) {
                try {
                    Iterator<Map.Entry<g, c>> it = this.b.entrySet().iterator();
                    if (it.hasNext()) {
                        Map.Entry<g, c> next = it.next();
                        if (next != null && next.getValue() != null) {
                            this.f.addAndGet(-next.getValue().c);
                        }
                        it.remove();
                    }
                } catch (Throwable th) {
                    FlyPersistence.b(th, "LRU");
                    return;
                }
            }
            FlyPersistence.d("max: " + this.c.get() + " used: " + this.f.get(), "LRU");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(g gVar) {
            c remove = this.b.remove(gVar);
            if (remove != null) {
                this.f.addAndGet(-remove.c);
            }
        }

        private boolean b(long j, long j2, double d, double d2) {
            if (j <= 0) {
                j = this.d;
            }
            if (j2 <= 0) {
                j2 = this.e;
            }
            if (j2 < j) {
                j = this.d;
                j2 = this.e;
            }
            if (d <= 0.0d || d >= 1.0d) {
                d = this.g;
            }
            if (d2 <= 0.0d || d2 >= 1.0d) {
                d2 = this.h;
            }
            if (d < d2) {
                d = this.g;
                d2 = this.h;
            }
            return (this.d == j && this.e == j2 && this.g == d && this.h == d2) ? false : true;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public c a(g gVar) {
            return this.b.get(gVar);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(g gVar, c cVar) {
            this.f.addAndGet(cVar.c);
            c put = this.b.put(gVar, cVar);
            if (put != null) {
                this.f.addAndGet(-put.c);
            }
            c();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a() {
            this.b.clear();
            this.f.set(0L);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j, long j2, double d, double d2) {
            if (b(j, j2, d, d2)) {
                this.d = j;
                this.e = j2;
                this.g = d;
                this.h = d2;
                b();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b() {
            try {
                DH.requester(FlySDK.getContext()).getRuntimeMemory(true).request(new DH.DHResponder() { // from class: cn.fly.tools.utils.FlyPersistence.h.2
                    @Override // cn.fly.tools.utils.DH.DHResponder
                    public void onResponse(DH.DHResponse dHResponse) throws Throwable {
                        try {
                            long j = h.this.c.get();
                            HashMap<String, Long> runtimeMemory = dHResponse.getRuntimeMemory();
                            long longValue = runtimeMemory.get(m.a("005kJfm kfi")).longValue();
                            long longValue2 = runtimeMemory.get(m.a("003]fhBfHgk")).longValue();
                            long longValue3 = runtimeMemory.get(m.a("004!ghfl.hh")).longValue();
                            if (longValue2 > 0 && longValue > 0 && longValue3 > 0) {
                                double d = (longValue - longValue3) / longValue2;
                                if (d > h.this.g && h.this.c.get() != h.this.d) {
                                    j = h.this.d;
                                    FlyPersistence.c("lim max to " + h.this.d, "LRU");
                                } else if (d < h.this.h && h.this.c.get() != h.this.e) {
                                    j = h.this.e;
                                    FlyPersistence.d("add max to " + h.this.e, "LRU");
                                }
                                if (j != h.this.c.get()) {
                                    h.this.a(j);
                                }
                            }
                        } catch (Throwable th) {
                            FlyPersistence.b(th, "LRU");
                        }
                    }
                });
            } catch (Throwable th) {
                FlyPersistence.b(th, "LRU");
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(long j) {
            this.c.set(j);
            if (this.f.get() > j) {
                c();
            }
        }
    }

    public static class i {

        /* renamed from: a, reason: collision with root package name */
        private final ReentrantReadWriteLock f1511a;
        private final ReentrantReadWriteLock.WriteLock b;
        private final ReentrantReadWriteLock.ReadLock c;
        private File d;
        private volatile RandomAccessFile e;
        private volatile long f;
        private volatile LinkedList<a> g;
        private volatile HashMap<g, a> h;
        private final Context i;
        private final String j;
        private final File k;
        private final f l;
        private final h m;

        public static class a implements Comparable<a> {

            /* renamed from: a, reason: collision with root package name */
            private int f1519a;
            private byte b;
            private byte[] c;
            private long d;
            private long e;
            private long f;
            private long g;

            public a(int i) {
                this.f1519a = i;
                this.g = (i * 41) + 1024;
            }

            public boolean e() {
                return d() != 0 && d() <= System.currentTimeMillis();
            }

            public void f() {
                this.b = (byte) 1;
                this.c = null;
                this.f = -1L;
                this.d = 0L;
                this.e = 0L;
            }

            public long b() {
                return this.d;
            }

            public long c() {
                return this.e;
            }

            public long d() {
                return this.f;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void b(long j) {
                this.e = j;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void c(long j) {
                this.f = j;
            }

            public long a() {
                return this.g;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(byte b) {
                this.b = b;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(byte[] bArr) {
                this.c = bArr;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void a(long j) {
                this.d = j;
            }

            public void a(byte b, byte[] bArr, long j, long j2) {
                this.b = b;
                this.c = bArr;
                this.e = j;
                this.f = j2;
            }

            @Override // java.lang.Comparable
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public int compareTo(a aVar) {
                return Long.compare(b(), aVar.b());
            }
        }

        public i(Context context, String str, f fVar) {
            ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
            this.f1511a = reentrantReadWriteLock;
            this.b = reentrantReadWriteLock.writeLock();
            this.c = reentrantReadWriteLock.readLock();
            this.i = context;
            this.j = str;
            this.k = v.a(v.h + str);
            this.l = fVar;
            this.m = new h(60, cn.fly.tools.utils.h.a(context).b("key_lru_min", 307200L), cn.fly.tools.utils.h.a(context).b("key_lru_max", 4194304L), cn.fly.tools.utils.h.a(context).b("key_lru_re", 0.7d), cn.fly.tools.utils.h.a(context).b("key_lru_ie", 0.5d));
            n();
            g();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void l() throws Throwable {
            if (new Random().nextInt(10) < 1) {
                h();
            }
            this.f = System.currentTimeMillis();
            this.e.seek(0L);
            this.e.writeLong(this.f);
        }

        private long m() throws Throwable {
            this.e.seek(0L);
            return this.e.readLong();
        }

        private void n() {
            try {
                cn.fly.commons.c.a(new c.b() { // from class: cn.fly.tools.utils.FlyPersistence.i.7
                    @Override // cn.fly.commons.c.b
                    public void a() {
                        i.this.b.lock();
                        try {
                            FlyPersistence.d("ol it", i.this.j);
                            String str = (String) cn.fly.commons.c.a("mpmj", "307200,4194304,0.7,0.5");
                            long j = 307200;
                            long j2 = 4194304;
                            double d = 0.7d;
                            double d2 = 0.5d;
                            if (!TextUtils.isEmpty(str)) {
                                String[] split = str.split(",", 4);
                                if (split.length == 4) {
                                    try {
                                        j = Long.parseLong(split[0].trim());
                                    } catch (Throwable unused) {
                                    }
                                    try {
                                        j2 = Long.parseLong(split[1].trim());
                                    } catch (Throwable unused2) {
                                    }
                                    try {
                                        d = Double.parseDouble(split[2].trim());
                                    } catch (Throwable unused3) {
                                    }
                                    try {
                                        d2 = Double.parseDouble(split[3].trim());
                                    } catch (Throwable unused4) {
                                    }
                                }
                            }
                            i.this.m.a(j, j2, d, d2);
                            if (j > 0 && j2 > 0 && j2 > j) {
                                cn.fly.tools.utils.h.a(i.this.i).a("key_lru_min", j);
                                cn.fly.tools.utils.h.a(i.this.i).a("key_lru_max", j2);
                            }
                            if (d > 0.0d && d < 1.0d && d2 > 0.0d && d2 < 1.0d && d > d2) {
                                cn.fly.tools.utils.h.a(i.this.i).a("key_lru_re", d);
                                cn.fly.tools.utils.h.a(i.this.i).a("key_lru_ie", d2);
                            }
                        } finally {
                            try {
                            } finally {
                            }
                        }
                    }
                }, new boolean[0]);
            } catch (Throwable th) {
                FlyPersistence.b(th, a());
            }
        }

        private long d(long j) throws Throwable {
            try {
                this.e.seek(j + 33);
                return this.e.readLong();
            } catch (Throwable th) {
                FlyPersistence.b(th, a());
                return 0L;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] f(a aVar) throws Throwable {
            this.e.seek(aVar.b());
            byte[] bArr = new byte[(int) aVar.e];
            this.e.readFully(bArr);
            return bArr;
        }

        private void g() {
            this.b.lock();
            try {
                FlyPersistence.i.add(this.j);
                v.a(this.k.getAbsolutePath(), true, 1500L, 50L, new u() { // from class: cn.fly.tools.utils.FlyPersistence.i.1
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        try {
                            if (i.this.i == null) {
                                return false;
                            }
                            i.this.d = new File(FlyPersistence.a(i.this.i), i.this.j);
                            if (!i.this.d.getParentFile().exists()) {
                                i.this.d.getParentFile().mkdirs();
                            }
                            if (i.this.d.exists() && i.this.d.length() < 43008) {
                                FlyPersistence.c("Del dirty, size: " + i.this.d.length() + ", min: 43008", i.this.j);
                                i.this.d.delete();
                            }
                            if (!i.this.d.exists()) {
                                i.this.d.createNewFile();
                                i.this.e = new RandomAccessFile(i.this.d, m.a("002=flhi"));
                                i.this.b(1024);
                                return false;
                            }
                            i.this.e = new RandomAccessFile(i.this.d, m.a("002Wflhi"));
                            i.this.j();
                            FlyPersistence.d("ava sz " + i.this.g.size() + " useds " + i.this.h.size(), i.this.j);
                            return false;
                        } catch (Throwable th) {
                            FlyPersistence.b(th, i.this.j);
                            return false;
                        }
                    }
                });
            } finally {
                this.b.unlock();
            }
        }

        private void h() throws Throwable {
            long c;
            FlyPersistence.d(" [trim] try ", this.j);
            long size = ((this.h.size() + this.g.size()) * 41) + 1024;
            long length = this.e.length();
            double d = 0.0d;
            while (this.h.values().iterator().hasNext()) {
                d += r4.next().c();
            }
            long j = length - size;
            if (d / j <= 0.5d) {
                Iterator<a> it = i().iterator();
                long j2 = size;
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.e()) {
                        e(next);
                    } else {
                        if (next.b() == j2) {
                            c = next.c();
                        } else if (next.b() > j2) {
                            a(next, j2);
                            c = next.c();
                        }
                        j2 += c;
                    }
                }
                this.e.setLength(j2);
                FlyPersistence.d(" [trim] real over  before dataBlockSize " + j + " cur " + (j2 - size), this.j);
            }
        }

        private ArrayList<a> i() {
            ArrayList<a> arrayList = new ArrayList<>(this.h.values());
            Collections.sort(arrayList);
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean j() throws Throwable {
            boolean[] zArr = {false};
            long m = m();
            if (m != this.f) {
                this.b.lock();
                try {
                    this.m.a();
                    this.f = m;
                    this.g = new LinkedList<>();
                    this.h = new HashMap<>();
                    int c = c();
                    for (int i = 0; i < c; i++) {
                        a aVar = new a(i);
                        if (b(aVar) == 1) {
                            this.g.add(aVar);
                        } else {
                            a(aVar);
                            this.h.put(new g(aVar.c), aVar);
                        }
                    }
                    FlyPersistence.d("update lstt " + this.f + " a " + this.g.size() + " u " + this.h.size(), this.j);
                    zArr[0] = true;
                    this.b.unlock();
                } catch (Throwable th) {
                    this.b.unlock();
                    throw th;
                }
            }
            return zArr[0];
        }

        private void k() throws Throwable {
            int c = c();
            int i = c + 1024;
            FlyPersistence.d("[exp] old " + c + " new " + i, this.j);
            long j = (((long) i) * 41) + 1024;
            if (((this.h.size() + this.g.size()) * 41) + 1024 < j) {
                Iterator<a> it = i().iterator();
                while (it.hasNext()) {
                    a next = it.next();
                    if (next.b() >= j) {
                        break;
                    }
                    long b = next.b() + next.c();
                    if (next.e()) {
                        e(next);
                    } else {
                        a(next, this.e.length());
                    }
                    if (b >= j) {
                        break;
                    }
                }
            }
            this.e.seek(j);
            for (int i2 = c - 1; i2 < i; i2++) {
                a aVar = new a(i2);
                this.g.add(aVar);
                a(aVar.g, (byte) 1);
            }
            FlyPersistence.d("[exp] ovr", this.j);
            a(i);
        }

        public List<byte[]> e() {
            this.b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                v.a(this.k.getAbsolutePath(), true, 1500L, 50L, new u() { // from class: cn.fly.tools.utils.FlyPersistence.i.5
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        try {
                            i.this.j();
                            if (i.this.h == null) {
                                return false;
                            }
                            Iterator it = i.this.h.values().iterator();
                            while (it.hasNext()) {
                                arrayList.add(i.this.f((a) it.next()));
                            }
                            return false;
                        } catch (Throwable th) {
                            FlyPersistence.b(th, i.this.a());
                            return false;
                        }
                    }
                });
                return arrayList;
            } finally {
                this.b.unlock();
            }
        }

        private long c(long j) throws Throwable {
            try {
                this.e.seek(j + 25);
                return this.e.readLong();
            } catch (Throwable th) {
                FlyPersistence.b(th, a());
                return -1L;
            }
        }

        public ReentrantReadWriteLock.WriteLock b() {
            return this.b;
        }

        private long b(long j) throws Throwable {
            try {
                this.e.seek(j + 17);
                return this.e.readLong();
            } catch (Throwable th) {
                FlyPersistence.b(th, a());
                return -1L;
            }
        }

        public boolean d() {
            this.b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                v.a(this.k.getAbsolutePath(), true, 1500L, 50L, new u() { // from class: cn.fly.tools.utils.FlyPersistence.i.3
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        try {
                            for (a aVar : i.this.h.values()) {
                                i.this.e.seek(aVar.a());
                                i.this.e.writeByte(1);
                                aVar.f();
                            }
                            i.this.g.addAll(i.this.h.values());
                            i.this.h.clear();
                            i.this.e.setLength((i.this.g.size() * 41) + 1024);
                            zArr[0] = true;
                            i.this.l();
                            FlyPersistence.d("Clear done, new size: ", i.this.j);
                        } catch (Throwable th) {
                            FlyPersistence.b(th, i.this.j);
                        }
                        return false;
                    }
                });
                this.b.unlock();
                return zArr[0];
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }

        public void f() {
            this.b.lock();
            try {
                this.m.b();
            } finally {
                this.b.unlock();
            }
        }

        public int c() {
            try {
                this.e.seek(8L);
                return this.e.readInt();
            } catch (Throwable th) {
                FlyPersistence.b(th, this.j);
                return 0;
            }
        }

        private void e(a aVar) throws Throwable {
            this.h.remove(new g(aVar.c));
            this.e.seek(aVar.a());
            this.e.writeByte(1);
            this.g.add(aVar);
            aVar.f();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void b(int i) throws Throwable {
            this.g = new LinkedList<>();
            this.h = new HashMap<>();
            a(0, i);
            a(i);
            this.f = System.currentTimeMillis();
            this.e.seek(0L);
            this.e.writeLong(this.f);
            FlyPersistence.d("new a " + this.g.size() + " u " + this.h.size(), this.j);
        }

        private void c(int i) {
            if (i >= 0) {
                int c = c();
                if (i >= c) {
                    throw new IndexOutOfBoundsException(b(i, c));
                }
            } else {
                throw new IllegalArgumentException("index : " + i);
            }
        }

        public String a() {
            return this.j;
        }

        public void a(a aVar) {
            try {
                c(aVar.f1519a);
                this.e.seek(aVar.a());
                aVar.a(this.e.readByte());
                aVar.a(a(aVar.g));
                aVar.a(b(aVar.g));
                aVar.b(c(aVar.g));
                aVar.c(d(aVar.g));
            } catch (Throwable th) {
                FlyPersistence.b(th, this.j);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean c(a aVar) {
            try {
                byte[] bArr = new byte[41];
                bArr[0] = 0;
                System.arraycopy(aVar.c, 0, bArr, 1, 16);
                a(aVar.d, bArr, 17);
                a(aVar.e, bArr, 25);
                a(aVar.f, bArr, 33);
                this.e.seek(aVar.g);
                this.e.write(bArr);
                return true;
            } catch (Throwable th) {
                FlyPersistence.b(th, this.j);
                return false;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void d(a aVar) throws Throwable {
            this.b.lock();
            try {
                e(aVar);
                l();
            } finally {
                this.b.unlock();
            }
        }

        public byte b(a aVar) throws Throwable {
            try {
                this.e.seek(aVar.g);
                return this.e.readByte();
            } catch (Throwable th) {
                FlyPersistence.b(th, this.j);
                return (byte) 0;
            }
        }

        private byte[] a(long j) throws Throwable {
            byte[] bArr = new byte[16];
            this.e.seek(j + 1);
            this.e.read(bArr, 0, 16);
            return bArr;
        }

        private String b(int i, int i2) {
            return "Index: " + i + ", Size: " + i2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean b(g gVar) {
            try {
                j();
                a aVar = this.h.get(gVar);
                if (aVar != null) {
                    d(aVar);
                }
                this.m.b(gVar);
                return true;
            } catch (Throwable th) {
                FlyPersistence.b(th, a());
                return false;
            }
        }

        private void a(a aVar, long j) throws Throwable {
            byte[] bArr = new byte[(int) aVar.e];
            this.e.seek(aVar.d);
            this.e.readFully(bArr);
            this.e.seek(j);
            this.e.write(bArr);
            this.e.seek(aVar.g + 17);
            this.e.writeLong(j);
            aVar.a(j);
            this.h.put(new g(aVar.c), aVar);
        }

        public void a(int i) {
            if (i > 0) {
                try {
                    this.e.seek(8L);
                    this.e.writeInt(i);
                    return;
                } catch (Throwable th) {
                    try {
                        FlyPersistence.b(th, this.j);
                        return;
                    } catch (Throwable th2) {
                        FlyPersistence.b(th2, this.j);
                        return;
                    }
                }
            }
            throw new IllegalArgumentException("indexNum : " + i);
        }

        private void a(int i, int i2) {
            while (i < i2) {
                a aVar = new a(i);
                this.g.add(aVar);
                a(aVar.g, (byte) 1);
                i++;
            }
        }

        public void a(long j, byte b) {
            try {
                this.e.seek(j);
                this.e.writeByte(b);
            } catch (Throwable unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(a aVar, j jVar) throws Throwable {
            FileOutputStream fileOutputStream;
            byte[] a2 = this.l.a(new a(jVar.a(), jVar.c()).b());
            long length = this.e.length();
            BufferedOutputStream bufferedOutputStream = null;
            try {
                fileOutputStream = new FileOutputStream(this.e.getFD());
                try {
                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                    try {
                        this.e.seek(length);
                        bufferedOutputStream2.write(a2);
                        bufferedOutputStream2.flush();
                        fileOutputStream.getFD().sync();
                        C1257r.a(bufferedOutputStream2, fileOutputStream);
                        aVar.a((byte) 0, jVar.d, a2.length, jVar.c);
                        aVar.d = length;
                        c(aVar);
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        C1257r.a(bufferedOutputStream, fileOutputStream);
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public a a(g gVar) throws Throwable {
            a aVar = this.h.get(gVar);
            if (aVar != null) {
                return aVar;
            }
            if (this.g.isEmpty()) {
                k();
            }
            a removeFirst = this.g.removeFirst();
            removeFirst.a((byte) 0);
            this.h.put(gVar, removeFirst);
            return removeFirst;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public List<j> a(final List<j> list) {
            this.b.lock();
            final ArrayList arrayList = new ArrayList();
            try {
                v.a(this.k.getAbsolutePath(), true, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS, 50L, new u() { // from class: cn.fly.tools.utils.FlyPersistence.i.2
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        FileOutputStream fileOutputStream;
                        try {
                            long currentTimeMillis = System.currentTimeMillis();
                            i.this.j();
                            if (list.size() <= 1) {
                                j jVar = (j) list.get(0);
                                a a2 = i.this.a(new g(jVar.d));
                                try {
                                    i.this.a(a2, jVar);
                                } catch (Throwable th) {
                                    FlyPersistence.d("set fail " + th, i.this.j);
                                    i.this.d(a2);
                                    arrayList.add(jVar);
                                }
                                i.this.l();
                                FlyPersistence.d(" all cost " + (System.currentTimeMillis() - currentTimeMillis) + " size " + list.size(), i.this.j);
                                return false;
                            }
                            LinkedList linkedList = new LinkedList();
                            int size = list.size();
                            byte[][] bArr = new byte[size][];
                            int size2 = list.size();
                            for (int i = 0; i < size2; i++) {
                                j jVar2 = (j) list.get(i);
                                g gVar = new g(jVar2.d);
                                byte[] a3 = i.this.l.a(new a(jVar2.a(), jVar2.c()).b());
                                a a4 = i.this.a(gVar);
                                a4.a((byte) 0, jVar2.d, a3.length, jVar2.c);
                                i.this.m.a(new g(jVar2.f()), new c(jVar2.c, jVar2.b, a3.length));
                                linkedList.add(a4);
                                bArr[i] = a3;
                            }
                            long length = i.this.e.length();
                            BufferedOutputStream bufferedOutputStream = null;
                            try {
                                fileOutputStream = new FileOutputStream(i.this.e.getFD());
                                try {
                                    BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(fileOutputStream);
                                    try {
                                        i.this.e.seek(i.this.e.length());
                                        for (int i2 = 0; i2 < size; i2++) {
                                            byte[] bArr2 = bArr[i2];
                                            bufferedOutputStream2.write(bArr2, 0, bArr2.length);
                                        }
                                        bufferedOutputStream2.flush();
                                        fileOutputStream.getFD().sync();
                                        C1257r.a(bufferedOutputStream2, fileOutputStream);
                                        for (int i3 = 0; i3 < size2; i3++) {
                                            a aVar = (a) linkedList.get(i3);
                                            aVar.d = length;
                                            if (i.this.c(aVar)) {
                                                length += bArr[i3].length;
                                            } else {
                                                i.this.d(aVar);
                                                arrayList.add(list.get(i3));
                                            }
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        bufferedOutputStream = bufferedOutputStream2;
                                        try {
                                            FlyPersistence.b(th, i.this.j);
                                            FlyPersistence.c("sta err sz " + list.size(), i.this.j);
                                            Iterator it = linkedList.iterator();
                                            while (it.hasNext()) {
                                                a aVar2 = (a) it.next();
                                                if (aVar2.b == 0) {
                                                    i.this.d(aVar2);
                                                }
                                            }
                                            arrayList.addAll(list);
                                            C1257r.a(bufferedOutputStream, fileOutputStream);
                                            linkedList.clear();
                                            i.this.l();
                                            FlyPersistence.d(" all cost " + (System.currentTimeMillis() - currentTimeMillis) + " size " + list.size(), i.this.j);
                                            return false;
                                        } catch (Throwable th3) {
                                            C1257r.a(bufferedOutputStream, fileOutputStream);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                }
                            } catch (Throwable th5) {
                                th = th5;
                                fileOutputStream = null;
                            }
                            linkedList.clear();
                            i.this.l();
                            FlyPersistence.d(" all cost " + (System.currentTimeMillis() - currentTimeMillis) + " size " + list.size(), i.this.j);
                            return false;
                        } catch (Throwable th6) {
                            FlyPersistence.b(th6, i.this.j);
                            return false;
                        }
                        FlyPersistence.b(th6, i.this.j);
                        return false;
                    }
                });
                return arrayList;
            } finally {
                this.b.unlock();
            }
        }

        private void a(long j, byte[] bArr, int i) {
            for (int i2 = i + 7; i2 >= i; i2--) {
                bArr[i2] = (byte) (255 & j);
                j >>= 8;
            }
        }

        public <T> T a(final g gVar, e<T> eVar) throws Throwable {
            a a2;
            T a3;
            final byte[][] bArr = new byte[1][];
            final long[] jArr = new long[1];
            final int[] iArr = new int[1];
            final Object[] objArr = new Object[1];
            this.b.lock();
            try {
                v.a(this.k.getAbsolutePath(), true, 1500L, 50L, new u() { // from class: cn.fly.tools.utils.FlyPersistence.i.4
                    @Override // cn.fly.commons.u
                    public boolean a(FileLocker fileLocker) {
                        c a4;
                        try {
                            if (!i.this.j() && (a4 = i.this.m.a(gVar)) != null && a4.b != null) {
                                if (a4.a()) {
                                    i.this.a(gVar, false);
                                    iArr[0] = 2;
                                } else {
                                    iArr[0] = 4;
                                    objArr[0] = a4.b;
                                }
                            }
                            a aVar = (a) i.this.h.get(gVar);
                            if (aVar == null) {
                                iArr[0] = 1;
                            } else if (aVar.e()) {
                                i.this.d(aVar);
                                iArr[0] = 2;
                            } else {
                                jArr[0] = aVar.f;
                                bArr[0] = i.this.f(aVar);
                                iArr[0] = 3;
                            }
                        } catch (Throwable th) {
                            FlyPersistence.b(th, i.this.j);
                        }
                        return false;
                    }
                });
                int i = iArr[0];
                if (i == 4) {
                    a3 = (T) objArr[0];
                } else if (i == 3) {
                    Object a4 = this.l.a(bArr[0], (Object) null);
                    if (a4 instanceof KVEntry) {
                        KVEntry kVEntry = (KVEntry) a4;
                        a2 = new a(kVEntry.getKey(), kVEntry.getValue());
                    } else {
                        a2 = a.a((HashMap<Byte, Object>) a4);
                    }
                    if (a2 != null) {
                        a3 = eVar.a(a2.a());
                        this.m.a(gVar, new c(jArr[0], a3, bArr[0].length));
                    } else {
                        throw new NoValidDataException();
                    }
                } else {
                    throw new NoValidDataException();
                }
                return a3;
            } finally {
                this.b.unlock();
            }
        }

        public boolean a(final g gVar, boolean z) {
            this.b.lock();
            final boolean[] zArr = new boolean[1];
            try {
                if (z) {
                    v.a(this.k.getAbsolutePath(), true, 1500L, 50L, new u() { // from class: cn.fly.tools.utils.FlyPersistence.i.6
                        @Override // cn.fly.commons.u
                        public boolean a(FileLocker fileLocker) {
                            zArr[0] = i.this.b(gVar);
                            return false;
                        }
                    });
                } else {
                    zArr[0] = b(gVar);
                }
                this.b.unlock();
                return zArr[0];
            } catch (Throwable th) {
                this.b.unlock();
                throw th;
            }
        }
    }

    public static class j {

        /* renamed from: a, reason: collision with root package name */
        private String f1520a;
        private Object b;
        private long c;
        private byte[] d;

        public j(String str, Object obj, long j) {
            this.f1520a = str;
            this.b = obj;
            this.c = j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public byte[] f() {
            return this.d;
        }

        public Object b() {
            return this.b;
        }

        public Object c() {
            return this.b;
        }

        public long d() {
            return this.c;
        }

        public boolean e() {
            return d() != 0 && d() <= System.currentTimeMillis();
        }

        public String a() {
            return this.f1520a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(byte[] bArr) {
            this.d = bArr;
        }
    }

    public FlyPersistence(Context context, final String str, String str2) {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.d = reentrantReadWriteLock;
        this.e = reentrantReadWriteLock.writeLock();
        this.f = reentrantReadWriteLock.readLock();
        f fVar = new f(str2);
        this.g = fVar;
        this.f1499a = new i(context, str, fVar);
        if (str != null && str.startsWith(FileUtil.FILE_EXTENSION_SEPARATOR) && str.length() > 1) {
            str = str.substring(1);
        }
        ScheduledExecutorService newSingleThreadScheduledExecutor = Executors.newSingleThreadScheduledExecutor(new ThreadFactory() { // from class: cn.fly.tools.utils.FlyPersistence.1
            @Override // java.util.concurrent.ThreadFactory
            public Thread newThread(Runnable runnable) {
                return new Thread(runnable, "M-PL-MP-" + str);
            }
        });
        this.b = newSingleThreadScheduledExecutor;
        newSingleThreadScheduledExecutor.schedule(new d(), 3000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void d(String str, String str2) {
        a(str, false, str2);
    }

    public static boolean b(Context context, String str) {
        String str2;
        boolean z;
        if (!i.contains(str)) {
            File file = new File(a(context), str);
            if (file.exists()) {
                z = file.delete();
                str2 = z ? "succ" : "fail";
            } else {
                z = true;
                str2 = "not exist";
            }
        } else {
            str2 = "oped";
            z = false;
        }
        FlyLog.getInstance().d("[CKCMP] try del mpf '" + str + "': " + str2, new Object[0]);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void c(String str, String str2) {
        a(str, true, str2);
    }

    public static boolean a(Context context, String str) {
        File file = new File(a(context), str);
        return file.exists() && file.length() > 0;
    }

    public static File a(Context context) {
        return new File(context.getFilesDir(), m.a("004.inXh4flhk"));
    }

    public void a(j jVar) {
        if (jVar != null) {
            String a2 = jVar.a();
            long d2 = jVar.d();
            if (!TextUtils.isEmpty(a2) && d2 >= 0) {
                jVar.a(Data.rawMD5(a2));
                this.e.lock();
                try {
                    this.c.put(a2, jVar);
                } finally {
                    try {
                        return;
                    } finally {
                    }
                }
                return;
            }
            throw new IllegalArgumentException("Key: " + a2 + ", expAt: " + d2);
        }
        throw new IllegalArgumentException("dataEntry is null");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b2 A[Catch: all -> 0x00cf, TryCatch #5 {all -> 0x00cf, blocks: (B:32:0x00ac, B:34:0x00b2, B:35:0x00c0, B:37:0x00c3), top: B:31:0x00ac }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00dc A[Catch: all -> 0x010e, TryCatch #4 {all -> 0x010e, blocks: (B:46:0x00d3, B:48:0x00dc, B:50:0x00e0, B:51:0x00f5, B:52:0x00f9, B:54:0x00ff, B:57:0x00e6, B:59:0x00ea, B:60:0x00f0), top: B:45:0x00d3 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x011b A[Catch: all -> 0x0165, TryCatch #1 {all -> 0x0165, blocks: (B:66:0x0112, B:68:0x011b, B:70:0x011f, B:71:0x013e, B:72:0x0146, B:74:0x014c, B:77:0x0125, B:79:0x0129, B:80:0x012f, B:82:0x0133, B:83:0x0139), top: B:65:0x0112 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0169 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r10v13, types: [android.os.Parcelable[]] */
    /* JADX WARN: Type inference failed for: r9v14, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r9v20 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v23 */
    /* JADX WARN: Type inference failed for: r9v24 */
    /* JADX WARN: Type inference failed for: r9v25 */
    /* JADX WARN: Type inference failed for: r9v26 */
    /* JADX WARN: Type inference failed for: r9v7, types: [java.util.Map] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.HashMap<java.lang.String, java.lang.Object> b() {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cn.fly.tools.utils.FlyPersistence.b():java.util.HashMap");
    }

    public boolean a(String str) {
        if (!TextUtils.isEmpty(str)) {
            byte[] rawMD5 = Data.rawMD5(str);
            boolean[] zArr = {false};
            String[] strArr = {nt.i};
            this.e.lock();
            try {
                if (!this.c.isEmpty() && this.c.containsKey(str)) {
                    this.c.remove(str);
                    zArr[0] = true;
                    strArr[0] = "m";
                }
            } finally {
                try {
                    zArr[0] = this.f1499a.a(new g(rawMD5), true);
                    d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.f1499a.j);
                    return zArr[0];
                } finally {
                }
            }
            zArr[0] = this.f1499a.a(new g(rawMD5), true);
            d("rmv: " + str + ", from: " + strArr[0] + ", succ is " + zArr[0], this.f1499a.j);
            return zArr[0];
        }
        throw new IllegalArgumentException("Key: " + str);
    }

    public boolean a() {
        d("cln", this.f1499a.j);
        this.e.lock();
        try {
            if (!this.c.isEmpty()) {
                this.c.clear();
            }
        } finally {
            try {
                return this.f1499a.d();
            } finally {
            }
        }
        return this.f1499a.d();
    }

    public <T> T a(e<T> eVar) throws NoValidDataException {
        if (eVar != null) {
            String a2 = eVar.a();
            if (!TextUtils.isEmpty(a2)) {
                this.f.lock();
                try {
                    try {
                        if (!this.c.isEmpty() && this.c.containsKey(a2)) {
                            j jVar = this.c.get(a2);
                            if (!jVar.e()) {
                                return (T) jVar.b();
                            }
                            this.c.remove(a2);
                            d("Get done, exp-m: " + a2, this.f1499a.j);
                            throw new NoValidDataException();
                        }
                    } finally {
                        this.f.unlock();
                    }
                } catch (NoValidDataException e2) {
                    throw e2;
                } catch (Throwable th) {
                    b(th, this.f1499a.j);
                }
                return (T) this.f1499a.a(new g(Data.rawMD5(a2)), eVar);
            }
            throw new IllegalArgumentException("Key: " + a2);
        }
        throw new IllegalArgumentException("deserializer is null");
    }

    private static void a(Throwable th, boolean z, String str) {
        if (z) {
            String str2 = "[MPF][" + h + "]";
            if (str != null) {
                str2 = str2 + "[" + str + "]";
            }
            FlyLog.getInstance().d(th, str2, new Object[0]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Throwable th, String str) {
        a(th, true, str);
    }

    private static void a(String str, boolean z, String str2) {
        if (z) {
            String str3 = "[MPF][" + h + "]";
            if (str2 != null) {
                str3 = str3 + "[" + str2 + "]";
            }
            FlyLog.getInstance().d(str3 + str, new Object[0]);
        }
    }
}
