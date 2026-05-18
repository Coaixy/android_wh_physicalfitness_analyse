package com.byazt.zx;

import android.content.Context;
import com.byazt.hv.AdSdkInitializerHolder;
import com.byazt.iv.m;
import com.byazt.mr.i;
import com.byazt.mr.p;
import com.byazt.mr.q;
import com.byazt.ra.DispatchAdSdkInitializerHolder;
import com.byazt.ze.ax;
import com.byazt.ze.e;
import com.byazt.ze.ek;
import com.byazt.ze.f;
import com.byazt.ze.iy;
import com.byazt.ze.sl;
import com.byazt.ze.t;
import com.byazt.ze.v;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

@com.byazt.od.st(st = {0, 1, 1042, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class st {
    public re k;
    public List<String> l;
    public final Map<String, Object> st = new HashMap();
    public final Map<String, Object> ix = new HashMap();

    private <T> T st(Class<T> cls) {
        if (cls == q.class) {
            return (T) com.byazt.va.st.st();
        }
        if (cls == Context.class) {
            return (T) com.byazt.va.st.getContext();
        }
        if (cls == i.class) {
            return (T) com.byazt.va.st.st(com.byazt.va.st.getContext(), com.byazt.va.st.st());
        }
        return null;
    }

    public dm ix(String str) {
        Class cls;
        Class cls2;
        Class cls3;
        Class cls4;
        Class cls5;
        Class cls6;
        boolean z;
        Class cls7;
        switch (str.hashCode()) {
            case -1543207689:
                cls = com.byazt.fz.st.class;
                cls2 = m.class;
                cls3 = com.byazt.fz.ix.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case -1535463234:
                cls = iy.class;
                cls2 = lg.class;
                cls3 = f.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case -1083272647:
                cls = i.class;
                cls2 = com.byazt.gg.ix.class;
                cls3 = p.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case -987979858:
                cls = com.byazt.ad.l.class;
                cls2 = com.byazt.ad.re.class;
                cls3 = com.byazt.ad.k.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 109:
                cls4 = t.class;
                cls5 = DispatchAdSdkInitializerHolder.class;
                cls3 = ax.class;
                cls6 = cls4;
                z = false;
                cls7 = cls5;
                return new dm(cls6, cls7, cls3, z, 0);
            case 107809:
                cls = ek.class;
                cls2 = eb.class;
                cls3 = e.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 93922211:
                cls4 = com.byazt.ze.eb.class;
                cls5 = AdSdkInitializerHolder.class;
                cls3 = com.byazt.ze.re.class;
                cls6 = cls4;
                z = false;
                cls7 = cls5;
                return new dm(cls6, cls7, cls3, z, 0);
            case 96891546:
                cls = com.byazt.ze.lg.class;
                cls2 = com.byazt.vl.l.class;
                cls3 = com.byazt.ze.m.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 585701159:
                cls = com.byazt.hh.st.class;
                cls2 = com.byazt.tcp.st.class;
                cls3 = com.byazt.hh.ix.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 620599127:
                cls = com.byazt.us.l.class;
                cls2 = com.byazt.yc.st.class;
                cls3 = com.byazt.us.k.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 658907061:
                cls = com.byazt.ze.st.class;
                cls2 = ix.class;
                cls3 = com.byazt.ze.k.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 1209788376:
                cls = v.class;
                cls2 = k.class;
                cls3 = sl.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            case 1390272937:
                cls = com.byazt.ze.mi.class;
                cls2 = com.byazt.vl.k.class;
                cls3 = com.byazt.ze.dm.class;
                cls6 = cls;
                cls7 = cls2;
                z = true;
                return new dm(cls6, cls7, cls3, z, 0);
            default:
                return null;
        }
    }

    public Map<String, Object> st() {
        return this.st;
    }

    public <T> T st(String str) {
        if (str == null) {
            re reVar = this.k;
            if (reVar != null) {
                reVar.st("", (Throwable) new RuntimeException("null key"));
            }
            return null;
        }
        T t = (T) this.st.get(str);
        if (t == null) {
            t = (T) this.ix.get(str);
        }
        if (t != null) {
            return t;
        }
        dm ix = ix(str);
        if (ix == null) {
            re reVar2 = this.k;
            if (reVar2 != null) {
                reVar2.st(str, (Throwable) new RuntimeException("clazz not register"));
            }
            return null;
        }
        return (T) st(str, ix);
    }

    private Object st(String str, dm dmVar) {
        Object obj = null;
        try {
            if (dmVar.k) {
                obj = this.st.get(str);
                if (obj != null) {
                    return obj;
                }
                synchronized (dmVar.ix) {
                    try {
                        obj = this.st.get(str);
                        if (obj == null) {
                            obj = st((Class<Object>) dmVar.ix, (Class<Object>) dmVar.st);
                            this.st.put(str, obj);
                        }
                    } finally {
                    }
                }
                return obj;
            }
            return st((Class) dmVar.ix, (Class) dmVar.st);
        } catch (Throwable th) {
            re reVar = this.k;
            if (reVar == null) {
                return obj;
            }
            reVar.st(str, th);
            return obj;
        }
    }

    public Object st(String str, Object obj) {
        dm ix = ix(str);
        if (ix == null) {
            re reVar = this.k;
            if (reVar != null) {
                reVar.st(str, (Throwable) new RuntimeException("reuseservice not register"));
            }
            return null;
        }
        try {
            Object newInstance = ix.l.getDeclaredConstructor(Function.class).newInstance(obj);
            if (ix.k) {
                this.st.put(str, newInstance);
            }
            return newInstance;
        } catch (Exception e) {
            re reVar2 = this.k;
            if (reVar2 != null) {
                reVar2.st(ix.st.getName(), ix.ix.getName(), "reuse failed", e);
            }
            return null;
        }
    }

    private <T> T st(Class<T> cls, Class<T> cls2) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        T t = (T) st(cls2);
        if (t != null) {
            return t;
        }
        T t2 = (T) st(cls);
        if (t2 != null) {
            return t2;
        }
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors.length > 0) {
            Constructor<?> constructor = declaredConstructors[0];
            try {
                constructor.setAccessible(true);
            } catch (Exception unused) {
            }
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            if (parameterTypes.length != 0) {
                Object[] objArr = new Object[parameterTypes.length];
                for (int i = 0; i < parameterTypes.length; i++) {
                    Object st = st(parameterTypes[i]);
                    if (st != null) {
                        objArr[i] = st;
                    } else {
                        throw new RuntimeException("params type " + parameterTypes[i] + "  for " + cls + " not config!");
                    }
                }
                return (T) constructor.newInstance(objArr);
            }
        }
        return cls.newInstance();
    }

    public void st(String str, Object obj, int i) {
        dm ix = ix(str);
        if (ix == null || obj == null || ix.eb > i) {
            return;
        }
        List<String> list = this.l;
        if (list == null || !list.contains(str)) {
            try {
                Object newInstance = ix.l.getDeclaredConstructor(Function.class).newInstance(obj);
                this.ix.put(str, newInstance);
                re reVar = this.k;
                if (reVar != null) {
                    reVar.st(str, newInstance);
                }
            } catch (Exception e) {
                re reVar2 = this.k;
                if (reVar2 != null) {
                    reVar2.st(ix.st.getName(), ix.ix.getName(), "reuse failed", e);
                }
            }
        }
    }
}
