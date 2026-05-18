package com.bun.miitmdid;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public interface o0 extends IInterface {

    public static abstract class a extends Binder implements o0 {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int f3775a = 0;

        /* renamed from: com.bun.miitmdid.o0$a$a, reason: collision with other inner class name */
        public static class C0100a implements o0 {

            /* renamed from: a, reason: collision with root package name */
            public IBinder f3776a;

            public C0100a(IBinder iBinder) {
                this.f3776a = iBinder;
            }

            @Override // com.bun.miitmdid.o0
            public native void a(n0 n0Var);

            @Override // android.os.IInterface
            public native IBinder asBinder();

            @Override // com.bun.miitmdid.o0
            public native void b(n0 n0Var);
        }
    }

    void a(n0 n0Var);

    void b(n0 n0Var);
}
