package com.byazt.n;

import android.util.SparseArray;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.HashSet;
import java.util.Set;
import java.util.function.Function;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 178, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public PluginValueSet k;
    public final SparseArray<Object> l;
    public static final PluginValueSet st = st(0).ix();
    public static final Function<SparseArray<Object>, Object> ix = new C0226st();

    @com.byazt.od.st(st = {0, 1, 178, 100})
    public static final class ix implements PluginValueSet {
        public PluginValueSet ix;
        public int l;
        public final SparseArray<Object> st;

        private boolean ix() {
            if (this.st instanceof com.byazt.ff.st) {
                return true;
            }
            PluginValueSet pluginValueSet = this.ix;
            return pluginValueSet != null && (pluginValueSet.sparseArray() instanceof com.byazt.ff.st);
        }

        private boolean st() {
            return com.byazt.m.st.st().ix() >= 6803 && com.byazt.m.st.st().ix() < 7000;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public <T> T[] arrayValue(int i, Class<T> cls) {
            Object obj = this.st.get(i);
            if (obj == null) {
                PluginValueSet pluginValueSet = this.ix;
                if (pluginValueSet != null) {
                    return (T[]) pluginValueSet.arrayValue(i, cls);
                }
                return null;
            }
            Class<?> cls2 = obj.getClass();
            if (cls2.isArray() && cls.isAssignableFrom(cls2.getComponentType())) {
                return (T[]) ((Object[]) obj);
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean booleanValue(int i) {
            return booleanValue(i, false);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean containsKey(int i) {
            PluginValueSet pluginValueSet;
            int indexOfKey = this.st.indexOfKey(i);
            return (indexOfKey >= 0 || (pluginValueSet = this.ix) == null) ? indexOfKey >= 0 : pluginValueSet.containsKey(i);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public double doubleValue(int i) {
            PluginValueSet pluginValueSet;
            Object obj = this.st.get(i);
            if (obj == null && (pluginValueSet = this.ix) != null) {
                return pluginValueSet.doubleValue(i);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            if (obj instanceof Double) {
                return ((Double) obj).doubleValue();
            }
            return 0.0d;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public float floatValue(int i) {
            return floatValue(i, 0.0f);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public int intValue(int i) {
            return intValue(i, 0);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean isEmpty() {
            return size() <= 0;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public Set<Integer> keys() {
            int size = this.st.size();
            HashSet hashSet = new HashSet();
            for (int i = 0; i < size; i++) {
                hashSet.add(Integer.valueOf(this.st.keyAt(i)));
            }
            PluginValueSet pluginValueSet = this.ix;
            if (pluginValueSet != null) {
                hashSet.addAll(pluginValueSet.keys());
            }
            this.l = hashSet.size();
            return hashSet;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public long longValue(int i) {
            return longValue(i, 0L);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public <T> T objectValue(int i, Class<T> cls) {
            Supplier supplier = (T) this.st.get(i);
            if (supplier == null) {
                PluginValueSet pluginValueSet = this.ix;
                if (pluginValueSet != null) {
                    return (T) pluginValueSet.objectValue(i, cls);
                }
                return null;
            }
            if (st(supplier)) {
                supplier = (T) supplier.get();
            }
            if (cls.isInstance(supplier)) {
                return (T) supplier;
            }
            return null;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public void remove(int i) {
            this.st.remove(i);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public int size() {
            if (this.l < 0) {
                keys();
            }
            return this.l;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public SparseArray<Object> sparseArray() {
            SparseArray<Object> sparseArray;
            if (com.byazt.m.st.st().ix() < 6803 && ix()) {
                return new com.byazt.ff.st(this);
            }
            SparseArray<Object> sparseArray2 = new SparseArray<>();
            PluginValueSet pluginValueSet = this.ix;
            if (pluginValueSet != null && (sparseArray = pluginValueSet.sparseArray()) != null && sparseArray.size() > 0) {
                for (int i = 0; i < sparseArray.size(); i++) {
                    sparseArray2.put(sparseArray.keyAt(i), sparseArray.valueAt(i));
                }
            }
            SparseArray<Object> sparseArray3 = this.st;
            if (sparseArray3 != null && sparseArray3.size() > 0) {
                for (int i2 = 0; i2 < this.st.size(); i2++) {
                    sparseArray2.put(this.st.keyAt(i2), this.st.valueAt(i2));
                }
            }
            return sparseArray2;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public String stringValue(int i) {
            return stringValue(i, null);
        }

        private ix(SparseArray<Object> sparseArray, PluginValueSet pluginValueSet) {
            this.l = -1;
            this.st = sparseArray;
            this.ix = pluginValueSet;
        }

        private boolean st(Object obj) {
            return st() ? (!(obj instanceof Supplier) || (obj instanceof Function) || (obj instanceof ValueSet)) ? false : true : (obj instanceof Supplier) && !(obj instanceof Function);
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public boolean booleanValue(int i, boolean z) {
            PluginValueSet pluginValueSet;
            Object obj = this.st.get(i);
            if (obj == null && (pluginValueSet = this.ix) != null) {
                return pluginValueSet.booleanValue(i, z);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public float floatValue(int i, float f) {
            PluginValueSet pluginValueSet;
            Object obj = this.st.get(i);
            if (obj == null && (pluginValueSet = this.ix) != null) {
                return pluginValueSet.floatValue(i, f);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Float ? ((Float) obj).floatValue() : f;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public int intValue(int i, int i2) {
            PluginValueSet pluginValueSet;
            Object obj = this.st.get(i);
            if (obj == null && (pluginValueSet = this.ix) != null) {
                return pluginValueSet.intValue(i, i2);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Integer ? ((Integer) obj).intValue() : i2;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public long longValue(int i, long j) {
            PluginValueSet pluginValueSet;
            Object obj = this.st.get(i);
            if (obj == null && (pluginValueSet = this.ix) != null) {
                return pluginValueSet.longValue(i, j);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof Long ? ((Long) obj).longValue() : j;
        }

        @Override // com.bykv.vk.openvk.api.proto.PluginValueSet
        public String stringValue(int i, String str) {
            PluginValueSet pluginValueSet;
            Object obj = this.st.get(i);
            if (obj == null && (pluginValueSet = this.ix) != null) {
                return pluginValueSet.stringValue(i, str);
            }
            if (obj instanceof Supplier) {
                obj = ((Supplier) obj).get();
            }
            return obj instanceof String ? obj.toString() : str;
        }
    }

    @com.byazt.od.st(st = {0, 1, 178, 230})
    /* renamed from: com.byazt.n.st$st, reason: collision with other inner class name */
    public static final class C0226st<T, R> implements Function<T, R> {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.function.Function
        public R apply(T t) {
            if (!(t instanceof SparseArray)) {
                return null;
            }
            Class cls = (Class) ((SparseArray) t).get(-99999985);
            if (cls == Boolean.class || cls == Boolean.TYPE) {
                return (R) Boolean.FALSE;
            }
            if (cls == Integer.TYPE || cls == Integer.class) {
                return (R) 0;
            }
            if (cls == Long.TYPE || cls == Long.class) {
                return (R) 0L;
            }
            if (cls == Double.TYPE || cls == Double.class) {
                return (R) Double.valueOf(0.0d);
            }
            if (cls == Float.TYPE || cls == Float.class) {
                return (R) Float.valueOf(0.0f);
            }
            return null;
        }

        private C0226st() {
        }
    }

    private st(SparseArray<Object> sparseArray, PluginValueSet pluginValueSet) {
        this.l = sparseArray;
        this.k = pluginValueSet;
    }

    public static final st st() {
        return new st(new SparseArray());
    }

    public PluginValueSet ix() {
        return new ix(this.l, this.k);
    }

    public static final st st(int i) {
        return new st(new SparseArray(i));
    }

    public static final st st(SparseArray<Object> sparseArray) {
        return new st(sparseArray);
    }

    private st(SparseArray<Object> sparseArray) {
        this.l = sparseArray == null ? new SparseArray<>() : sparseArray;
    }

    public static final st st(PluginValueSet pluginValueSet) {
        return new st(new SparseArray(), pluginValueSet);
    }

    public st st(int i, Object obj) {
        this.l.put(i, obj);
        return this;
    }

    public st st(int i, String str) {
        this.l.put(i, str);
        return this;
    }

    public st st(int i, int i2) {
        this.l.put(i, Integer.valueOf(i2));
        return this;
    }

    public st st(int i, double d) {
        this.l.put(i, Double.valueOf(d));
        return this;
    }

    public st st(int i, boolean z) {
        this.l.put(i, Boolean.valueOf(z));
        return this;
    }

    public st st(int i, float f) {
        this.l.put(i, Float.valueOf(f));
        return this;
    }
}
