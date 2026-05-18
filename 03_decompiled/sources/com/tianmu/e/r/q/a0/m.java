package com.tianmu.e.r.q.a0;

import android.graphics.Bitmap;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.VisibleForTesting;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class m implements l {
    private static final Bitmap.Config[] d;
    private static final Bitmap.Config[] e;
    private static final Bitmap.Config[] f;
    private static final Bitmap.Config[] g;
    private static final Bitmap.Config[] h;

    /* renamed from: a, reason: collision with root package name */
    private final c f10910a = new c();
    private final h<b, Bitmap> b = new h<>();
    private final Map<Bitmap.Config, NavigableMap<Integer, Integer>> c = new HashMap();

    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        static final int[] f10911a;

        static {
            int[] iArr = new int[Bitmap.Config.values().length];
            f10911a = iArr;
            try {
                iArr[Bitmap.Config.ARGB_8888.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10911a[Bitmap.Config.RGB_565.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10911a[Bitmap.Config.ARGB_4444.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f10911a[Bitmap.Config.ALPHA_8.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @VisibleForTesting
    public static final class b implements n {

        /* renamed from: a, reason: collision with root package name */
        private final c f10912a;
        int b;
        private Bitmap.Config c;

        public b(c cVar) {
            this.f10912a = cVar;
        }

        @Override // com.tianmu.e.r.q.a0.n
        public void a() {
            this.f10912a.a(this);
        }

        public boolean equals(Object obj) {
            if (obj instanceof b) {
                b bVar = (b) obj;
                if (this.b == bVar.b && com.tianmu.e.w.l.b(this.c, bVar.c)) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i = this.b;
            Bitmap.Config config = this.c;
            return (config != null ? config.hashCode() : 0) + (i * 31);
        }

        public String toString() {
            return m.b(this.b, this.c);
        }

        public void a(int i, Bitmap.Config config) {
            this.b = i;
            this.c = config;
        }
    }

    @VisibleForTesting
    public static class c extends d<b> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.tianmu.e.r.q.a0.d
        public b a() {
            return new b(this);
        }

        public b a(int i, Bitmap.Config config) {
            b b = b();
            b.a(i, config);
            return b;
        }
    }

    static {
        Bitmap.Config[] configArr = (Bitmap.Config[]) Arrays.copyOf(new Bitmap.Config[]{Bitmap.Config.ARGB_8888, null}, 3);
        configArr[configArr.length - 1] = Bitmap.Config.RGBA_F16;
        d = configArr;
        e = configArr;
        f = new Bitmap.Config[]{Bitmap.Config.RGB_565};
        g = new Bitmap.Config[]{Bitmap.Config.ARGB_4444};
        h = new Bitmap.Config[]{Bitmap.Config.ALPHA_8};
    }

    @Override // com.tianmu.e.r.q.a0.l
    @Nullable
    public Bitmap a() {
        Bitmap a2 = this.b.a();
        if (a2 != null) {
            a(Integer.valueOf(com.tianmu.e.w.l.a(a2)), a2);
        }
        return a2;
    }

    @Override // com.tianmu.e.r.q.a0.l
    public int b(Bitmap bitmap) {
        return com.tianmu.e.w.l.a(bitmap);
    }

    public String c(Bitmap bitmap) {
        return b(com.tianmu.e.w.l.a(bitmap), bitmap.getConfig());
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("SizeConfigStrategy{groupedMap=");
        sb.append(this.b);
        sb.append(", sortedSizes=(");
        for (Map.Entry<Bitmap.Config, NavigableMap<Integer, Integer>> entry : this.c.entrySet()) {
            sb.append(entry.getKey());
            sb.append('[');
            sb.append(entry.getValue());
            sb.append("], ");
        }
        if (!this.c.isEmpty()) {
            sb.replace(sb.length() - 2, sb.length(), "");
        }
        sb.append(")}");
        return sb.toString();
    }

    public static String b(int i, Bitmap.Config config) {
        return "[" + i + "](" + config + ")";
    }

    @Override // com.tianmu.e.r.q.a0.l
    @Nullable
    @RequiresApi(api = 19)
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        b a2 = a(com.tianmu.e.w.l.a(i, i2, config), config);
        Bitmap a3 = this.b.a((h<b, Bitmap>) a2);
        if (a3 != null) {
            a(Integer.valueOf(a2.b), a3);
            a3.reconfigure(i, i2, config);
        }
        return a3;
    }

    private b a(int i, Bitmap.Config config) {
        b a2 = this.f10910a.a(i, config);
        for (Bitmap.Config config2 : a(config)) {
            Integer ceilingKey = b(config2).ceilingKey(Integer.valueOf(i));
            if (ceilingKey != null && ceilingKey.intValue() <= i * 8) {
                if (ceilingKey.intValue() == i) {
                    if (config2 == null) {
                        if (config == null) {
                            return a2;
                        }
                    } else if (config2.equals(config)) {
                        return a2;
                    }
                }
                this.f10910a.a(a2);
                return this.f10910a.a(ceilingKey.intValue(), config2);
            }
        }
        return a2;
    }

    private NavigableMap<Integer, Integer> b(Bitmap.Config config) {
        NavigableMap<Integer, Integer> navigableMap = this.c.get(config);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        this.c.put(config, treeMap);
        return treeMap;
    }

    @Override // com.tianmu.e.r.q.a0.l
    public void a(Bitmap bitmap) {
        b a2 = this.f10910a.a(com.tianmu.e.w.l.a(bitmap), bitmap.getConfig());
        this.b.a(a2, bitmap);
        NavigableMap<Integer, Integer> b2 = b(bitmap.getConfig());
        Integer num = b2.get(Integer.valueOf(a2.b));
        b2.put(Integer.valueOf(a2.b), Integer.valueOf(num != null ? 1 + num.intValue() : 1));
    }

    private void a(Integer num, Bitmap bitmap) {
        NavigableMap<Integer, Integer> b2 = b(bitmap.getConfig());
        Integer num2 = b2.get(num);
        if (num2 != null) {
            if (num2.intValue() == 1) {
                b2.remove(num);
                return;
            } else {
                b2.put(num, Integer.valueOf(num2.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + num + ", removed: " + c(bitmap) + ", this: " + this);
    }

    private static Bitmap.Config[] a(Bitmap.Config config) {
        if (Bitmap.Config.RGBA_F16.equals(config)) {
            return e;
        }
        int i = a.f10911a[config.ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? new Bitmap.Config[]{config} : h : g : f : d;
    }
}
