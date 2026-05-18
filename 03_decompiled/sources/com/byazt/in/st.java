package com.byazt.in;

import com.byazt.flx.eb;
import java.util.concurrent.CountDownLatch;

@com.byazt.od.st(st = {0, 1, 1602, 16})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class st {
    public final CountDownLatch ix;
    public Throwable st;

    /* renamed from: com.byazt.in.st$st, reason: collision with other inner class name */
    public interface InterfaceC0190st {
        void st() throws Throwable;
    }

    private st(boolean z, InterfaceC0190st[] interfaceC0190stArr) {
        this.ix = new CountDownLatch(interfaceC0190stArr.length);
        for (final InterfaceC0190st interfaceC0190st : interfaceC0190stArr) {
            eb.st(new Runnable() { // from class: com.byazt.in.st.1
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        interfaceC0190st.st();
                    } catch (Throwable th) {
                        st.this.st = th;
                    }
                    st.this.ix.countDown();
                }
            }, z);
        }
    }

    public static void st(boolean z, InterfaceC0190st... interfaceC0190stArr) throws Throwable {
        new st(z, interfaceC0190stArr).st();
    }

    private void st() throws Throwable {
        try {
            this.ix.await();
            Throwable th = this.st;
            if (th != null) {
                throw th;
            }
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
