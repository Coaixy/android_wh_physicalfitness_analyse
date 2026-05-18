package com.byazt.jg;

import com.tencent.smtt.sdk.TbsListener;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

@com.byazt.od.st(st = {0, 1, 742, TbsListener.ErrorCode.DOWNLOAD_REDIRECT_EMPTY})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public final class eb extends RuntimeException {
    public static final Method st;
    public IOException ix;

    static {
        Method method;
        try {
            method = Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class);
        } catch (Exception unused) {
            method = null;
        }
        st = method;
    }

    public eb(IOException iOException) {
        super(iOException);
        this.ix = iOException;
    }

    public IOException st() {
        return this.ix;
    }

    public void st(IOException iOException) {
        st(iOException, this.ix);
        this.ix = iOException;
    }

    private void st(IOException iOException, IOException iOException2) {
        Method method = st;
        if (method != null) {
            try {
                method.invoke(iOException, iOException2);
            } catch (IllegalAccessException | InvocationTargetException unused) {
            }
        }
    }
}
