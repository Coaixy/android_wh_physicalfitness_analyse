package com.zx.a.I8b7;

import android.text.TextUtils;
import com.zx.sdk.api.ZXIDChangedListener;
import java.util.LinkedList;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class p3 implements Runnable {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f12693a;
    public final /* synthetic */ ZXIDChangedListener b;

    public p3(i3 i3Var, String str, ZXIDChangedListener zXIDChangedListener) {
        this.f12693a = str;
        this.b = zXIDChangedListener;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            s3 a2 = i3.a();
            String str = this.f12693a;
            ZXIDChangedListener zXIDChangedListener = this.b;
            b3 b3Var = a2.c;
            b3Var.getClass();
            if (TextUtils.isEmpty(str)) {
                return;
            }
            LinkedList<ZXIDChangedListener> linkedList = b3Var.f12615a.get(str);
            if (linkedList == null) {
                linkedList = new LinkedList<>();
            }
            linkedList.add(zXIDChangedListener);
            b3Var.f12615a.put(str, linkedList);
        } catch (Throwable th) {
            r3.a(th, q3.a("ZXManager.allowPermissionDialog failed: "));
        }
    }
}
