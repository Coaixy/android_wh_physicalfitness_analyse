package com.byazt.ri;

import com.acse.ottn.p3;
import com.byazt.hd.ax;
import com.byazt.ze.iy;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 1990, 13})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class ix implements iy {
    public Method eb;
    public Method ix;
    public Method k;
    public Method l;
    public boolean re;
    public Class st;

    public ix() {
        try {
            Class<?> loadClass = getClass().getClassLoader().loadClass("android.os.SystemProperties");
            this.st = loadClass;
            Method declaredMethod = loadClass.getDeclaredMethod(p3.f, String.class);
            this.ix = declaredMethod;
            declaredMethod.setAccessible(true);
            this.re = true;
        } catch (Exception unused) {
            this.st = null;
            this.re = false;
        }
    }

    private Method st(String str, Class<?>... clsArr) {
        try {
            Method declaredMethod = this.st.getDeclaredMethod(str, clsArr);
            declaredMethod.setAccessible(true);
            return declaredMethod;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.byazt.ze.iy
    public String get(String str) {
        return (String) st(this.ix, str);
    }

    @Override // com.byazt.ze.iy
    public boolean getBoolean(String str) {
        if (this.eb == null) {
            this.eb = st("getBoolean", String.class, Boolean.TYPE);
        }
        Boolean bool = (Boolean) st(this.eb, str);
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // com.byazt.ze.iy
    public int getInt(String str) {
        if (this.l == null) {
            this.l = st("getInt", String.class, Integer.TYPE);
        }
        Integer num = (Integer) st(this.l, str);
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    @Override // com.byazt.ze.iy
    public long getLong(String str) {
        if (this.k == null) {
            this.k = st("getLong", String.class, Long.TYPE);
        }
        Long l = (Long) st(this.k, str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    @Override // com.byazt.ze.iy
    public void set(String str, String str2) {
    }

    private <T> T st(Method method, String str) {
        if (method == null) {
            return null;
        }
        try {
            return (T) method.invoke(this.st, str);
        } catch (Exception e) {
            ax.ix("SystemPropRefect", "invoke failed", e);
            return null;
        }
    }

    public boolean st() {
        return this.re;
    }
}
