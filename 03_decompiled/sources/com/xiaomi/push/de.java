package com.xiaomi.push;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Process;
import android.util.Log;
import android.util.Pair;
import com.xiaomi.channel.commonutils.logger.LoggerInterface;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class de implements LoggerInterface {

    /* renamed from: a, reason: collision with root package name */
    private static volatile de f12137a;

    /* renamed from: a, reason: collision with other field name */
    private Context f293a;

    /* renamed from: a, reason: collision with other field name */
    private Handler f294a;
    private String b;

    /* renamed from: a, reason: collision with other field name */
    private static final SimpleDateFormat f291a = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss aaa");

    /* renamed from: a, reason: collision with other field name */
    public static String f290a = "/MiPushLog";

    /* renamed from: a, reason: collision with other field name */
    private static List<Pair<String, Throwable>> f292a = Collections.synchronizedList(new ArrayList());

    private de(Context context) {
        this.f293a = context;
        if (context.getApplicationContext() != null) {
            this.f293a = context.getApplicationContext();
        }
        this.b = this.f293a.getPackageName() + "-" + Process.myPid();
        HandlerThread handlerThread = new HandlerThread("Log2FileHandlerThread");
        handlerThread.start();
        this.f294a = new Handler(handlerThread.getLooper());
    }

    public static de a(Context context) {
        if (f12137a == null) {
            synchronized (de.class) {
                try {
                    if (f12137a == null) {
                        f12137a = new de(context);
                    }
                } finally {
                }
            }
        }
        return f12137a;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(String str) {
        log(str, null);
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void setTag(String str) {
        this.b = str;
    }

    @Override // com.xiaomi.channel.commonutils.logger.LoggerInterface
    public final void log(final String str, final Throwable th) {
        this.f294a.post(new Runnable() { // from class: com.xiaomi.push.de.1
            @Override // java.lang.Runnable
            public void run() {
                de.f292a.add(new Pair(String.format("%1$s %2$s %3$s ", de.f291a.format(new Date()), de.this.b, str), th));
                if (de.f292a.size() > 20000) {
                    int size = de.f292a.size() - 19950;
                    for (int i = 0; i < size; i++) {
                        try {
                            if (de.f292a.size() > 0) {
                                de.f292a.remove(0);
                            }
                        } catch (IndexOutOfBoundsException unused) {
                        }
                    }
                    de.f292a.add(new Pair(String.format("%1$s %2$s %3$s ", de.f291a.format(new Date()), de.this.b, "flush " + size + " lines logs."), null));
                }
                try {
                    de.this.m350a();
                } catch (Exception e) {
                    Log.e(de.this.b, "", e);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a, reason: collision with other method in class */
    public void m350a() {
        FileLock fileLock;
        RandomAccessFile randomAccessFile;
        BufferedWriter bufferedWriter = null;
        try {
            try {
                try {
                    File file = new File(this.f293a.getFilesDir(), f290a);
                    if (!w.m848a(file)) {
                        "Cannot wirte internal file: ".concat(String.valueOf(file));
                        return;
                    }
                    if ((!file.exists() || !file.isDirectory()) && !file.mkdirs()) {
                        return;
                    }
                    File file2 = new File(file, "log.lock");
                    if (!file2.exists() || file2.isDirectory()) {
                        file2.createNewFile();
                    }
                    randomAccessFile = new RandomAccessFile(file2, "rw");
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        try {
                            BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(new File(file, "log1.txt"), true)));
                            while (!f292a.isEmpty()) {
                                try {
                                    Pair<String, Throwable> remove = f292a.remove(0);
                                    String str = (String) remove.first;
                                    if (remove.second != null) {
                                        str = (str + "\n") + Log.getStackTraceString((Throwable) remove.second);
                                    }
                                    bufferedWriter2.write(str + "\n");
                                } catch (Exception e) {
                                    e = e;
                                    bufferedWriter = bufferedWriter2;
                                    Log.e(this.b, "", e);
                                    if (bufferedWriter != null) {
                                        try {
                                            bufferedWriter.close();
                                        } catch (IOException e2) {
                                            Log.e(this.b, "", e2);
                                        }
                                    }
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e3) {
                                            Log.e(this.b, "", e3);
                                        }
                                    }
                                    if (randomAccessFile != null) {
                                        randomAccessFile.close();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    bufferedWriter = bufferedWriter2;
                                    if (bufferedWriter != null) {
                                        try {
                                            bufferedWriter.close();
                                        } catch (IOException e4) {
                                            Log.e(this.b, "", e4);
                                        }
                                    }
                                    if (fileLock != null && fileLock.isValid()) {
                                        try {
                                            fileLock.release();
                                        } catch (IOException e5) {
                                            Log.e(this.b, "", e5);
                                        }
                                    }
                                    if (randomAccessFile == null) {
                                        throw th;
                                    }
                                    try {
                                        randomAccessFile.close();
                                        throw th;
                                    } catch (IOException e6) {
                                        Log.e(this.b, "", e6);
                                        throw th;
                                    }
                                }
                            }
                            bufferedWriter2.flush();
                            bufferedWriter2.close();
                            File file3 = new File(file, "log1.txt");
                            if (file3.length() >= 1048576) {
                                File file4 = new File(file, "log0.txt");
                                if (file4.exists() && file4.isFile()) {
                                    file4.delete();
                                }
                                file3.renameTo(file4);
                            }
                            if (fileLock != null && fileLock.isValid()) {
                                try {
                                    fileLock.release();
                                } catch (IOException e7) {
                                    Log.e(this.b, "", e7);
                                }
                            }
                            randomAccessFile.close();
                        } catch (Exception e8) {
                            e = e8;
                        }
                    } catch (Exception e9) {
                        e = e9;
                        fileLock = null;
                    } catch (Throwable th2) {
                        th = th2;
                        fileLock = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e10) {
                e = e10;
                fileLock = null;
                randomAccessFile = null;
            } catch (Throwable th4) {
                th = th4;
                fileLock = null;
                randomAccessFile = null;
            }
        } catch (IOException e11) {
            Log.e(this.b, "", e11);
        }
    }
}
