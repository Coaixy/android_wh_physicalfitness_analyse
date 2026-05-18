package com.qq.e.comm.adevent;

import com.qq.e.comm.util.GDTLogger;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class ADEvent {

    /* renamed from: a, reason: collision with root package name */
    private final int f9816a;
    private final Object[] b;

    public ADEvent(int i, Object... objArr) {
        this.f9816a = i;
        this.b = objArr;
        if (i < 100) {
            a("EventId 错误" + i);
        }
    }

    private void a(String str) {
        GDTLogger.e(str);
    }

    public <T> T getParam(int i, Class<T> cls) {
        Object[] objArr;
        if (cls == null || (objArr = this.b) == null || objArr.length <= i) {
            return null;
        }
        T t = (T) objArr[i];
        if (t != null) {
            if (cls.isInstance(t)) {
                return t;
            }
            return null;
        }
        GDTLogger.e("ADEvent 参数为空,type:" + this.f9816a);
        return null;
    }

    public int getType() {
        return this.f9816a;
    }

    public <T> T getParam(Class<T> cls) {
        return (T) getParam(0, cls);
    }
}
