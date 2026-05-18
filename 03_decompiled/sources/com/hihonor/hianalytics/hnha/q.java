package com.hihonor.hianalytics.hnha;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.hihonor.hianalytics.util.SystemUtils;
import com.hihonor.secure.android.common.enc2.ODS;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes5.dex */
class q {

    /* renamed from: a, reason: collision with root package name */
    private String f5114a = null;
    private String b = null;
    private String c = null;
    private long d = 0;
    private ODS e = null;
    private String f = null;
    private String g = null;

    @Nullable
    public synchronized Pair<String, String> a(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            if (SystemUtils.o()) {
                j2.g("NetEncryptor", "getNetHMacShaKeyPair plainVersionWithAppId=" + str + ",requestId=" + str2);
                return null;
            }
            if (TextUtils.isEmpty(this.f)) {
                this.f = com.hihonor.hianalytics.util.f.a("hianalytics_wbewk321");
            }
            if (TextUtils.isEmpty(this.f)) {
                j2.g("NetEncryptor", "getNetHMacShaKeyPair illegalWhiteBoxKeyWithAppId=" + str + ",requestId=" + str2);
                return null;
            }
            try {
                if (TextUtils.isEmpty(this.g)) {
                    if (this.e == null) {
                        this.e = new ODS();
                    }
                    this.g = this.e.getDeviceInfoHash(SystemUtils.getContext());
                }
                if (TextUtils.isEmpty(this.g)) {
                    j2.g("NetEncryptor", "getNetHMacShaKeyPair illegalDeviceInfoHashWithAppId=" + str + ",requestId=" + str2);
                    return null;
                }
                String akInfo = this.e.getAkInfo(str + '|' + str2 + '|' + this.g, this.f);
                if (TextUtils.isEmpty(akInfo)) {
                    j2.g("NetEncryptor", "getNetHMacShaKeyPair illegalEncryptKeyWithAppId=" + str + ",requestId=" + str2);
                    return null;
                }
                j2.a("NetEncryptor", "getNetHMacShaKeyPair appId=" + str + ",requestId=" + str2 + ",deviceInfoHash=" + this.g + ",key=" + akInfo);
                return Pair.create(akInfo, this.g);
            } catch (Throwable th) {
                j2.g("NetEncryptor", "getNetHMacShaKeyPair failByExceptionAppId=" + str + ",requestId=" + str2 + ",e=" + SystemUtils.getDesensitizedException(th));
                return null;
            }
        }
        j2.g("NetEncryptor", "getNetHMacShaKeyPair illegalAppId=" + str + ",requestId=" + str2);
        return null;
    }

    @NonNull
    public synchronized Pair<String, String> b() {
        a();
        return Pair.create(this.b, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x004a, code lost:
    
        if ((r0 - r2) <= com.heytap.mcssdk.constant.a.g) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void a() {
        /*
            r6 = this;
            monitor-enter(r6)
            boolean r0 = com.hihonor.hianalytics.util.SystemUtils.o()     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L9
            monitor-exit(r6)
            return
        L9:
            java.lang.String r0 = r6.f5114a     // Catch: java.lang.Throwable -> L1a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L1d
            java.lang.String r0 = "hianalytics_njjn123"
            java.lang.String r0 = com.hihonor.hianalytics.util.f.a(r0)     // Catch: java.lang.Throwable -> L1a
            r6.f5114a = r0     // Catch: java.lang.Throwable -> L1a
            goto L1d
        L1a:
            r0 = move-exception
            goto L93
        L1d:
            java.lang.String r0 = r6.f5114a     // Catch: java.lang.Throwable -> L1a
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch: java.lang.Throwable -> L1a
            if (r0 == 0) goto L27
            monitor-exit(r6)
            return
        L27:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r2 = r6.b     // Catch: java.lang.Throwable -> L1a
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L1a
            if (r2 != 0) goto L4c
            java.lang.String r2 = r6.c     // Catch: java.lang.Throwable -> L1a
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L1a
            if (r2 != 0) goto L4c
            long r2 = r6.d     // Catch: java.lang.Throwable -> L1a
            r4 = 0
            int r4 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r4 <= 0) goto L4c
            long r2 = r0 - r2
            r4 = 43200000(0x2932e00, double:2.1343636E-316)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L69
        L4c:
            java.lang.String r2 = com.hihonor.hianalytics.hnha.w1.b()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = r6.f5114a     // Catch: java.lang.Throwable -> L1a
            java.lang.String r3 = com.hihonor.hianalytics.hnha.x1.a(r3, r2)     // Catch: java.lang.Throwable -> L1a
            boolean r4 = android.text.TextUtils.isEmpty(r2)     // Catch: java.lang.Throwable -> L1a
            if (r4 != 0) goto L6b
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L1a
            if (r4 == 0) goto L63
            goto L6b
        L63:
            r6.b = r2     // Catch: java.lang.Throwable -> L1a
            r6.c = r3     // Catch: java.lang.Throwable -> L1a
            r6.d = r0     // Catch: java.lang.Throwable -> L1a
        L69:
            monitor-exit(r6)
            return
        L6b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1a
            r0.<init>()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "checkRefreshNetKey illegalNewKey="
            r0.append(r1)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = com.hihonor.hianalytics.util.SystemUtils.a(r2)     // Catch: java.lang.Throwable -> L1a
            r0.append(r1)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = ",newCipherKey="
            r0.append(r1)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = com.hihonor.hianalytics.util.SystemUtils.a(r3)     // Catch: java.lang.Throwable -> L1a
            r0.append(r1)     // Catch: java.lang.Throwable -> L1a
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L1a
            java.lang.String r1 = "NetEncryptor"
            com.hihonor.hianalytics.hnha.j2.g(r1, r0)     // Catch: java.lang.Throwable -> L1a
            monitor-exit(r6)
            return
        L93:
            monitor-exit(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.hihonor.hianalytics.hnha.q.a():void");
    }
}
