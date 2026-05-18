package com.xiaomi.push;

import android.content.Context;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    private static final Set<String> f12428a = Collections.synchronizedSet(new HashSet());

    /* renamed from: a, reason: collision with other field name */
    private Context f1074a;

    /* renamed from: a, reason: collision with other field name */
    private RandomAccessFile f1075a;

    /* renamed from: a, reason: collision with other field name */
    private String f1076a;

    /* renamed from: a, reason: collision with other field name */
    private FileLock f1077a;

    private u(Context context) {
        this.f1074a = context;
    }

    public static u a(Context context, File file) {
        com.xiaomi.channel.commonutils.logger.b.c("Locking: " + file.getAbsolutePath());
        String str = file.getAbsolutePath() + ".LOCK";
        File file2 = new File(str);
        if (!file2.exists()) {
            file2.getParentFile().mkdirs();
            file2.createNewFile();
        }
        Set<String> set = f12428a;
        if (!set.add(str)) {
            throw new IOException("abtain lock failure");
        }
        u uVar = new u(context);
        uVar.f1076a = str;
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rw");
            uVar.f1075a = randomAccessFile;
            uVar.f1077a = randomAccessFile.getChannel().lock();
            com.xiaomi.channel.commonutils.logger.b.c("Locked: " + str + " :" + uVar.f1077a);
            if (uVar.f1077a == null) {
                RandomAccessFile randomAccessFile2 = uVar.f1075a;
                if (randomAccessFile2 != null) {
                    x.a(randomAccessFile2);
                }
                set.remove(uVar.f1076a);
            }
            return uVar;
        } catch (Throwable th) {
            if (uVar.f1077a == null) {
                RandomAccessFile randomAccessFile3 = uVar.f1075a;
                if (randomAccessFile3 != null) {
                    x.a(randomAccessFile3);
                }
                f12428a.remove(uVar.f1076a);
            }
            throw th;
        }
    }

    public final void a() {
        com.xiaomi.channel.commonutils.logger.b.c("unLock: " + this.f1077a);
        FileLock fileLock = this.f1077a;
        if (fileLock != null && fileLock.isValid()) {
            try {
                this.f1077a.release();
            } catch (IOException unused) {
            }
            this.f1077a = null;
        }
        RandomAccessFile randomAccessFile = this.f1075a;
        if (randomAccessFile != null) {
            x.a(randomAccessFile);
        }
        f12428a.remove(this.f1076a);
    }
}
