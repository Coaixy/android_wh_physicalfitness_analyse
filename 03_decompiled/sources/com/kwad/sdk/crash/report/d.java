package com.kwad.sdk.crash.report;

import android.annotation.SuppressLint;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.kwad.sdk.crash.message.Backtrace;
import com.kwad.sdk.crash.message.JavaBackTraceElement;
import com.kwad.sdk.crash.model.message.ExceptionMessage;
import com.kwad.sdk.utils.r;
import com.kwad.sdk.utils.y;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileFilter;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public abstract class d {
    protected e mUploader;
    protected String mErrorMessage = "";
    private final ConcurrentHashMap<String, Pattern> beI = new ConcurrentHashMap<>();

    @SuppressLint({"CheckResult"})
    private static void b(File file, @Nullable CountDownLatch countDownLatch) {
        com.kwad.sdk.crash.report.upload.d.a(file, true, countDownLatch);
    }

    public static String gC(String str) {
        return (str == null || !str.contains("-")) ? str : str.substring(0, str.lastIndexOf(45));
    }

    @SuppressLint({"CheckResult"})
    public void D(File file) {
        com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", "reportException dir =" + file);
        File[] listFiles = file.listFiles(new FileFilter() { // from class: com.kwad.sdk.crash.report.d.1
            @Override // java.io.FileFilter
            public final boolean accept(File file2) {
                com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", "reportException file =" + file2.getName());
                return file2.isDirectory();
            }
        });
        if (listFiles != null) {
            for (File file2 : listFiles) {
                a(file2, (CountDownLatch) null);
            }
        }
    }

    public abstract ExceptionMessage a(@NonNull File file, File file2, File file3, File file4, File file5);

    public final void a(e eVar) {
        this.mUploader = eVar;
    }

    public final Pattern gB(String str) {
        if (!this.beI.containsKey(str)) {
            if (str.equals(".*at\\s+(.*)\\.(.*)\\(((.*):(-?\\d+)|Native method)\\)") || str.equals(".*(Mterp|ExecuteMterp|(art::|_ZN3art11)(interpreter|.*Invoke)|art_?interpreter|art_?quick|ZN3art9ArtMethod6Invoke|art::ArtMethod::Invoke).*")) {
                this.beI.put(str, Pattern.compile(str, 66));
            } else {
                this.beI.put(str, Pattern.compile(str));
            }
        }
        return this.beI.get(str);
    }

    public void a(File file, @Nullable CountDownLatch countDownLatch) {
        File[] fileArr;
        int i;
        com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", "uploadExceptionEventAndLog dumpFile=" + file.getPath());
        File file2 = new File(file, "dump");
        File file3 = new File(file, "message");
        File file4 = new File(file, "log");
        File file5 = new File(file, "logcat");
        File file6 = new File(file, "logcat_backup");
        File file7 = new File(file, "message_parsed");
        ArrayList arrayList = new ArrayList();
        try {
            ExceptionMessage a2 = a(file2, file3, file4, file5, file);
            if (a2 == null) {
                try {
                    y.delete(file2.getPath());
                    y.delete(file4.getPath());
                    y.delete(file6.getPath());
                    y.delete(file3.getPath());
                    y.delete(file7.getPath());
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        y.delete(((File) it.next()).getPath());
                    }
                    com.kwad.sdk.crash.utils.g.G(file);
                    y.delete(file.getPath());
                    com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
                    return;
                } catch (Throwable th) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th);
                    return;
                }
            }
            File file8 = new File(file, "anr_happened");
            if (file.getPath().contains("anr_log") && Build.VERSION.SDK_INT > 33 && !file8.exists()) {
                com.kwad.sdk.core.d.c.w("AnrAndNativeAdExceptionCollector", "not real anr");
                try {
                    y.delete(file2.getPath());
                    y.delete(file4.getPath());
                    y.delete(file6.getPath());
                    y.delete(file3.getPath());
                    y.delete(file7.getPath());
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        y.delete(((File) it2.next()).getPath());
                    }
                    com.kwad.sdk.crash.utils.g.G(file);
                    y.delete(file.getPath());
                    com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
                    return;
                } catch (Throwable th2) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th2);
                    return;
                }
            }
            com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", "message.mCrashSource=" + a2.mCrashSource);
            if (a2.mCrashSource == 2) {
                try {
                    y.delete(file2.getPath());
                    y.delete(file4.getPath());
                    y.delete(file6.getPath());
                    y.delete(file3.getPath());
                    y.delete(file7.getPath());
                    Iterator it3 = arrayList.iterator();
                    while (it3.hasNext()) {
                        y.delete(((File) it3.next()).getPath());
                    }
                    com.kwad.sdk.crash.utils.g.G(file);
                    y.delete(file.getPath());
                    com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
                    return;
                } catch (Throwable th3) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th3);
                    return;
                }
            }
            this.mUploader.a(a2, countDownLatch);
            if (this instanceof f) {
                com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", " java crash 不上传文件");
                try {
                    y.delete(file2.getPath());
                    y.delete(file4.getPath());
                    y.delete(file6.getPath());
                    y.delete(file3.getPath());
                    y.delete(file7.getPath());
                    Iterator it4 = arrayList.iterator();
                    while (it4.hasNext()) {
                        y.delete(((File) it4.next()).getPath());
                    }
                    com.kwad.sdk.crash.utils.g.G(file);
                    y.delete(file.getPath());
                    com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
                    return;
                } catch (Throwable th4) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th4);
                    return;
                }
            }
            com.kwad.sdk.crash.utils.g.F(file6);
            List<File> arrayList2 = new ArrayList<>();
            Collections.addAll(arrayList2, file4, file6);
            Iterator<File> it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                if (!it5.next().exists()) {
                    it5.remove();
                }
            }
            File file9 = new File(file2.getParentFile().getParent(), "custom");
            if (file9.exists()) {
                File[] listFiles = file9.listFiles();
                int length = listFiles.length;
                int i2 = 0;
                while (i2 < length) {
                    File file10 = listFiles[i2];
                    if (file10.isDirectory()) {
                        fileArr = listFiles;
                        i = length;
                    } else {
                        fileArr = listFiles;
                        i = length;
                        if (file10.getName().startsWith(a2.mLogUUID) || file10.getName().startsWith(gC(a2.mLogUUID))) {
                            arrayList.add(file10);
                        }
                    }
                    i2++;
                    listFiles = fileArr;
                    length = i;
                }
                arrayList2.addAll(arrayList);
            }
            a(a2, arrayList2, countDownLatch);
            try {
                y.delete(file2.getPath());
                y.delete(file4.getPath());
                y.delete(file6.getPath());
                y.delete(file3.getPath());
                y.delete(file7.getPath());
                Iterator it6 = arrayList.iterator();
                while (it6.hasNext()) {
                    y.delete(((File) it6.next()).getPath());
                }
                com.kwad.sdk.crash.utils.g.G(file);
                y.delete(file.getPath());
                com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
            } catch (Throwable th5) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(th5);
            }
        } catch (Throwable th6) {
            try {
                com.kwad.sdk.core.d.c.e("AnrAndNativeAdExceptionCollector", Log.getStackTraceString(th6));
                com.kwad.sdk.core.d.c.printStackTraceOnly(th6);
                com.kwad.sdk.crash.utils.g.x(th6);
                try {
                    y.delete(file2.getPath());
                    y.delete(file4.getPath());
                    y.delete(file6.getPath());
                    y.delete(file3.getPath());
                    y.delete(file7.getPath());
                    Iterator it7 = arrayList.iterator();
                    while (it7.hasNext()) {
                        y.delete(((File) it7.next()).getPath());
                    }
                    com.kwad.sdk.crash.utils.g.G(file);
                    y.delete(file.getPath());
                    com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
                } catch (Throwable th7) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th7);
                }
            } catch (Throwable th8) {
                try {
                    y.delete(file2.getPath());
                    y.delete(file4.getPath());
                    y.delete(file6.getPath());
                    y.delete(file3.getPath());
                    y.delete(file7.getPath());
                    Iterator it8 = arrayList.iterator();
                    while (it8.hasNext()) {
                        y.delete(((File) it8.next()).getPath());
                    }
                    com.kwad.sdk.crash.utils.g.G(file);
                    y.delete(file.getPath());
                    com.kwad.sdk.crash.utils.g.G(com.kwad.sdk.crash.handler.b.sBackupDir);
                    throw th8;
                } catch (Throwable th9) {
                    com.kwad.sdk.core.d.c.printStackTraceOnly(th9);
                    throw th8;
                }
            }
        }
    }

    public final void a(ExceptionMessage exceptionMessage, @NonNull List<File> list, @Nullable CountDownLatch countDownLatch) {
        com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", "compressAndUpload");
        File PP = this.mUploader.PP();
        if (!PP.exists()) {
            PP.mkdir();
        }
        File file = new File(PP, exceptionMessage.mLogUUID + ".zip");
        StringBuilder sb = new StringBuilder("compressAndUpload zipFile=");
        sb.append(file.getPath());
        com.kwad.sdk.core.d.c.d("AnrAndNativeAdExceptionCollector", sb.toString());
        if (!file.exists()) {
            try {
                file.createNewFile();
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTraceOnly(e);
            }
        }
        r.a((File[]) list.toArray(new File[0]), file.getPath());
        if (file.length() > 0) {
            HashMap hashMap = new HashMap();
            hashMap.put("mLogUUID", exceptionMessage.mLogUUID);
            new JSONObject(hashMap);
            b(file, countDownLatch);
            return;
        }
        y.W(file);
    }

    public final void a(String str, Backtrace backtrace, boolean z) {
        if (backtrace.getFrame() > 256) {
            return;
        }
        JavaBackTraceElement javaBackTraceElement = new JavaBackTraceElement(str, backtrace.getFrame());
        Matcher matcher = gB(".*at\\s+(.*)\\.(.*)\\(((.*):(-?\\d+)|Native method)\\)").matcher(str);
        if (matcher.lookingAt()) {
            javaBackTraceElement.setDeclaringClass(matcher.group(1));
            javaBackTraceElement.setMethodName(matcher.group(2));
            if (matcher.groupCount() >= 5) {
                String group = matcher.group(4);
                if (group != null) {
                    javaBackTraceElement.setFileName(group);
                } else {
                    javaBackTraceElement.setIsNative(true);
                }
                String group2 = matcher.group(5);
                if (group2 != null) {
                    try {
                        javaBackTraceElement.setLineNumber(Long.parseLong(group2));
                    } catch (NumberFormatException e) {
                        e.printStackTrace();
                    }
                }
            }
        } else {
            backtrace.getFrame();
            if (str.startsWith("Caused by: ")) {
                javaBackTraceElement.setIsCausedBy(true);
            }
        }
        if (javaBackTraceElement.isTitle() || javaBackTraceElement.isCausedBy() || javaBackTraceElement.isNative()) {
            javaBackTraceElement.setNeedClustering(false);
        }
        backtrace.setFrame(backtrace.getFrame() + 1);
        backtrace.getBacktraces().add(javaBackTraceElement);
    }

    public final void a(File file, ExceptionMessage exceptionMessage) {
        StringBuilder sb;
        StringBuilder sb2;
        String str;
        String str2;
        String str3;
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                boolean z = false;
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine != null) {
                            if (!z && readLine.contains("JNI DETECTED ERROR IN APPLICATION")) {
                                exceptionMessage.mJNIError = readLine.substring(readLine.indexOf("JNI DETECTED ERROR IN APPLICATION"));
                                z = true;
                            } else {
                                if (!readLine.contains("Waiting for a blocking GC ") && !readLine.contains("WaitForGcToComplete")) {
                                    if (readLine.contains("dvm_lock_sample")) {
                                        if (TextUtils.isEmpty(exceptionMessage.mLockInfo)) {
                                            sb2 = new StringBuilder();
                                            sb2.append(readLine);
                                            sb2.append("\n");
                                        } else {
                                            sb2 = new StringBuilder();
                                            sb2.append(exceptionMessage.mLockInfo);
                                            sb2.append(readLine);
                                            sb2.append("\n");
                                        }
                                        exceptionMessage.mLockInfo = sb2.toString();
                                    } else if (readLine.contains("Long monitor")) {
                                        if (TextUtils.isEmpty(exceptionMessage.mMonitorInfo)) {
                                            str = readLine + "\n";
                                        } else {
                                            str = exceptionMessage.mMonitorInfo + readLine + "\n";
                                        }
                                        exceptionMessage.mMonitorInfo = str;
                                    } else if (readLine.contains("Slow Looper")) {
                                        if (TextUtils.isEmpty(exceptionMessage.mSlowLooper)) {
                                            str2 = readLine + "\n";
                                        } else {
                                            str2 = exceptionMessage.mSlowLooper + readLine + "\n";
                                        }
                                        exceptionMessage.mSlowLooper = str2;
                                    } else if (readLine.contains("Slow Operation")) {
                                        if (TextUtils.isEmpty(exceptionMessage.mSlowOperation)) {
                                            str3 = readLine + "\n";
                                        } else {
                                            str3 = exceptionMessage.mSlowOperation + readLine + "\n";
                                        }
                                        exceptionMessage.mSlowOperation = str3;
                                    }
                                }
                                if (TextUtils.isEmpty(exceptionMessage.mGCInfo)) {
                                    sb = new StringBuilder();
                                    sb.append(readLine);
                                    sb.append("\n");
                                } else {
                                    sb = new StringBuilder();
                                    sb.append(exceptionMessage.mGCInfo);
                                    sb.append(readLine);
                                    sb.append("\n");
                                }
                                exceptionMessage.mGCInfo = sb.toString();
                            }
                        } else {
                            com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader2);
                            return;
                        }
                    } catch (FileNotFoundException e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        this.mErrorMessage += e + "\n";
                        com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader);
                        return;
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        this.mErrorMessage += e + "\n";
                        com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader);
                        return;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        com.kwad.sdk.crash.utils.b.closeQuietly(bufferedReader);
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException e3) {
            e = e3;
        } catch (IOException e4) {
            e = e4;
        }
    }
}
