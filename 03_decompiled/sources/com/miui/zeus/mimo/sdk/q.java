package com.miui.zeus.mimo.sdk;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.net.Uri;
import android.os.IBinder;
import com.google.android.exoplayer2.ExoPlayer;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.xiaomi.market.IAppDownloadManager;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public class q {
    public static final String e = ijiami_1011.s.s.s.d(new byte[]{67}, "23e8eb");
    public Context b;
    public IAppDownloadManager c;

    /* renamed from: a, reason: collision with root package name */
    public final Object f6840a = new Object();
    public final ServiceConnection d = new a();

    public class a implements ServiceConnection {
        public a() {
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            try {
                String str = q.e;
                m.a(str, ijiami_1011.s.s.s.d(new byte[]{3, 7, 83, 19, 94, 93, 50, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 87, 117, 13, 93, 95, 86, 2, 17, 87, 84}, "26b313"));
                synchronized (q.this.f6840a) {
                    q.this.c = IAppDownloadManager.Stub.asInterface(iBinder);
                    m.a(str, ijiami_1011.s.s.s.d(new byte[]{86, 13, 49, 87, 16, Ascii.DC2, 8, 6, 87, 115, 88, 8, 87, 6, 1, 70, 7, 0}, "9cb2bd"));
                    q.this.f6840a.notifyAll();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (q.this.f6840a) {
                q.this.c = null;
            }
        }
    }

    public q(Context context) {
        this.b = context;
    }

    public static String a(Uri uri, String str) {
        if (uri != null && uri.isHierarchical()) {
            try {
                return uri.getQueryParameter(str);
            } catch (Exception unused) {
            }
        }
        return "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (a() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r6.b.unbindService(r6.d);
        r6.c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (a() == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean b(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 17
            r1 = 0
            r2 = 21
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            if (r3 != 0) goto L93
            byte[] r0 = new byte[r0]
            r0 = {x0094: FILL_ARRAY_DATA , data: [21, 93, 20, 4, 75, 90, 0, 28, 98, 95, 68, 15, 71, 91, 13, 15, 4} // fill-array
            java.lang.String r3 = "32ba96"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r3)
            boolean r0 = r7.contains(r0)
            if (r0 == 0) goto L93
            r0 = 0
            java.lang.Object r3 = r6.f6840a     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            boolean r4 = r6.b()     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L63
            java.lang.String r4 = com.miui.zeus.mimo.sdk.q.e     // Catch: java.lang.Throwable -> L46
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L46
            r2 = {x00a2: FILL_ARRAY_DATA , data: [20, 86, 85, 87, 77, 70, 21, 10, 18, 67, 95, 9, 17, 19, 85, 87, 20, 16, 8, 0, 69} // fill-array     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "f3434f"
            java.lang.String r2 = ijiami_1011.s.s.s.d(r2, r5)     // Catch: java.lang.Throwable -> L46
            com.miui.zeus.mimo.sdk.m.a(r4, r2)     // Catch: java.lang.Throwable -> L46
            boolean r2 = com.miui.zeus.mimo.sdk.b.h(r8)     // Catch: java.lang.Throwable -> L46
            if (r2 == 0) goto L48
            com.xiaomi.market.IAppDownloadManager r2 = r6.c     // Catch: java.lang.Throwable -> L46
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L46
            r2.pauseByUriV2(r7, r8)     // Catch: java.lang.Throwable -> L46
            goto L51
        L46:
            r7 = move-exception
            goto L6b
        L48:
            com.xiaomi.market.IAppDownloadManager r8 = r6.c     // Catch: java.lang.Throwable -> L46
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L46
            r8.pauseByUri(r7)     // Catch: java.lang.Throwable -> L46
        L51:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            boolean r7 = r6.a()
            if (r7 == 0) goto L61
            android.content.Context r7 = r6.b
            android.content.ServiceConnection r8 = r6.d
            r7.unbindService(r8)
            r6.c = r0
        L61:
            r7 = 1
            return r7
        L63:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            boolean r7 = r6.a()
            if (r7 == 0) goto L93
            goto L79
        L6b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            throw r7     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
        L6d:
            r7 = move-exception
            goto L83
        L6f:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L6d
            boolean r7 = r6.a()
            if (r7 == 0) goto L93
        L79:
            android.content.Context r7 = r6.b
            android.content.ServiceConnection r8 = r6.d
            r7.unbindService(r8)
            r6.c = r0
            goto L93
        L83:
            boolean r8 = r6.a()
            if (r8 == 0) goto L92
            android.content.Context r8 = r6.b
            android.content.ServiceConnection r1 = r6.d
            r8.unbindService(r1)
            r6.c = r0
        L92:
            throw r7
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.q.b(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0068, code lost:
    
        if (a() != false) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0079, code lost:
    
        r7.b.unbindService(r7.d);
        r7.c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0077, code lost:
    
        if (a() == false) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(java.lang.String r8, java.lang.String r9) {
        /*
            r7 = this;
            r0 = 21
            r1 = 1
            r2 = 0
            boolean r3 = android.text.TextUtils.isEmpty(r8)
            if (r3 != 0) goto L93
            r3 = 17
            byte[] r3 = new byte[r3]
            r3 = {x0094: FILL_ARRAY_DATA , data: [16, 88, 23, 4, 22, 94, 0, 28, 98, 95, 68, 15, 66, 94, 14, 15, 89} // fill-array
            java.lang.String r4 = "67aad2"
            java.lang.String r3 = ijiami_1011.s.s.s.d(r3, r4)
            boolean r3 = r8.contains(r3)
            if (r3 == 0) goto L93
            r3 = 0
            java.lang.Object r4 = r7.f6840a     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            boolean r5 = r7.b()     // Catch: java.lang.Throwable -> L47
            if (r5 == 0) goto L63
            java.lang.String r5 = com.miui.zeus.mimo.sdk.q.e     // Catch: java.lang.Throwable -> L47
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L47
            r0 = {x00a2: FILL_ARRAY_DATA , data: [19, 1, 2, 81, 26, 22, 21, 10, 18, 67, 95, 9, 22, 68, 2, 81, 67, 64, 8, 0, 69} // fill-array     // Catch: java.lang.Throwable -> L47
            java.lang.String r6 = "adc5c6"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r6)     // Catch: java.lang.Throwable -> L47
            com.miui.zeus.mimo.sdk.m.a(r5, r0)     // Catch: java.lang.Throwable -> L47
            boolean r0 = com.miui.zeus.mimo.sdk.b.h(r9)     // Catch: java.lang.Throwable -> L47
            if (r0 == 0) goto L49
            com.xiaomi.market.IAppDownloadManager r0 = r7.c     // Catch: java.lang.Throwable -> L47
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L47
            r0.resumeByUriV2(r8, r9)     // Catch: java.lang.Throwable -> L47
            goto L52
        L47:
            r8 = move-exception
            goto L6b
        L49:
            com.xiaomi.market.IAppDownloadManager r9 = r7.c     // Catch: java.lang.Throwable -> L47
            android.net.Uri r8 = android.net.Uri.parse(r8)     // Catch: java.lang.Throwable -> L47
            r9.resumeByUri(r8)     // Catch: java.lang.Throwable -> L47
        L52:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            boolean r8 = r7.a()
            if (r8 == 0) goto L62
            android.content.Context r8 = r7.b
            android.content.ServiceConnection r9 = r7.d
            r8.unbindService(r9)
            r7.c = r3
        L62:
            return r1
        L63:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            boolean r8 = r7.a()
            if (r8 == 0) goto L93
            goto L79
        L6b:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L47
            throw r8     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
        L6d:
            r8 = move-exception
            goto L83
        L6f:
            r8 = move-exception
            r8.printStackTrace()     // Catch: java.lang.Throwable -> L6d
            boolean r8 = r7.a()
            if (r8 == 0) goto L93
        L79:
            android.content.Context r8 = r7.b
            android.content.ServiceConnection r9 = r7.d
            r8.unbindService(r9)
            r7.c = r3
            goto L93
        L83:
            boolean r9 = r7.a()
            if (r9 == 0) goto L92
            android.content.Context r9 = r7.b
            android.content.ServiceConnection r0 = r7.d
            r9.unbindService(r0)
            r7.c = r3
        L92:
            throw r8
        L93:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.q.c(java.lang.String, java.lang.String):boolean");
    }

    public final boolean a() {
        return a(this.b) && this.c != null;
    }

    public final boolean b() {
        if (this.c == null) {
            if (a(this.b)) {
                try {
                    Intent intent = new Intent();
                    intent.setAction(ijiami_1011.s.s.s.d(new byte[]{81, 89, 15, Ascii.ESC, 78, 90, 0, 10, 95, 89, Ascii.EM, 11, 83, 68, 9, 80, 66, Ascii.GS, Ascii.DC2, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 87, Ascii.CAN, 35, 69, 70, 119, 14, Ascii.DC2, 92, 92, 88, 7, 86, 101, 7, 71, SignedBytes.MAX_POWER_OF_TWO, 90, 2, 0}, "26b563"));
                    intent.setComponent(new ComponentName(ijiami_1011.s.s.s.d(new byte[]{6, 86, 14, Ascii.SYN, 76, 93, 0, 10, 95, 89, Ascii.EM, 11, 4, 75, 8, 93, SignedBytes.MAX_POWER_OF_TWO}, "e9c844"), ijiami_1011.s.s.s.d(new byte[]{91, 92, 11, 77, 74, 13, 0, 10, 95, 89, Ascii.EM, 11, 89, 65, 13, 6, 70, 74, 5, 4, 70, 81, Ascii.EM, 39, 72, 67, 34, 12, 69, 10, 13, 10, 83, 84, 100, 3, 74, 69, 15, 0, 87}, "83fc2d")));
                    this.b.bindService(intent, this.d, 1);
                } catch (Exception e2) {
                    m.c(e, ijiami_1011.s.s.s.d(new byte[]{87, 94, 77, 9, 81, Ascii.NAK, 15, 10, 70, 16, 85, 15, 90, 85, Ascii.CAN, 17, 93, 80, 65, Ascii.SYN, 87, 66, 65, 15, 87, 84, Ascii.SYN}, "418e55"), e2);
                }
            } else {
                m.a(e, ijiami_1011.s.s.s.d(new byte[]{66, 11, 80, 68, 87, 17, 8, Ascii.SYN, Ascii.DC2, 94, 88, 70, 87, 67, 70, 79, 65, 69, 4, 8, 115, 84, 100, 9, 90, Ascii.SYN, 65, 95, 93, 95, 65, 4, 66, SignedBytes.MAX_POWER_OF_TWO, Ascii.EM}, "6c5621"));
            }
        }
        if (a()) {
            return true;
        }
        this.f6840a.wait(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        return a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (a() != false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0079, code lost:
    
        r6.b.unbindService(r6.d);
        r6.c = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0077, code lost:
    
        if (a() == false) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 21
            r1 = 0
            boolean r2 = android.text.TextUtils.isEmpty(r7)
            if (r2 != 0) goto L93
            r2 = 17
            byte[] r2 = new byte[r2]
            r2 = {x0094: FILL_ARRAY_DATA , data: [71, 10, 67, 86, 19, 91, 0, 28, 98, 95, 68, 15, 21, 12, 90, 93, 92} // fill-array
            java.lang.String r3 = "ae53a7"
            java.lang.String r2 = ijiami_1011.s.s.s.d(r2, r3)
            boolean r2 = r7.contains(r2)
            if (r2 == 0) goto L93
            r2 = 0
            java.lang.Object r3 = r6.f6840a     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
            boolean r4 = r6.b()     // Catch: java.lang.Throwable -> L46
            if (r4 == 0) goto L63
            java.lang.String r4 = com.miui.zeus.mimo.sdk.q.e     // Catch: java.lang.Throwable -> L46
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L46
            r0 = {x00a2: FILL_ARRAY_DATA , data: [75, 92, 88, 81, 74, 66, 21, 10, 18, 67, 95, 9, 78, 25, 88, 81, 19, 20, 8, 0, 69} // fill-array     // Catch: java.lang.Throwable -> L46
            java.lang.String r5 = "99953b"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r5)     // Catch: java.lang.Throwable -> L46
            com.miui.zeus.mimo.sdk.m.a(r4, r0)     // Catch: java.lang.Throwable -> L46
            boolean r0 = com.miui.zeus.mimo.sdk.b.h(r8)     // Catch: java.lang.Throwable -> L46
            if (r0 == 0) goto L48
            com.xiaomi.market.IAppDownloadManager r0 = r6.c     // Catch: java.lang.Throwable -> L46
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L46
            r0.downloadByUriV2(r7, r8)     // Catch: java.lang.Throwable -> L46
            goto L51
        L46:
            r7 = move-exception
            goto L6b
        L48:
            com.xiaomi.market.IAppDownloadManager r8 = r6.c     // Catch: java.lang.Throwable -> L46
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Throwable -> L46
            r8.downloadByUri(r7)     // Catch: java.lang.Throwable -> L46
        L51:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            boolean r7 = r6.a()
            if (r7 == 0) goto L61
            android.content.Context r7 = r6.b
            android.content.ServiceConnection r8 = r6.d
            r7.unbindService(r8)
            r6.c = r2
        L61:
            r7 = 1
            return r7
        L63:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            boolean r7 = r6.a()
            if (r7 == 0) goto L93
            goto L79
        L6b:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L46
            throw r7     // Catch: java.lang.Throwable -> L6d java.lang.Exception -> L6f
        L6d:
            r7 = move-exception
            goto L83
        L6f:
            r7 = move-exception
            r7.printStackTrace()     // Catch: java.lang.Throwable -> L6d
            boolean r7 = r6.a()
            if (r7 == 0) goto L93
        L79:
            android.content.Context r7 = r6.b
            android.content.ServiceConnection r8 = r6.d
            r7.unbindService(r8)
            r6.c = r2
            goto L93
        L83:
            boolean r8 = r6.a()
            if (r8 == 0) goto L92
            android.content.Context r8 = r6.b
            android.content.ServiceConnection r0 = r6.d
            r8.unbindService(r0)
            r6.c = r2
        L92:
            throw r7
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.q.a(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0062 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r7) {
        /*
            r6 = this;
            r0 = 11
            r1 = 17
            r2 = 21
            boolean r3 = android.text.TextUtils.isEmpty(r7)
            r4 = 0
            if (r3 != 0) goto Lc5
            byte[] r1 = new byte[r1]
            r1 = {x00c6: FILL_ARRAY_DATA , data: [17, 13, 16, 81, 65, 94, 0, 28, 98, 95, 68, 15, 67, 11, 9, 90, 14} // fill-array
            java.lang.String r3 = "7bf432"
            java.lang.String r1 = ijiami_1011.s.s.s.d(r1, r3)
            boolean r1 = r7.contains(r1)
            if (r1 == 0) goto Lc5
            boolean r1 = r7.isEmpty()
            if (r1 != 0) goto L5a
            android.net.Uri r7 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L5a
            byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L5a
            r0 = {x00d4: FILL_ARRAY_DATA , data: [73, 89, 5, 94, 80, 3, 4, 43, 83, 93, 82} // fill-array     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = "98f51d"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r1)     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = a(r7, r0)     // Catch: java.lang.Exception -> L5a
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L4d
            r0 = 2
            byte[] r0 = new byte[r0]     // Catch: java.lang.Exception -> L5a
            r0 = {x00de: FILL_ARRAY_DATA , data: [90, 93} // fill-array     // Catch: java.lang.Exception -> L5a
            java.lang.String r1 = "393f61"
            java.lang.String r0 = ijiami_1011.s.s.s.d(r0, r1)     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = a(r7, r0)     // Catch: java.lang.Exception -> L5a
        L4d:
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Exception -> L5a
            if (r1 == 0) goto L5c
            java.lang.String r0 = com.miui.zeus.mimo.sdk.q.e     // Catch: java.lang.Exception -> L5a
            java.lang.String r0 = a(r7, r0)     // Catch: java.lang.Exception -> L5a
            goto L5c
        L5a:
            java.lang.String r0 = ""
        L5c:
            boolean r7 = android.text.TextUtils.isEmpty(r0)
            if (r7 == 0) goto L63
            return r4
        L63:
            r7 = 0
            java.lang.Object r1 = r6.f6840a     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
            boolean r3 = r6.b()     // Catch: java.lang.Throwable -> L89
            if (r3 == 0) goto L8b
            java.lang.String r3 = com.miui.zeus.mimo.sdk.q.e     // Catch: java.lang.Throwable -> L89
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L89
            r2 = {x00e4: FILL_ARRAY_DATA , data: [66, 86, 5, 0, 78, 21, 21, 10, 18, 67, 95, 9, 71, 19, 5, 0, 23, 67, 8, 0, 69} // fill-array     // Catch: java.lang.Throwable -> L89
            java.lang.String r5 = "03dd75"
            java.lang.String r2 = ijiami_1011.s.s.s.d(r2, r5)     // Catch: java.lang.Throwable -> L89
            com.miui.zeus.mimo.sdk.m.a(r3, r2)     // Catch: java.lang.Throwable -> L89
            com.xiaomi.market.IAppDownloadManager r2 = r6.c     // Catch: java.lang.Throwable -> L89
            android.content.Context r3 = r6.b     // Catch: java.lang.Throwable -> L89
            java.lang.String r3 = r3.getPackageName()     // Catch: java.lang.Throwable -> L89
            r2.cancel(r0, r3)     // Catch: java.lang.Throwable -> L89
            goto L8b
        L89:
            r0 = move-exception
            goto L9d
        L8b:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L89
            boolean r0 = r6.a()
            if (r0 == 0) goto L9b
            android.content.Context r0 = r6.b
            android.content.ServiceConnection r1 = r6.d
            r0.unbindService(r1)
            r6.c = r7
        L9b:
            r7 = 1
            return r7
        L9d:
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L89
            throw r0     // Catch: java.lang.Throwable -> L9f java.lang.Exception -> La1
        L9f:
            r0 = move-exception
            goto Lb5
        La1:
            r0 = move-exception
            r0.printStackTrace()     // Catch: java.lang.Throwable -> L9f
            boolean r0 = r6.a()
            if (r0 == 0) goto Lc5
            android.content.Context r0 = r6.b
            android.content.ServiceConnection r1 = r6.d
            r0.unbindService(r1)
            r6.c = r7
            goto Lc5
        Lb5:
            boolean r1 = r6.a()
            if (r1 == 0) goto Lc4
            android.content.Context r1 = r6.b
            android.content.ServiceConnection r2 = r6.d
            r1.unbindService(r2)
            r6.c = r7
        Lc4:
            throw r0
        Lc5:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.miui.zeus.mimo.sdk.q.a(java.lang.String):boolean");
    }

    public final boolean a(Context context) {
        try {
            Intent intent = new Intent();
            intent.setAction(ijiami_1011.s.s.s.d(new byte[]{85, 90, 90, Ascii.SYN, 75, 94, 0, 10, 95, 89, Ascii.EM, 11, 87, 71, 92, 93, 71, Ascii.EM, Ascii.DC2, 0, SignedBytes.MAX_POWER_OF_TWO, 70, 94, 5, 83, Ascii.ESC, 118, 72, 67, 115, 14, Ascii.DC2, 92, 92, 88, 7, 82, 102, 82, 74, 69, 94, 2, 0}, "657837"));
            intent.setComponent(new ComponentName(ijiami_1011.s.s.s.d(new byte[]{0, 10, 9, Ascii.US, Ascii.FS, 93, 0, 10, 95, 89, Ascii.EM, 11, 2, Ascii.ETB, 15, 84, 16}, "ced1d4"), ijiami_1011.s.s.s.d(new byte[]{86, 92, 89, Ascii.SYN, 65, 90, 0, 10, 95, 89, Ascii.EM, 11, 84, 65, 95, 93, 77, Ascii.GS, 5, 4, 70, 81, Ascii.EM, 39, 69, 67, 112, 87, 78, 93, 13, 10, 83, 84, 100, 3, 71, 69, 93, 91, 92}, "534893")));
            if (context != null && context.getPackageManager() != null) {
                if (!context.getPackageManager().queryIntentServices(intent, 0).isEmpty()) {
                    return true;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }
}
