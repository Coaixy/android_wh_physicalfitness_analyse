package com.byazt.gzg;

import android.util.SparseArray;
import com.byazt.ff.eb;
import com.byazt.ff.ix;
import com.byazt.ff.k;
import com.byazt.n.l;
import com.bykv.vk.openvk.api.proto.Bridge;
import com.bykv.vk.openvk.api.proto.EventListener;
import com.bykv.vk.openvk.api.proto.Result;
import com.bykv.vk.openvk.api.proto.ValueSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Function;
import java.util.function.LongSupplier;
import java.util.function.Supplier;

@com.byazt.od.st(st = {0, 1, 1398, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class st {
    public static ValueSet ix(SparseArray<Object> sparseArray) {
        SparseArray<Object> st;
        if (sparseArray == null) {
            return null;
        }
        l st2 = l.st();
        for (int i = 0; i < sparseArray.size(); i++) {
            int keyAt = sparseArray.keyAt(i);
            st(st2, keyAt, sparseArray.get(keyAt));
        }
        if ((sparseArray instanceof com.byazt.kz.st) && (st = ((com.byazt.kz.st) sparseArray).st()) != null && st.size() > 0) {
            for (int i2 = 0; i2 < st.size(); i2++) {
                int keyAt2 = st.keyAt(i2);
                st(st2, keyAt2, st.get(keyAt2));
            }
        }
        return st2.ix();
    }

    public static Object k(Object obj) {
        final HashMap hashMap = new HashMap();
        ((Map) obj).forEach(new BiConsumer<Object, Object>() { // from class: com.byazt.gzg.st.3
            @Override // java.util.function.BiConsumer
            public void accept(Object obj2, Object obj3) {
                if (obj3 instanceof Bridge) {
                    hashMap.put(obj2, new com.byazt.ff.l((Bridge) obj3));
                    return;
                }
                if (obj3 instanceof ValueSet) {
                    hashMap.put(obj2, new com.byazt.ff.st((ValueSet) obj3));
                    return;
                }
                if (obj3 instanceof EventListener) {
                    hashMap.put(obj2, new k((EventListener) obj3));
                    return;
                }
                if (obj3 == Bridge.class) {
                    hashMap.put(obj2, Function.class);
                } else if (obj3 == ValueSet.class) {
                    hashMap.put(obj2, SparseArray.class);
                } else {
                    hashMap.put(obj2, obj3);
                }
            }
        });
        return hashMap;
    }

    public static Object l(Object obj) {
        final HashMap hashMap = new HashMap();
        ((Map) obj).forEach(new BiConsumer<Object, Object>() { // from class: com.byazt.gzg.st.2
            @Override // java.util.function.BiConsumer
            public void accept(Object obj2, Object obj3) {
                if (obj3 instanceof Function) {
                    if ((obj3 instanceof LongSupplier) && ((LongSupplier) obj3).getAsLong() == -99999981) {
                        hashMap.put(obj2, new eb((Function) obj3));
                        return;
                    } else {
                        hashMap.put(obj2, new ix((Function) obj3));
                        return;
                    }
                }
                if (obj3 instanceof SparseArray) {
                    hashMap.put(obj2, st.ix((SparseArray<Object>) obj3));
                    return;
                }
                if (obj3 == Function.class) {
                    hashMap.put(obj2, Bridge.class);
                } else if (obj3 == SparseArray.class) {
                    hashMap.put(obj2, ValueSet.class);
                } else {
                    hashMap.put(obj2, obj3);
                }
            }
        });
        return hashMap;
    }

    public static Result st(SparseArray<Object> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        ValueSet ix = l.st(sparseArray).ix();
        return com.byazt.n.ix.st().st(ix.intValue(-999900)).st(ix.stringValue(-999901)).st(ix.booleanValue(-999903)).st(ix((SparseArray<Object>) ix.objectValue(-999902, SparseArray.class))).ix();
    }

    private static void st(l lVar, int i, final Object obj) {
        if (obj instanceof Function) {
            if ((obj instanceof LongSupplier) && ((LongSupplier) obj).getAsLong() == -99999981) {
                lVar.st(i, new eb((Function) obj));
                return;
            } else {
                lVar.st(i, new ix((Function) obj));
                return;
            }
        }
        if (obj instanceof SparseArray) {
            if (i == -99999979) {
                lVar.st(i, st((SparseArray<Object>) obj));
                return;
            } else {
                lVar.st(i, ix((SparseArray<Object>) obj));
                return;
            }
        }
        if ((obj instanceof Supplier) && !(obj instanceof Function) && !(obj instanceof ValueSet)) {
            lVar.st(i, new Supplier<Object>() { // from class: com.byazt.gzg.st.1
                @Override // java.util.function.Supplier
                public Object get() {
                    return st.ix(((Supplier) obj).get());
                }
            });
            return;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (!list.isEmpty() && (list.get(0) instanceof Function)) {
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new ix((Function) it.next()));
                }
                lVar.st(i, arrayList);
                return;
            }
            lVar.st(i, obj);
            return;
        }
        if (obj instanceof Map) {
            lVar.st(i, l(obj));
        } else {
            lVar.st(i, obj);
        }
    }

    public static Object ix(Object obj) {
        if (obj instanceof Function) {
            return new ix((Function) obj);
        }
        if (obj instanceof SparseArray) {
            return ix((SparseArray<Object>) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty() || !(list.get(0) instanceof Function)) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new ix((Function) it.next()));
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return l(obj);
        }
        if (obj == Function.class) {
            return Bridge.class;
        }
        return obj == SparseArray.class ? ValueSet.class : obj;
    }

    public static SparseArray<Object> st(Function<SparseArray<Object>, Object> function) {
        if (function == null) {
            return new SparseArray<>();
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-99999987, -99999986);
        sparseArray.put(-99999985, SparseArray.class);
        Object apply = function.apply(sparseArray);
        if (apply instanceof SparseArray) {
            return (SparseArray) apply;
        }
        return new SparseArray<>();
    }

    public static Object st(Object obj) {
        if (obj instanceof Bridge) {
            return new com.byazt.ff.l((Bridge) obj);
        }
        if (obj instanceof ValueSet) {
            return new com.byazt.ff.st((ValueSet) obj);
        }
        if (obj instanceof List) {
            List list = (List) obj;
            if (list.isEmpty() || !(list.get(0) instanceof Bridge)) {
                return obj;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new com.byazt.ff.l((Bridge) it.next()));
            }
            return arrayList;
        }
        if (obj instanceof Map) {
            return k(obj);
        }
        if (obj == Bridge.class) {
            return Function.class;
        }
        return obj == ValueSet.class ? SparseArray.class : obj;
    }

    public static SparseArray<Object> st(Result result) {
        if (result == null) {
            return null;
        }
        SparseArray<Object> sparseArray = new SparseArray<>();
        sparseArray.put(-999900, Integer.valueOf(result.code()));
        sparseArray.put(-999901, result.message());
        sparseArray.put(-999903, Boolean.valueOf(result.isSuccess()));
        sparseArray.put(-999902, new com.byazt.ff.st(result.values()));
        return sparseArray;
    }
}
