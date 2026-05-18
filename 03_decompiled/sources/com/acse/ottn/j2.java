package com.acse.ottn;

import android.content.Context;
import android.os.Process;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class j2 {
    public static j2 c;
    public static String d;

    /* renamed from: a, reason: collision with root package name */
    public a f2037a = null;
    public int b;

    public class a extends Thread {

        /* renamed from: a, reason: collision with root package name */
        public Process f2038a;
        public BufferedReader b = null;
        public boolean c = true;
        public String d;
        public String e;
        public FileOutputStream f;

        public a(String str, String str2) {
            this.d = null;
            this.f = null;
            this.e = str;
            try {
                this.f = new FileOutputStream(new File(str2, "log-" + j2.this.a() + ".log"));
            } catch (FileNotFoundException e) {
                e.printStackTrace();
            }
            this.d = "logcat | grep \"(" + this.e + ")\"";
        }

        public void a() {
            this.c = false;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            FileOutputStream fileOutputStream;
            String readLine;
            try {
                try {
                    try {
                        this.f2038a = Runtime.getRuntime().exec(this.d);
                        this.b = new BufferedReader(new InputStreamReader(this.f2038a.getInputStream()), 1024);
                        while (this.c && (readLine = this.b.readLine()) != null && this.c) {
                            if (readLine.length() != 0 && this.f != null && readLine.contains(this.e)) {
                                this.f.write((readLine + "\n").getBytes());
                            }
                        }
                        Process process = this.f2038a;
                        if (process != null) {
                            process.destroy();
                            this.f2038a = null;
                        }
                        BufferedReader bufferedReader = this.b;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                                this.b = null;
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                        }
                        fileOutputStream = this.f;
                    } catch (Throwable th) {
                        Process process2 = this.f2038a;
                        if (process2 != null) {
                            process2.destroy();
                            this.f2038a = null;
                        }
                        BufferedReader bufferedReader2 = this.b;
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                                this.b = null;
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        FileOutputStream fileOutputStream2 = this.f;
                        if (fileOutputStream2 == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream2.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        this.f = null;
                        throw th;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                    Process process3 = this.f2038a;
                    if (process3 != null) {
                        process3.destroy();
                        this.f2038a = null;
                    }
                    BufferedReader bufferedReader3 = this.b;
                    if (bufferedReader3 != null) {
                        try {
                            bufferedReader3.close();
                            this.b = null;
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                    }
                    FileOutputStream fileOutputStream3 = this.f;
                    if (fileOutputStream3 == null) {
                        return;
                    } else {
                        fileOutputStream3.close();
                    }
                }
            } catch (IOException e6) {
                e6.printStackTrace();
            }
            if (fileOutputStream != null) {
                fileOutputStream.close();
                this.f = null;
            }
        }
    }

    public j2(Context context) {
        b(context);
        this.b = Process.myPid();
    }

    public static j2 a(Context context) {
        if (c == null) {
            c = new j2(context);
        }
        return c;
    }

    public void b(Context context) {
        d = context.getExternalFilesDir("log").getAbsoluteFile().getPath() + "/log";
        File file = new File(d);
        StringBuilder sb = new StringBuilder();
        sb.append("存储位置：");
        sb.append(d);
        if (!file.exists()) {
            file.mkdirs();
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("文件是否存在：");
        sb2.append(new File(d).exists());
    }

    public void c() {
        a aVar = this.f2037a;
        if (aVar != null) {
            aVar.a();
            this.f2037a = null;
        }
    }

    public String a() {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(System.currentTimeMillis()));
    }

    public void b() {
        if (this.f2037a == null) {
            this.f2037a = new a(String.valueOf(this.b), d);
        }
        this.f2037a.start();
    }
}
