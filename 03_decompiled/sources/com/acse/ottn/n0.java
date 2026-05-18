package com.acse.ottn;

import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static n0 f2065a;

    public class a extends CountDownTimer {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ d f2066a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(long j, long j2, d dVar) {
            super(j, j2);
            this.f2066a = dVar;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            this.f2066a.a();
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            this.f2066a.a(j);
        }
    }

    public class b extends TimerTask {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int[] f2067a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ d d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.d.a();
            }
        }

        /* renamed from: com.acse.ottn.n0$b$b, reason: collision with other inner class name */
        public class RunnableC0066b implements Runnable {
            public RunnableC0066b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.d.a(r0.c - r0.f2067a[0]);
            }
        }

        public b(int[] iArr, int i, int i2, d dVar) {
            this.f2067a = iArr;
            this.b = i;
            this.c = i2;
            this.d = dVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (l0.h) {
                cancel();
            } else {
                l0.h = false;
            }
            int[] iArr = this.f2067a;
            int i = iArr[0] + this.b;
            iArr[0] = i;
            if (i < this.c) {
                new Handler(Looper.getMainLooper()).postDelayed(new RunnableC0066b(), 0L);
            } else {
                cancel();
                new Handler(Looper.getMainLooper()).postDelayed(new a(), 0L);
            }
        }
    }

    public class c extends TimerTask {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ int[] f2070a;
        public final /* synthetic */ int b;
        public final /* synthetic */ int c;
        public final /* synthetic */ d d;

        public class a implements Runnable {
            public a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.d.a();
            }
        }

        public class b implements Runnable {
            public b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                c.this.d.a(r0.c - r0.f2070a[0]);
            }
        }

        public c(int[] iArr, int i, int i2, d dVar) {
            this.f2070a = iArr;
            this.b = i;
            this.c = i2;
            this.d = dVar;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            int[] iArr = this.f2070a;
            int i = iArr[0] + this.b;
            iArr[0] = i;
            if (i < this.c) {
                new Handler(Looper.getMainLooper()).postDelayed(new b(), 0L);
            } else {
                cancel();
                new Handler(Looper.getMainLooper()).postDelayed(new a(), 0L);
            }
        }
    }

    public interface d {
        void a();

        void a(long j);
    }

    public static n0 a() {
        if (f2065a == null) {
            synchronized (n0.class) {
                try {
                    if (f2065a == null) {
                        f2065a = new n0();
                    }
                } finally {
                }
            }
        }
        return f2065a;
    }

    public TimerTask b(int i, int i2, d dVar) {
        l0.h = false;
        b bVar = new b(new int[]{0}, i2, i, dVar);
        new Timer().scheduleAtFixedRate(bVar, 0L, i2);
        return bVar;
    }

    public Timer c(int i, int i2, d dVar) {
        c cVar = new c(new int[]{0}, i2, i, dVar);
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(cVar, 0L, i2);
        return timer;
    }

    public CountDownTimer a(int i, int i2, d dVar) {
        return new a(i, i2, dVar);
    }
}
