package com.bykv.vk.component.ttvideo.mediakit.net;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class AVMDLDNSParserBridge implements AVMDLDNSParserListener {
    private static final String TAG = "AVMDLDNSParserBridge";
    private static boolean v2Usable = true;
    public String host;
    String ipList = null;
    boolean isFinish = false;
    private Lock lock = new ReentrantLock();
    private long handle = 0;

    private static native void _notifyParserResult(long j, String str, String str2, long j2, String str3);

    private static native void _notifyParserResultV2(long j, String str, String str2, long j2, String str3, int i);

    /* JADX WARN: Removed duplicated region for block: B:22:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parserResult(long r12, java.lang.String r14, int r15) {
        /*
            r11 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r14)
            if (r0 == 0) goto L8
            r12 = -1
            return r12
        L8:
            java.util.concurrent.locks.Lock r0 = r11.lock
            r0.lock()
            r11.handle = r12
            r12 = 1
            r13 = 0
            r0 = 0
            r11.host = r14     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            com.bykv.vk.component.ttvideo.mediakit.net.IPCache r1 = com.bykv.vk.component.ttvideo.mediakit.net.IPCache.getInstance()     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSInfo r1 = r1.get(r14)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            if (r1 == 0) goto L77
            java.lang.String r2 = r1.mIpList     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            r11.ipList = r2     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            long r2 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            java.lang.String r4 = "get result from cache expiredT:%d curT:%d "
            long r5 = r1.mExpiredTime     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            java.lang.Long r5 = java.lang.Long.valueOf(r5)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            java.lang.Long r6 = java.lang.Long.valueOf(r2)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            java.lang.String.format(r4, r5)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            long r4 = r1.mExpiredTime     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 > 0) goto L4d
            java.lang.String r2 = "cache has expired need try call but not need listener"
            java.lang.Object[] r3 = new java.lang.Object[r13]     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            java.lang.String.format(r2, r3)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L4b
            r2 = r12
            goto L4e
        L48:
            r12 = move-exception
            goto Laa
        L4b:
            r15 = move-exception
            goto L7e
        L4d:
            r2 = r13
        L4e:
            long r3 = r11.handle     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            r5 = 0
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 == 0) goto L74
            if (r15 != r12) goto L67
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r13     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            java.lang.String r6 = r11.ipList     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            long r7 = r1.mExpiredTime     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            r9 = 0
            r5 = r14
            _notifyParserResult(r3, r5, r6, r7, r9)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            goto L74
        L64:
            r15 = move-exception
            r12 = r2
            goto L7e
        L67:
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r12     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            java.lang.String r6 = r11.ipList     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            long r7 = r1.mExpiredTime     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            int r10 = r1.mType     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
            r9 = 0
            r5 = r14
            _notifyParserResultV2(r3, r5, r6, r7, r9, r10)     // Catch: java.lang.Throwable -> L48 java.lang.UnsatisfiedLinkError -> L64
        L74:
            r13 = r12
            r12 = r2
            goto L78
        L77:
            r0 = r11
        L78:
            java.util.concurrent.locks.Lock r15 = r11.lock
            r15.unlock()
            goto L8e
        L7e:
            java.lang.String r1 = "AVMDLDNSParserBridge"
            java.lang.String r15 = r15.toString()     // Catch: java.lang.Throwable -> L48
            com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLLog.e(r1, r15)     // Catch: java.lang.Throwable -> L48
            boolean r15 = com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable     // Catch: java.lang.Throwable -> L48
            if (r15 == 0) goto L78
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r13     // Catch: java.lang.Throwable -> L48
            goto L78
        L8e:
            if (r12 == 0) goto La0
            java.lang.String r12 = "call add host to parser listener:%s"
            java.lang.Object[] r15 = new java.lang.Object[]{r0}
            java.lang.String.format(r12, r15)
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParser r12 = com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParser.getInstance()
            r12.addHost(r14, r0)
        La0:
            java.lang.String r12 = "****call start end, listener:%s"
            java.lang.Object[] r14 = new java.lang.Object[]{r0}
            java.lang.String.format(r12, r14)
            return r13
        Laa:
            java.util.concurrent.locks.Lock r13 = r11.lock
            r13.unlock()
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.parserResult(long, java.lang.String, int):int");
    }

    public String getBackUp(String str) {
        AVMDLDNSInfo backUpIp;
        if (AVMDLDNSParser.getIntValue(5) != 1 || (backUpIp = IPCache.getInstance().getBackUpIp(str)) == null) {
            return null;
        }
        return backUpIp.mIpList;
    }

    public String getResult() {
        this.lock.lock();
        try {
            return this.ipList;
        } finally {
            this.lock.unlock();
        }
    }

    public boolean isFinish() {
        return this.isFinish;
    }

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserListener
    public void onCompletion(int i, String str, String str2, long j, String str3, int i2) {
        if (!this.isFinish && v2Usable) {
            parserResult(i, str, str2, j, str3, i2, 2);
        }
        if (this.isFinish) {
            return;
        }
        parserResult(i, str, str2, j, str3, i2, 1);
    }

    public void release() {
        String.format("----start release:%s", this);
        this.lock.lock();
        try {
            this.handle = 0L;
            this.lock.unlock();
            String.format("remove host:%s", this.host);
            AVMDLDNSParser.getInstance().removeHost(this.host, this);
            String.format("****end call release:%s", this);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    public int start(long j, String str) {
        int parserResult = v2Usable ? parserResult(j, str, 2) : 0;
        return parserResult <= 0 ? parserResult(j, str, 1) : parserResult;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void parserResult(int r16, java.lang.String r17, java.lang.String r18, long r19, java.lang.String r21, int r22, int r23) {
        /*
            r15 = this;
            r1 = r15
            java.util.concurrent.locks.Lock r0 = r1.lock
            r0.lock()
            r0 = 0
            boolean r2 = r1.isFinish     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            if (r2 != 0) goto L88
            java.util.Locale r2 = java.util.Locale.ENGLISH     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.String r3 = "receive completion code:%d result:%s type:%d"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r16)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            boolean r5 = android.text.TextUtils.isEmpty(r18)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            if (r5 == 0) goto L1f
            java.lang.String r5 = "null"
            goto L21
        L1c:
            r0 = move-exception
            goto Lac
        L1f:
            r5 = r18
        L21:
            java.lang.Integer r6 = java.lang.Integer.valueOf(r22)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r5, r6}     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.String.format(r2, r3, r4)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            boolean r3 = android.text.TextUtils.isEmpty(r18)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r4 = 0
            r6 = 1
            if (r3 == 0) goto L5d
            r3 = 5
            int r3 = com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParser.getIntValue(r3)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            if (r3 != r6) goto L5d
            com.bykv.vk.component.ttvideo.mediakit.net.IPCache r3 = com.bykv.vk.component.ttvideo.mediakit.net.IPCache.getInstance()     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r9 = r17
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSInfo r3 = r3.getBackUpIp(r9)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            if (r3 == 0) goto L5f
            java.lang.String r7 = r3.mIpList     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            int r3 = r3.mType     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.String r8 = "get backup ip, result:%s type:%d"
            java.lang.Integer r10 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.Object[] r10 = new java.lang.Object[]{r7, r10}     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.String.format(r2, r8, r10)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r14 = r3
            r11 = r4
            r10 = r7
            goto L65
        L5d:
            r9 = r17
        L5f:
            r10 = r18
            r11 = r19
            r14 = r22
        L65:
            r1.ipList = r10     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r1.isFinish = r6     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            long r7 = r1.handle     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            int r2 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r2 == 0) goto L9d
            r2 = 2
            r3 = r23
            if (r3 != r2) goto L7e
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r6     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r9 = r17
            r13 = r21
            _notifyParserResultV2(r7, r9, r10, r11, r13, r14)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            goto L9d
        L7e:
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r0     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r9 = r17
            r13 = r21
            _notifyParserResult(r7, r9, r10, r11, r13)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            goto L9d
        L88:
            java.util.Locale r2 = java.util.Locale.ENGLISH     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.String r3 = "has finished not nedd cur completion code:%d result:%s expiredTime:%d"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r16)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.Long r5 = java.lang.Long.valueOf(r19)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            r6 = r18
            java.lang.Object[] r4 = new java.lang.Object[]{r4, r6, r5}     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
            java.lang.String.format(r2, r3, r4)     // Catch: java.lang.Throwable -> L1c java.lang.UnsatisfiedLinkError -> La3
        L9d:
            java.util.concurrent.locks.Lock r0 = r1.lock
            r0.unlock()
            return
        La3:
            boolean r2 = com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable     // Catch: java.lang.Throwable -> L1c
            if (r2 == 0) goto La9
            com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.v2Usable = r0     // Catch: java.lang.Throwable -> L1c
        La9:
            r1.isFinish = r0     // Catch: java.lang.Throwable -> L1c
            goto L9d
        Lac:
            java.util.concurrent.locks.Lock r2 = r1.lock
            r2.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLDNSParserBridge.parserResult(int, java.lang.String, java.lang.String, long, java.lang.String, int, int):void");
    }
}
