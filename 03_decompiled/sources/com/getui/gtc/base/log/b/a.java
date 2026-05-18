package com.getui.gtc.base.log.b;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.getui.gtc.base.crypt.CryptTools;
import com.getui.gtc.base.log.ILogDestination;
import com.getui.gtc.base.util.CommonUtil;
import com.igexin.push.g.e;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
public class a implements ILogDestination {

    /* renamed from: a, reason: collision with root package name */
    private static final Map<File, HandlerC0396a> f4666a = new ConcurrentHashMap();
    private final Context b;
    private File c;

    /* renamed from: com.getui.gtc.base.log.b.a$a, reason: collision with other inner class name */
    public static class HandlerC0396a extends Handler {

        /* renamed from: a, reason: collision with root package name */
        final SecretKey f4667a;
        final IvParameterSpec b;
        final File c;

        public HandlerC0396a(Looper looper, File file, SecretKey secretKey, IvParameterSpec ivParameterSpec) {
            super(looper);
            this.c = file;
            this.f4667a = secretKey;
            this.b = ivParameterSpec;
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            RandomAccessFile randomAccessFile;
            FileLock fileLock;
            FileLock fileLock2;
            RandomAccessFile randomAccessFile2;
            int i = message.what;
            DataOutputStream dataOutputStream = null;
            if (i == 1) {
                File file = this.c;
                try {
                    randomAccessFile = new RandomAccessFile(file, "rw");
                    try {
                        fileLock = randomAccessFile.getChannel().lock();
                        if (fileLock != null) {
                            try {
                                if (fileLock.isValid()) {
                                    DataOutputStream dataOutputStream2 = new DataOutputStream(new FileOutputStream(file, true));
                                    try {
                                        byte[] encrypt = CryptTools.encrypt("RSA/ECB/OAEPWithSHA1AndMGF1Padding", CryptTools.parsePublicKey("RSA", e.f6287a), this.f4667a.getEncoded());
                                        int length = encrypt.length;
                                        dataOutputStream2.write(0);
                                        dataOutputStream2.write(this.b.getIV());
                                        dataOutputStream2.writeInt(length);
                                        dataOutputStream2.write(encrypt);
                                        dataOutputStream = dataOutputStream2;
                                    } catch (Throwable th) {
                                        th = th;
                                        dataOutputStream = dataOutputStream2;
                                        try {
                                            System.out.println("gtc-base fileLog writeKeyBlock failed: " + th.getMessage());
                                            th.printStackTrace();
                                            if (dataOutputStream != null) {
                                                try {
                                                    dataOutputStream.flush();
                                                    dataOutputStream.close();
                                                } catch (IOException unused) {
                                                }
                                            }
                                            if (fileLock != null && fileLock.isValid()) {
                                                try {
                                                    fileLock.release();
                                                } catch (IOException unused2) {
                                                }
                                            }
                                            if (randomAccessFile != null) {
                                                try {
                                                    randomAccessFile.close();
                                                    return;
                                                } catch (IOException unused3) {
                                                    return;
                                                }
                                            }
                                            return;
                                        } finally {
                                        }
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.flush();
                                dataOutputStream.close();
                            } catch (IOException unused4) {
                            }
                        }
                        if (fileLock != null && fileLock.isValid()) {
                            try {
                                fileLock.release();
                            } catch (IOException unused5) {
                            }
                        }
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused6) {
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileLock = null;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    randomAccessFile = null;
                    fileLock = null;
                }
            } else {
                if (i != 2) {
                    return;
                }
                String str = (String) message.obj;
                File file2 = this.c;
                try {
                    randomAccessFile2 = new RandomAccessFile(file2, "rw");
                    try {
                        fileLock2 = randomAccessFile2.getChannel().lock();
                        if (fileLock2 != null) {
                            try {
                                if (fileLock2.isValid()) {
                                    DataOutputStream dataOutputStream3 = new DataOutputStream(new FileOutputStream(file2, true));
                                    try {
                                        byte[] digest = CryptTools.digest("SHA1", this.f4667a.getEncoded());
                                        byte[] encrypt2 = CryptTools.encrypt("AES/CBC/PKCS5Padding", this.f4667a, this.b, str.getBytes());
                                        int length2 = encrypt2.length;
                                        dataOutputStream3.write(112);
                                        dataOutputStream3.write(digest);
                                        dataOutputStream3.writeInt(length2);
                                        dataOutputStream3.write(encrypt2);
                                        dataOutputStream = dataOutputStream3;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        dataOutputStream = dataOutputStream3;
                                        try {
                                            System.out.println("gtc-base fileLog writeMessageBlock failed: ".concat(String.valueOf(str)));
                                            th.printStackTrace();
                                            if (dataOutputStream != null) {
                                                try {
                                                    dataOutputStream.flush();
                                                    dataOutputStream.close();
                                                } catch (IOException unused7) {
                                                }
                                            }
                                            if (fileLock != null && fileLock.isValid()) {
                                                try {
                                                    fileLock.release();
                                                } catch (IOException unused8) {
                                                }
                                            }
                                            if (randomAccessFile != null) {
                                                try {
                                                    randomAccessFile.close();
                                                    return;
                                                } catch (IOException unused9) {
                                                    return;
                                                }
                                            }
                                            return;
                                        } finally {
                                        }
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                            }
                        }
                        if (dataOutputStream != null) {
                            try {
                                dataOutputStream.flush();
                                dataOutputStream.close();
                            } catch (IOException unused10) {
                            }
                        }
                        if (fileLock2 != null && fileLock2.isValid()) {
                            try {
                                fileLock2.release();
                            } catch (IOException unused11) {
                            }
                        }
                        try {
                            randomAccessFile2.close();
                        } catch (IOException unused12) {
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        fileLock2 = null;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    fileLock2 = null;
                    randomAccessFile2 = null;
                }
            }
        }
    }

    public a(Context context) {
        this.b = context;
        a(null);
    }

    public final void a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.getPackageName());
        String str2 = "-";
        if (str != null) {
            str2 = "-" + str + "-";
        }
        sb.append(str2);
        sb.append(new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(new Date()));
        sb.append(".log");
        this.c = new File(CommonUtil.getExternalFilesDir(this.b), sb.toString());
    }

    @Override // com.getui.gtc.base.log.ILogDestination
    public void log(int i, String str, String str2) {
        HandlerC0396a handlerC0396a = f4666a.get(this.c);
        if (!this.c.exists()) {
            try {
                this.c.getParentFile().mkdirs();
                this.c.createNewFile();
            } catch (Throwable unused) {
            }
            if (handlerC0396a != null) {
                handlerC0396a.obtainMessage(1).sendToTarget();
            }
        }
        if (handlerC0396a == null) {
            synchronized (a.class) {
                Map<File, HandlerC0396a> map = f4666a;
                HandlerC0396a handlerC0396a2 = map.get(this.c);
                if (handlerC0396a2 == null) {
                    try {
                        SecretKey generateKey = CryptTools.generateKey("AES", 128);
                        HandlerThread handlerThread = new HandlerThread("File-Log-Thread");
                        handlerThread.start();
                        byte[] generateSeed = new SecureRandom().generateSeed(16);
                        File file = this.c;
                        HandlerC0396a handlerC0396a3 = new HandlerC0396a(handlerThread.getLooper(), this.c, generateKey, new IvParameterSpec(generateSeed));
                        map.put(file, handlerC0396a3);
                        handlerC0396a = handlerC0396a3;
                    } catch (NoSuchAlgorithmException e) {
                        e.printStackTrace();
                        return;
                    }
                } else {
                    handlerC0396a = handlerC0396a2;
                }
            }
            handlerC0396a.obtainMessage(1).sendToTarget();
        }
        handlerC0396a.obtainMessage(2, str2).sendToTarget();
    }
}
