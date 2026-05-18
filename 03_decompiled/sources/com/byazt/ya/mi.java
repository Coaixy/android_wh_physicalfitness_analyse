package com.byazt.ya;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.JsonReader;
import com.alibaba.idst.nui.FileUtil;
import com.byazt.bgb.p;
import com.bytedance.component.sdk.annotation.RawRes;
import com.bytedance.component.sdk.annotation.WorkerThread;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@com.byazt.od.st(st = {0, 1, 50, 75})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes3.dex */
public class mi {
    public static final Map<String, t<re>> st = new HashMap();
    public static final Set<Object> ix = new HashSet();
    public static final byte[] l = {80, 75, 3, 4};

    public static t<re> ix(Context context, String str) {
        return ix(context, str, "asset_" + str);
    }

    @WorkerThread
    public static sl<re> l(Context context, String str) {
        return l(context, str, "asset_" + str);
    }

    public static t<re> ix(Context context, final String str, final String str2) {
        final Context applicationContext = context.getApplicationContext();
        return st(str2, new Callable<sl<re>>() { // from class: com.byazt.ya.mi.4
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public sl<re> call() throws Exception {
                return mi.l(applicationContext, str, str2);
            }
        });
    }

    @WorkerThread
    public static sl<re> l(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return ix(context.getAssets().open(str), str2);
            }
            return st(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e) {
            return new sl<>((Throwable) e);
        }
    }

    public static void st(int i) {
        com.byazt.ni.eb.st().st(i);
    }

    public static t<re> st(Context context, String str) {
        return st(context, str, "url_" + str);
    }

    @WorkerThread
    public static sl<re> ix(Context context, @RawRes int i) {
        return ix(context, i, l(context, i));
    }

    public static t<re> st(final Context context, final String str, final String str2) {
        return st(str2, new Callable<sl<re>>() { // from class: com.byazt.ya.mi.1
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public sl<re> call() throws Exception {
                sl<re> st2 = eb.st(context).st(context, str, str2);
                if (str2 != null && st2.st() != null) {
                    com.byazt.ni.eb.st().st(str2, st2.st());
                }
                return st2;
            }
        });
    }

    @WorkerThread
    public static sl<re> ix(Context context, @RawRes int i, String str) {
        try {
            return ix(context.getResources().openRawResource(i), l(context, i));
        } catch (Resources.NotFoundException e) {
            return new sl<>((Throwable) e);
        }
    }

    public static t<re> st(Context context, @RawRes int i) {
        return st(context, i, l(context, i));
    }

    private static String l(Context context, @RawRes int i) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append(st(context) ? "_night_" : "_day_");
        sb.append(i);
        return sb.toString();
    }

    public static t<re> st(Context context, @RawRes final int i, final String str) {
        final WeakReference weakReference = new WeakReference(context);
        final Context applicationContext = context.getApplicationContext();
        return st(str, new Callable<sl<re>>() { // from class: com.byazt.ya.mi.5
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public sl<re> call() throws Exception {
                Context context2 = (Context) weakReference.get();
                if (context2 == null) {
                    context2 = applicationContext;
                }
                return mi.ix(context2, i, str);
            }
        });
    }

    @WorkerThread
    public static sl<re> ix(InputStream inputStream, String str) {
        return st(inputStream, str, true);
    }

    /* JADX WARN: Finally extract failed */
    @WorkerThread
    private static sl<re> ix(Context context, ZipInputStream zipInputStream, String str) {
        FileOutputStream fileOutputStream;
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            re reVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().endsWith(".json")) {
                    reVar = st(new JsonReader(new InputStreamReader(zipInputStream)), (String) null, false).st();
                } else {
                    if (!name.endsWith(PictureMimeType.PNG) && !name.endsWith(".webp") && !name.endsWith(".jpg") && !name.endsWith(".jpeg")) {
                        if (!name.endsWith(".ttf") && !name.endsWith(".otf")) {
                            zipInputStream.closeEntry();
                        }
                        if (name.contains("../")) {
                            zipInputStream.closeEntry();
                            nextEntry = zipInputStream.getNextEntry();
                        } else {
                            String[] split = name.split("/");
                            String str2 = split[split.length - 1];
                            String str3 = str2.split("\\.")[0];
                            File file = new File(com.byazt.nt.ix.ix(context), str2);
                            new FileOutputStream(file);
                            try {
                                fileOutputStream = new FileOutputStream(file);
                            } catch (Throwable th) {
                                com.byazt.fn.eb.st("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th);
                            }
                            try {
                                byte[] bArr = new byte[4096];
                                while (true) {
                                    int read = zipInputStream.read(bArr);
                                    if (read == -1) {
                                        break;
                                    }
                                    fileOutputStream.write(bArr, 0, read);
                                }
                                fileOutputStream.flush();
                                fileOutputStream.close();
                                Typeface createFromFile = Typeface.createFromFile(file);
                                if (!file.delete()) {
                                    com.byazt.fn.eb.ix("Failed to delete temp font file " + file.getAbsolutePath() + FileUtil.FILE_EXTENSION_SEPARATOR);
                                }
                                hashMap2.put(str3, createFromFile);
                            } catch (Throwable th2) {
                                try {
                                    throw th2;
                                } finally {
                                }
                            }
                        }
                    }
                    if (name.contains("../")) {
                        zipInputStream.closeEntry();
                        nextEntry = zipInputStream.getNextEntry();
                    } else {
                        String[] split2 = name.split("/");
                        hashMap.put(split2[split2.length - 1], BitmapFactory.decodeStream(zipInputStream));
                    }
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (reVar == null) {
                return new sl<>((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : hashMap.entrySet()) {
                lg st2 = st(reVar, (String) entry.getKey());
                if (st2 != null) {
                    st2.st(com.byazt.fn.lg.st((Bitmap) entry.getValue(), st2.st(), st2.ix()));
                }
            }
            for (Map.Entry entry2 : hashMap2.entrySet()) {
                boolean z = false;
                for (com.byazt.ni.l lVar : reVar.e().values()) {
                    if (lVar.st().equals(entry2.getKey())) {
                        lVar.st((Typeface) entry2.getValue());
                        z = true;
                    }
                }
                if (!z) {
                    com.byazt.fn.eb.ix("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (hashMap.isEmpty()) {
                Iterator<Map.Entry<String, lg>> it = reVar.iy().entrySet().iterator();
                while (it.hasNext()) {
                    lg value = it.next().getValue();
                    if (value == null) {
                        return null;
                    }
                    String t = value.t();
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (t.startsWith("data:") && t.indexOf("base64,") > 0) {
                        try {
                            byte[] decode = Base64.decode(t.substring(t.indexOf(44) + 1), 0);
                            value.st(BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
                        } catch (IllegalArgumentException e) {
                            com.byazt.fn.eb.st("data URL did not have correct base64 format.", e);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry<String, lg> entry3 : reVar.iy().entrySet()) {
                if (entry3.getValue().ek() == null) {
                    return new sl<>((Throwable) new IllegalStateException("There is no image for " + entry3.getValue().t()));
                }
            }
            if (str != null) {
                com.byazt.ni.eb.st().st(str, reVar);
            }
            return new sl<>(reVar);
        } catch (IOException e2) {
            return new sl<>((Throwable) e2);
        }
    }

    private static boolean st(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static t<re> st(final InputStream inputStream, final String str) {
        return st(str, new Callable<sl<re>>() { // from class: com.byazt.ya.mi.6
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // java.util.concurrent.Callable
            public sl<re> call() throws Exception {
                return mi.ix(inputStream, str);
            }
        });
    }

    @WorkerThread
    private static sl<re> st(InputStream inputStream, String str, boolean z) {
        try {
            return st(new JsonReader(new InputStreamReader(inputStream)), str);
        } finally {
            if (z) {
                com.byazt.fn.lg.st(inputStream);
            }
        }
    }

    @WorkerThread
    public static sl<re> st(JsonReader jsonReader, String str) {
        return st(jsonReader, str, true);
    }

    private static sl<re> st(JsonReader jsonReader, String str, boolean z) {
        try {
            try {
                re st2 = p.st(jsonReader);
                com.byazt.ni.eb.st().st(str, st2);
                sl<re> slVar = new sl<>(st2);
                if (z) {
                    st(jsonReader);
                }
                return slVar;
            } catch (Exception e) {
                sl<re> slVar2 = new sl<>(e);
                if (z) {
                    st(jsonReader);
                }
                return slVar2;
            }
        } catch (Throwable th) {
            if (z) {
                st(jsonReader);
            }
            throw th;
        }
    }

    public static void st(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    @WorkerThread
    public static sl<re> st(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return ix(context, zipInputStream, str);
        } finally {
            com.byazt.fn.lg.st(zipInputStream);
        }
    }

    private static lg st(re reVar, String str) {
        for (lg lgVar : reVar.iy().values()) {
            if (lgVar.t().equals(str)) {
                return lgVar;
            }
        }
        return null;
    }

    private static t<re> st(final String str, Callable<sl<re>> callable) {
        final re st2 = str == null ? null : com.byazt.ni.eb.st().st(str);
        if (st2 != null) {
            return new t<>(new Callable<sl<re>>() { // from class: com.byazt.ya.mi.7
                /* JADX WARN: Can't rename method to resolve collision */
                @Override // java.util.concurrent.Callable
                public sl<re> call() throws Exception {
                    return new sl<>(re.this);
                }
            });
        }
        if (str != null) {
            Map<String, t<re>> map = st;
            if (map.containsKey(str)) {
                return map.get(str);
            }
        }
        t<re> tVar = new t<>(callable);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            tVar.st(new m<re>() { // from class: com.byazt.ya.mi.2
                @Override // com.byazt.ya.m
                public void st(re reVar) {
                    mi.st.remove(str);
                    atomicBoolean.set(true);
                    if (mi.st.size() == 0) {
                        mi.ix(true);
                    }
                }
            });
            tVar.l(new m<Throwable>() { // from class: com.byazt.ya.mi.3
                @Override // com.byazt.ya.m
                public void st(Throwable th) {
                    mi.st.remove(str);
                    atomicBoolean.set(true);
                    if (mi.st.size() == 0) {
                        mi.ix(true);
                    }
                }
            });
            if (!atomicBoolean.get()) {
                Map<String, t<re>> map2 = st;
                map2.put(str, tVar);
                if (map2.size() == 1) {
                    ix(false);
                }
            }
        }
        return tVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void ix(boolean z) {
        ArrayList arrayList = new ArrayList(ix);
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList.get(i);
        }
    }
}
