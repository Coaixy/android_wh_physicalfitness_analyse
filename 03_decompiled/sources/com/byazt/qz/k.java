package com.byazt.qz;

import android.webkit.JavascriptInterface;
import com.byazt.se.c;
import java.lang.ref.WeakReference;

@com.byazt.od.st(st = {0, 1, 1546, 44})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class k {
    public WeakReference<c> st;

    public k(c cVar) {
        this.st = new WeakReference<>(cVar);
    }

    @JavascriptInterface
    public void invokeMethod(String str) {
        WeakReference<c> weakReference = this.st;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        this.st.get().invokeMethod(str);
    }

    public void st(c cVar) {
        this.st = new WeakReference<>(cVar);
    }
}
