package com.miui.zeus.mimo.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.auth.aidl.ICheckIDService;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class i9<T, S extends IInterface> extends FutureTask<T> implements ServiceConnection {
    public static final Map<Class, IInterface> f = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public Context f6742a;
    public T b;
    public S c;
    public Class<S> d;
    public long e;

    public class a extends l9 {
        public final /* synthetic */ IBinder c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(String str, String str2, IBinder iBinder) {
            super(str, str2);
            this.c = iBinder;
        }

        @Override // com.miui.zeus.mimo.sdk.l9
        public void a() {
            if (i9.a(i9.this, this.c)) {
                i9 i9Var = i9.this;
                i9Var.b = (T) i9Var.a(i9Var.c);
                i9 i9Var2 = i9.this;
                i9Var2.set(i9Var2.b);
                i9 i9Var3 = i9.this;
                i9Var3.getClass();
                new j9(i9Var3, ijiami_1011.s.s.s.d(new byte[]{97, Ascii.ESC, 66, Ascii.NAK, 81, 84, 50, 1, 89, Ascii.GS, 101, 3, 95, 13, 69, 4, 121, 92, Ascii.NAK, 13, 93, 84, 126, 8, 68, 13, 90, 4, 70}, "2b1a49"), ijiami_1011.s.s.s.d(new byte[]{51, 12, 4, 88, 95, 82, 65, Ascii.SYN, 87, 66, 65, 15, 5, 7, 70, 84, 73, 85, 4, Ascii.NAK, 70, 89, 88, 8}, "fbf116")).run();
            }
        }
    }

    public i9(Context context, Class<S> cls) {
        super(i9$$Lambda$1.instance);
        this.f6742a = context;
        this.d = cls;
        ijiami_1011.s.s.s.d(new byte[]{103, 43, 124, 70, 11, 81, 65}, "5f5fd7");
        this.d.getPackage().toString();
        Objects.toString(this.d);
    }

    public static /* synthetic */ Object a() {
        throw new IllegalStateException(ijiami_1011.s.s.s.d(new byte[]{SignedBytes.MAX_POWER_OF_TWO, 88, 8, 66, 69, SignedBytes.MAX_POWER_OF_TWO, 9, 10, 71, 92, 83, 70, 90, 85, Ascii.ETB, 84, Ascii.ETB, 19, 3, 0, Ascii.DC2, 83, 86, 10, 88, 85, 5}, "40a1e3"));
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        k9.e.execute(new a(ijiami_1011.s.s.s.d(new byte[]{55, Ascii.CAN, 70, SignedBytes.MAX_POWER_OF_TWO, 0, 93, 50, 1, 89, Ascii.GS, 101, 3, 9, 14, 65, 81, 40, 85, Ascii.NAK, 13, 93, 84, 126, 8, Ascii.DC2, 14, 94, 81, Ascii.ETB}, "da54e0"), ijiami_1011.s.s.s.d(new byte[]{13, 89, 106, 7, 19, 16, 8, 6, 87, 115, 88, 8, 12, 82, 90, Ascii.SYN, 4, 2, 65, 0, 74, 83, 82, Ascii.SYN, Ascii.SYN, 94, 86, 12}, "b79baf"), iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public static boolean a(i9 i9Var, IBinder iBinder) {
        i9Var.getClass();
        try {
            i9Var.d.getCanonicalName();
            i9Var.c = (S) Class.forName(i9Var.d.getCanonicalName() + ijiami_1011.s.s.s.d(new byte[]{65, 53, Ascii.DC2, Ascii.DC4, 81}, "effa39")).getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{4, 75, 121, 89, 77, 83, 19, 3, 83, 83, 82}, "e80796"), IBinder.class).invoke(null, iBinder);
            ijiami_1011.s.s.s.d(new byte[]{49, 3, 19, Ascii.DC2, 80, 87, 4, 62}, "bfad94");
            Objects.toString(i9Var.d);
            ijiami_1011.s.s.s.d(new byte[]{78, Ascii.DC2}, "b25041");
            Objects.toString(iBinder);
            ijiami_1011.s.s.s.d(new byte[]{108, 66, 1, 94, 8, 91, 4, 6, 70, 85, 83, 71}, "1bb1f5");
            return true;
        } catch (Exception e) {
            h9.a(ijiami_1011.s.s.s.d(new byte[]{53, 26, Ascii.SYN, Ascii.NAK, 80, 14, 50, 1, 89, Ascii.GS, 101, 3, 11, 12, 17, 4, 120, 6, Ascii.NAK, 13, 93, 84, 126, 8, 16, 12, 14, 4, 71}, "fcea5c"), ijiami_1011.s.s.s.d(new byte[]{123, 81, 68, 76, Ascii.ETB, 84, 8, 11, 86, 85, 69, 70, 93, 72, 84, 93, 71, 66, 8, 10, 92, 16}, "807876") + i9Var.d, e);
            return false;
        }
    }

    public final T a(S s) {
        T t;
        try {
            f fVar = (f) this;
            ((ICheckIDService) s).checkID(fVar.g, fVar.h);
            t = (T) Boolean.TRUE;
        } catch (Exception e) {
            h9.a(ijiami_1011.s.s.s.d(new byte[]{55, Ascii.GS, 16, 77, 7, 84, 50, 1, 89, Ascii.GS, 101, 3, 9, 11, Ascii.ETB, 92, 47, 92, Ascii.NAK, 13, 93, 84, 126, 8, Ascii.DC2, 11, 8, 92, 16}, "ddc9b9"), ijiami_1011.s.s.s.d(new byte[]{81, 95, 65, 94, 83, 3, 40, 11, 70, 85, 69, 8, 89, 93, Ascii.ETB, 116, SignedBytes.MAX_POWER_OF_TWO, 5, 4, Ascii.NAK, 70, 89, 88, 8, Ascii.CAN}, "81718f") + this.d, e);
            t = null;
        }
        ijiami_1011.s.s.s.d(new byte[]{106, 107, 120, 124, 44, 91, 15, 12, 70, 95, 69, 59, 17}, "1955a4");
        Objects.toString(this.d);
        ijiami_1011.s.s.s.d(new byte[]{Ascii.SYN, 68, 0, 82, 3, 75, 65}, "60a9f8");
        System.currentTimeMillis();
        ijiami_1011.s.s.s.d(new byte[]{12, SignedBytes.MAX_POWER_OF_TWO}, "a36986");
        return t;
    }
}
