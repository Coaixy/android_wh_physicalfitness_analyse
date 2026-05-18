package com.heytap.msp.ipc.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import com.heytap.msp.ipc.annotation.IPCType;
import com.heytap.msp.ipc.common.exception.IPCBridgeException;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class d extends g {

    /* renamed from: a, reason: collision with root package name */
    final ReentrantLock f4834a;
    int b;
    int c;
    private String d;

    public d(Context context, com.heytap.msp.ipc.annotation.b bVar, Bundle bundle) {
        this(context, h.a(bVar), bVar.b(), bundle);
    }

    @Override // com.heytap.msp.ipc.a.g
    public String a() {
        return this.d;
    }

    @Override // com.heytap.msp.ipc.a.g
    public String b() {
        return this.d;
    }

    @Override // com.heytap.msp.ipc.a.g
    public IPCType c() {
        return IPCType.ACTIVITY;
    }

    public d(Context context, List<l> list, String str, Bundle bundle) {
        super(list);
        this.f4834a = new ReentrantLock(true);
        this.b = 5000;
        this.c = 65244;
        this.h = context;
        this.j = bundle;
        this.d = str;
    }

    public void a(int i, Object... objArr) throws IPCBridgeException {
        Object[] objArr2;
        Activity activity = null;
        Object[] objArr3 = null;
        if (objArr == null || objArr.length <= 0) {
            objArr2 = null;
        } else {
            Object obj = objArr[0];
            Activity activity2 = obj instanceof Activity ? (Activity) obj : null;
            if (objArr.length > 1) {
                objArr3 = new Object[objArr.length - 1];
                System.arraycopy(objArr, 1, objArr3, 0, objArr.length - 1);
            }
            objArr2 = objArr3;
            activity = activity2;
        }
        a(activity, a(), i, objArr2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:3|(3:6|(1:12)(3:8|9|10)|4)|13|14|15|16|(3:21|22|(4:24|(1:26)|27|28)(2:29|30))|32|33|34|22|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00da, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00db, code lost:
    
        r3 = r2;
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00de, code lost:
    
        com.heytap.msp.ipc.a.j.a("BaseActivityClient", "lock", r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e3, code lost:
    
        r8.f4834a.unlock();
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ef, code lost:
    
        r2 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00e9, code lost:
    
        r2 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00ea, code lost:
    
        com.heytap.msp.ipc.a.j.a("BaseActivityClient", "unlock", r2);
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x012a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(android.app.Activity r9, java.lang.String r10, int r11, java.lang.Object... r12) throws com.heytap.msp.ipc.common.exception.IPCBridgeException {
        /*
            Method dump skipped, instructions count: 320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.ipc.a.d.a(android.app.Activity, java.lang.String, int, java.lang.Object[]):void");
    }
}
