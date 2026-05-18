package com.miui.zeus.mimo.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.util.Log;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.miui.zeus.mimo.sdk.feedback.DislikeManagerV2;
import com.xiaomi.ad.feedback.IAdFeedbackService;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.FutureTask;
import kotlin.io.encoding.Base64;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class r8<T, S extends IInterface> extends FutureTask<T> implements ServiceConnection {
    public static final Map<Class, IInterface> f = new ConcurrentHashMap();

    /* renamed from: a, reason: collision with root package name */
    public Context f6859a;
    public T b;
    public S c;
    public Class<S> d;
    public long e;

    public class a implements Callable<T> {
        @Override // java.util.concurrent.Callable
        public T call() {
            throw new IllegalStateException(ijiami_1011.s.s.s.d(new byte[]{Ascii.NAK, 14, 88, 74, 70, 65, 9, 10, 71, 92, 83, 70, 15, 3, 71, 92, Ascii.DC4, Ascii.DC2, 3, 0, Ascii.DC2, 83, 86, 10, 13, 3, 85}, "af19f2"));
        }
    }

    public class b extends x8 {
        public final /* synthetic */ IBinder c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(String str, String str2, IBinder iBinder) {
            super(str, str2);
            this.c = iBinder;
        }

        @Override // com.miui.zeus.mimo.sdk.x8
        public void a() {
            if (r8.a(r8.this, this.c)) {
                r8 r8Var = r8.this;
                r8.a(r8Var, (IInterface) r8Var.c);
                r8Var.b = null;
                r8 r8Var2 = r8.this;
                r8Var2.set(r8Var2.b);
                r8 r8Var3 = r8.this;
                r8Var3.getClass();
                new s8(r8Var3, ijiami_1011.s.s.s.d(new byte[]{52, 1, 15, 87, 76, 6, 44, 0, 70, 88, 88, 2, 47, 10, Ascii.DC4, 87, 83, 6, 19}, "fdb88c"), ijiami_1011.s.s.s.d(new byte[]{54, 94, 6, 10, 90, 7, 65, Ascii.SYN, 87, 66, 65, 15, 0, 85, 68, 6, 76, 0, 4, Ascii.NAK, 70, 89, 88, 8}, "c0dc4c")).run();
            }
        }
    }

    public r8(Context context, Class<S> cls) {
        super(new a());
        this.f6859a = context;
        this.d = cls;
        m.d(ijiami_1011.s.s.s.d(new byte[]{101, 3, 88, 9, SignedBytes.MAX_POWER_OF_TWO, 93, 44, 0, 70, 88, 88, 2, 126, 8, 67, 9, 95, 93, 19}, "7f5f48"), ijiami_1011.s.s.s.d(new byte[]{98, 125, 120, 69, 95, 7, 65}, "001e0a") + this.d.getPackage().toString() + this.d);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        o8.h.execute(new b(ijiami_1011.s.s.s.d(new byte[]{101, 83, 89, 86, Ascii.ETB, 1, 44, 0, 70, 88, 88, 2, 126, 88, 66, 86, 8, 1, 19}, "7649cd"), ijiami_1011.s.s.s.d(new byte[]{86, 13, 99, 6, 66, Ascii.ETB, 8, 6, 87, 115, 88, 8, 87, 6, 83, Ascii.ETB, 85, 5, 65, 0, 74, 83, 82, Ascii.SYN, 77, 10, 95, 13}, "9c0c0a"), iBinder));
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
    }

    public static boolean a(r8 r8Var, IBinder iBinder) {
        r8Var.getClass();
        try {
            m.d(ijiami_1011.s.s.s.d(new byte[]{107, 1, 9, 95, Ascii.NAK, 0, 44, 0, 70, 88, 88, 2, 112, 10, Ascii.DC2, 95, 10, 0, 19}, "9dd0ae"), r8Var.d.getCanonicalName());
            r8Var.c = (S) Class.forName(r8Var.d.getCanonicalName() + ijiami_1011.s.s.s.d(new byte[]{19, 49, SignedBytes.MAX_POWER_OF_TWO, 16, 91}, "7b4e9a")).getDeclaredMethod(ijiami_1011.s.s.s.d(new byte[]{5, 69, 124, 15, Ascii.ETB, 0, 19, 3, 83, 83, 82}, "d65ace"), IBinder.class).invoke(null, iBinder);
            m.d(ijiami_1011.s.s.s.d(new byte[]{96, 3, 9, 12, Ascii.ETB, 4, 44, 0, 70, 88, 88, 2, 123, 8, Ascii.DC2, 12, 8, 4, 19}, "2fdcca"), ijiami_1011.s.s.s.d(new byte[]{102, 7, 67, 67, 80, 1, 4, 62}, "5b159b") + r8Var.d + ijiami_1011.s.s.s.d(new byte[]{Ascii.EM, 68}, "5ddef8") + iBinder + ijiami_1011.s.s.s.d(new byte[]{100, 70, 90, 11, 91, 89, 4, 6, 70, 85, 83, 71}, "9f9d57"));
            return true;
        } catch (Exception e) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{49, 3, 90, 92, Ascii.NAK, 80, 44, 0, 70, 88, 88, 2, 42, 8, 65, 92, 10, 80, 19}, "cf73a5"), ijiami_1011.s.s.s.d(new byte[]{122, 81, Ascii.ETB, 77, 66, 86, 8, 11, 86, 85, 69, 70, 92, 72, 7, 92, Ascii.DC2, SignedBytes.MAX_POWER_OF_TWO, 8, 10, 92, 16}, "90d9b4") + r8Var.d, e);
            return false;
        }
    }

    public static Object a(r8 r8Var, IInterface iInterface) {
        r8Var.getClass();
        try {
            DislikeManagerV2.a aVar = (DislikeManagerV2.a) r8Var;
            try {
                ((IAdFeedbackService) iInterface).showFeedbackWindowAndTrackResult(aVar.g, aVar.h, aVar.i, aVar.j);
            } catch (Exception e) {
                Log.e(ijiami_1011.s.s.s.d(new byte[]{117, 13, 66, 14, 94, 92, 4, 40, 83, 94, 86, 1, 84, Ascii.SYN, 103, 80}, "1d1b77"), ijiami_1011.s.s.s.d(new byte[]{67, 91, 93, 70, 119, 88, Ascii.DC2, 9, 91, 91, 82, 49, 89, 93, 86, 94, 68, 66, 91, 69}, "032131"), e);
            }
        } catch (Exception e2) {
            m.b(ijiami_1011.s.s.s.d(new byte[]{55, 3, 91, 14, Ascii.ETB, 6, 44, 0, 70, 88, 88, 2, 44, 8, SignedBytes.MAX_POWER_OF_TWO, 14, 8, 6, 19}, "ef6acc"), ijiami_1011.s.s.s.d(new byte[]{95, 86, 68, 93, 89, 0, 40, 11, 70, 85, 69, 8, 87, 84, Ascii.DC2, 119, 74, 6, 4, Ascii.NAK, 70, 89, 88, 8, Ascii.SYN}, "68222e") + r8Var.d, e2);
        }
        m.d(ijiami_1011.s.s.s.d(new byte[]{97, 82, 91, 12, Ascii.SYN, 93, 44, 0, 70, 88, 88, 2, 122, 89, SignedBytes.MAX_POWER_OF_TWO, 12, 9, 93, 19}, "376cb8"), ijiami_1011.s.s.s.d(new byte[]{Base64.padSymbol, 102, 117, 124, 43, 86, 15, 12, 70, 95, 69, 59, 70}, "f485f9") + r8Var.d + ijiami_1011.s.s.s.d(new byte[]{17, 67, 85, 10, 7, 71, 65}, "174ab4") + (System.currentTimeMillis() - r8Var.e) + ijiami_1011.s.s.s.d(new byte[]{90, 65}, "72276e"));
        return null;
    }
}
