package com.kwad.sdk.resourceCache;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import com.huawei.openalliance.ad.views.PPSLabelView;
import com.kwad.sdk.core.download.a;
import com.kwad.sdk.core.network.f;
import com.kwad.sdk.core.network.l;
import com.kwad.sdk.core.network.o;
import com.kwad.sdk.core.response.model.BaseResultData;
import com.kwad.sdk.resourceCache.model.WarmUpResponse;
import com.kwad.sdk.service.ServiceProvider;
import com.kwad.sdk.utils.an;
import com.kwad.sdk.utils.aq;
import com.kwad.sdk.utils.bi;
import com.kwad.sdk.utils.cg;
import com.kwad.sdk.utils.i;
import com.kwad.sdk.utils.u;
import com.kwad.sdk.wrapper.m;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import org.json.JSONObject;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes6.dex */
public final class b {
    private static volatile SharedPreferences Gl;
    private static int bmH;
    private static int bmI;
    private static int bmJ;
    public static WarmUpResponse.WarmupVideos warmupVideos = new WarmUpResponse.WarmupVideos();
    public static WarmUpResponse.WarmupImages warmupImages = new WarmUpResponse.WarmupImages();
    public static WarmUpResponse.WarmupZips warmupZips = new WarmUpResponse.WarmupZips();
    private static final Object mLock = new Object();
    private static ConcurrentHashMap<String, WarmUpResponse.ResourceItem> bmG = new ConcurrentHashMap<>();

    public interface a {
    }

    private static void M(File file) {
        if (file == null || !file.exists()) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "指定的文件夹不存在: " + file);
            return;
        }
        if (!file.isDirectory()) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "指定的路径不是一个文件夹: " + file);
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    M(file2);
                } else if (file2.delete()) {
                    com.kwad.sdk.core.d.c.d("WarmUpManager", "文件已删除: " + file2.getAbsolutePath());
                } else {
                    com.kwad.sdk.core.d.c.e("WarmUpManager", "删除文件失败: " + file2.getAbsolutePath());
                }
            }
        }
        if (file.delete()) {
            com.kwad.sdk.core.d.c.d("WarmUpManager", "文件夹已删除: " + file.getAbsolutePath());
        } else {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "删除文件夹失败: " + file.getAbsolutePath());
        }
    }

    public static void N(File file) {
        if (file == null || !file.exists()) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "指定的文件夹不存在: " + file);
            return;
        }
        if (!file.isDirectory()) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "指定的路径不是一个文件夹: " + file);
            return;
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    N(file2);
                } else if (file2.delete()) {
                    com.kwad.sdk.core.d.c.d("WarmUpManager", "文件已删除: " + file2.getAbsolutePath());
                } else {
                    com.kwad.sdk.core.d.c.e("WarmUpManager", "删除文件失败: " + file2.getAbsolutePath());
                }
            }
        }
        if (file.delete()) {
            com.kwad.sdk.core.d.c.d("WarmUpManager", "文件夹已删除: " + file.getAbsolutePath());
        } else {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "删除文件夹失败: " + file.getAbsolutePath());
        }
    }

    private static String P(Context context, String str) {
        String eG = cg.eG(context);
        if (eG == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(eG);
        String str2 = File.separator;
        sb.append(str2);
        sb.append("warmup");
        sb.append(str2);
        sb.append(str);
        return sb.toString();
    }

    private static void TJ() {
        Iterator<String> it = bmG.keySet().iterator();
        while (it.hasNext()) {
            WarmUpResponse.ResourceItem resourceItem = bmG.get(it.next());
            if (resourceItem != null && resourceItem.endTime < System.currentTimeMillis()) {
                hy(resourceItem.cachePath);
                it.remove();
            }
        }
    }

    private static void a(WarmUpResponse.ResourceItem resourceItem) {
        if (resourceItem == null) {
            return;
        }
        if (resourceItem.isZip) {
            M(new File(resourceItem.zipDir));
        } else {
            hy(resourceItem.cachePath);
        }
    }

    public static ArrayList<WarmUpResponse.ResourceItem> b(ArrayList<WarmUpResponse.ResourceItem> arrayList) {
        ArrayList<WarmUpResponse.ResourceItem> arrayList2 = new ArrayList<>(arrayList);
        long currentTimeMillis = System.currentTimeMillis();
        synchronized (mLock) {
            try {
                Iterator<WarmUpResponse.ResourceItem> it = arrayList2.iterator();
                while (it.hasNext()) {
                    WarmUpResponse.ResourceItem next = it.next();
                    if (next != null && bmG.containsKey(next.resourceKey)) {
                        WarmUpResponse.ResourceItem resourceItem = bmG.get(next.resourceKey);
                        if (resourceItem != null) {
                            if (next.endTime < currentTimeMillis) {
                                a(resourceItem);
                                bmG.remove(next.resourceKey);
                                it.remove();
                            } else if (resourceItem.isCached && resourceItem.md5.equals(next.md5)) {
                                resourceItem.endTime = next.endTime;
                                it.remove();
                            } else {
                                a(resourceItem);
                            }
                        }
                    } else if (next == null || next.endTime < currentTimeMillis) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Collections.sort(arrayList2, new Comparator<WarmUpResponse.ResourceItem>() { // from class: com.kwad.sdk.resourceCache.b.3
            private static int a(WarmUpResponse.ResourceItem resourceItem2, WarmUpResponse.ResourceItem resourceItem3) {
                return Integer.compare(resourceItem3.priority, resourceItem2.priority);
            }

            @Override // java.util.Comparator
            public final /* synthetic */ int compare(WarmUpResponse.ResourceItem resourceItem2, WarmUpResponse.ResourceItem resourceItem3) {
                return a(resourceItem2, resourceItem3);
            }
        });
        return arrayList2;
    }

    private static void c(WarmUpResponse.ResourceItem resourceItem) {
        new WarmUpResponse.ResourceItem();
        resourceItem.isCached = true;
        synchronized (mLock) {
            bmG.put(resourceItem.resourceKey, resourceItem);
        }
        if (Gl != null) {
            SharedPreferences.Editor edit = Gl.edit();
            edit.putString(resourceItem.resourceKey, resourceItem.toJson().toString());
            edit.apply();
        }
    }

    public static void cH(Context context) {
        com.kwad.sdk.core.d.c.d("WarmUpManager", "requestWarmUp call");
        Gl = context.getSharedPreferences("ksadsdk_warmup_resource", 0);
        initData();
        new l<com.kwad.sdk.resourceCache.a, WarmUpResponse>() { // from class: com.kwad.sdk.resourceCache.b.1
            @NonNull
            private static com.kwad.sdk.resourceCache.a TO() {
                return new com.kwad.sdk.resourceCache.a();
            }

            @NonNull
            private static WarmUpResponse hA(String str) {
                JSONObject jSONObject = new JSONObject(str);
                WarmUpResponse warmUpResponse = new WarmUpResponse();
                warmUpResponse.parseJson(jSONObject);
                return warmUpResponse;
            }

            @Override // com.kwad.sdk.core.network.a
            @NonNull
            public final /* synthetic */ f createRequest() {
                return TO();
            }

            @Override // com.kwad.sdk.core.network.l
            @NonNull
            public final /* synthetic */ WarmUpResponse parseData(String str) {
                return hA(str);
            }
        }.request(new o<com.kwad.sdk.resourceCache.a, WarmUpResponse>() { // from class: com.kwad.sdk.resourceCache.b.2
            private void a(@NonNull final WarmUpResponse warmUpResponse) {
                try {
                    if (warmUpResponse.cleanResourceWarmup) {
                        b.Gl.edit().clear().apply();
                        b.bmG.clear();
                        b.N(new File(m.XP().getExternalCacheDir() + "/com.ksad.warmup/"));
                        return;
                    }
                    int unused = b.bmH = warmUpResponse.minWarmupDiskSize;
                    int unused2 = b.bmI = (int) (b.m(new File(m.XP().getExternalCacheDir() + "/com.ksad.warmup/")) / 1048576.0d);
                    int unused3 = b.bmJ = b.bmH - b.bmI;
                    com.kwad.sdk.core.d.c.d("WarmUpManager", "可用空间上限: " + b.bmH + "MB剩余可用空间: " + b.bmJ + "MB本地已使用空间: " + b.bmI + "MB");
                    b(warmUpResponse);
                    i.execute(new bi() { // from class: com.kwad.sdk.resourceCache.b.2.1
                        @Override // com.kwad.sdk.utils.bi
                        public final void doTask() {
                            WarmUpResponse warmUpResponse2 = warmUpResponse;
                            if (!warmUpResponse2.disableZipWarmup) {
                                WarmUpResponse.WarmupZips warmupZips2 = warmUpResponse2.warmupZips;
                                b.warmupZips = warmupZips2;
                                b.a(b.b(warmupZips2.zips), 3, null);
                            }
                            WarmUpResponse warmUpResponse3 = warmUpResponse;
                            if (!warmUpResponse3.disableImageWarmup) {
                                WarmUpResponse.WarmupImages warmupImages2 = warmUpResponse3.warmupImages;
                                b.warmupImages = warmupImages2;
                                b.a(b.b(warmupImages2.images), 2, null);
                            }
                            WarmUpResponse warmUpResponse4 = warmUpResponse;
                            if (!warmUpResponse4.disableVideoWarmup) {
                                WarmUpResponse.WarmupVideos warmupVideos2 = warmUpResponse4.warmupVideos;
                                b.warmupVideos = warmupVideos2;
                                b.a(b.b(warmupVideos2.videos), 1, null);
                            }
                            com.kwad.sdk.core.d.c.d("WarmUpManager", "checklist: " + b.bmG.size() + b.warmupZips.zips.size() + b.warmupImages.images.size() + b.warmupVideos.videos.size());
                        }
                    });
                } catch (Throwable th) {
                    ServiceProvider.reportSdkCaughtException(th);
                }
            }

            private static void b(WarmUpResponse warmUpResponse) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(warmUpResponse.warmupZips.zips);
                arrayList.addAll(warmUpResponse.warmupImages.images);
                arrayList.addAll(warmUpResponse.warmupVideos.videos);
                b.bmG.values();
                c.a(arrayList, new ArrayList(b.bmG.values()), b.bmJ);
                arrayList.clear();
            }

            private static void hB(String str) {
                com.kwad.sdk.core.d.c.d("WarmUpManager", "onError: " + str);
            }

            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            public final /* synthetic */ void onError(@NonNull f fVar, int i, String str) {
                hB(str);
            }

            @Override // com.kwad.sdk.core.network.o, com.kwad.sdk.core.network.g
            public final /* synthetic */ void onSuccess(@NonNull f fVar, @NonNull BaseResultData baseResultData) {
                a((WarmUpResponse) baseResultData);
            }
        });
    }

    public static /* synthetic */ int fJ(int i) {
        int i2 = bmJ - i;
        bmJ = i2;
        return i2;
    }

    private static void hy(String str) {
        com.kwad.sdk.core.d.c.d("WarmUpManager", "deleteCacheFile call " + str);
        if (str == null || str.isEmpty()) {
            return;
        }
        File file = new File(str);
        if (!file.exists()) {
            com.kwad.sdk.core.d.c.d("WarmUpManager", "Cache file does not exist: " + str);
        } else if (file.delete()) {
            com.kwad.sdk.core.d.c.d("WarmUpManager", "Cache file deleted: " + str);
        } else {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "Failed to delete cache file: " + str);
        }
    }

    private static void hz(String str) {
        if (!str.matches("[a-zA-Z0-9_-]+")) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "Invalid zipname: " + str);
            return;
        }
        String str2 = m.XP().getExternalCacheDir() + "/com.ksad.warmup/zip/" + str + ".zip";
        if (!new File(str2).exists()) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "File does not exist: " + str2);
            return;
        }
        String str3 = m.XP().getExternalCacheDir() + "/com.ksad.warmup/zip/" + str;
        String P = P(m.XP(), str);
        if (P == null) {
            return;
        }
        File file = new File(P);
        if (!file.exists()) {
            file.mkdirs();
        }
        try {
            ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(str2));
            try {
                for (ZipEntry nextEntry = zipInputStream.getNextEntry(); nextEntry != null && !nextEntry.getName().startsWith("__MACOSX/") && !nextEntry.getName().startsWith("._"); nextEntry = zipInputStream.getNextEntry()) {
                    String str4 = P + File.separator + nextEntry.getName();
                    if (nextEntry.isDirectory()) {
                        new File(str4).mkdir();
                    } else {
                        a(zipInputStream, str4);
                    }
                    zipInputStream.closeEntry();
                    com.kwad.sdk.core.d.c.d("WarmUpManager", "unzip: 文件已解压 " + str4);
                }
                u.e(file, new File(str3));
                zipInputStream.close();
            } finally {
            }
        } catch (FileNotFoundException e) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "unzip: FileNotFoundException: " + e.getMessage());
        } catch (IOException e2) {
            com.kwad.sdk.core.d.c.e("WarmUpManager", "unzip: IOException: " + e2.getMessage());
            com.kwad.sdk.core.d.c.printStackTrace(e2);
        }
    }

    private static void initData() {
        Map<String, ?> all = Gl.getAll();
        ArrayList arrayList = new ArrayList();
        if (all == null || all.isEmpty()) {
            return;
        }
        for (String str : all.keySet()) {
            WarmUpResponse.ResourceItem resourceItem = new WarmUpResponse.ResourceItem();
            try {
                Object obj = all.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (TextUtils.isEmpty(str2)) {
                        continue;
                    } else {
                        resourceItem.parseJson(new JSONObject(str2));
                        if (!TextUtils.isEmpty(resourceItem.resourceKey) && !TextUtils.isEmpty(resourceItem.cachePath)) {
                            if ((resourceItem.isZip ? new File(resourceItem.zipDir) : new File(resourceItem.cachePath)).exists()) {
                                synchronized (mLock) {
                                    bmG.put(str, resourceItem);
                                }
                            } else {
                                arrayList.add(resourceItem.resourceKey);
                                com.kwad.sdk.core.d.c.d("WarmUpManager", "Remove null file list " + resourceItem.resourceKey);
                            }
                        }
                    }
                } else {
                    continue;
                }
            } catch (Exception e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        SharedPreferences.Editor edit = Gl.edit();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            edit.remove((String) it.next());
        }
        edit.apply();
    }

    public static long m(File file) {
        long m;
        long j = 0;
        if (file == null) {
            return 0L;
        }
        if (!file.isDirectory()) {
            if (file.isFile()) {
                return file.length();
            }
            return 0L;
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length == 0) {
            return 0L;
        }
        for (File file2 : listFiles) {
            if (file2.isFile()) {
                m = file2.length();
            } else if (file2.isDirectory()) {
                m = m(file2);
            }
            j += m;
        }
        return j;
    }

    @AnyThread
    public static int a(List<WarmUpResponse.ResourceItem> list, int i, a aVar) {
        if (list == null || list.isEmpty()) {
            return -1;
        }
        int i2 = 0;
        for (WarmUpResponse.ResourceItem resourceItem : list) {
            if (resourceItem != null) {
                String str = resourceItem.url;
                if (bmJ >= resourceItem.downloadSize && !TextUtils.isEmpty(resourceItem.md5) && !TextUtils.isEmpty(str) && (i != 1 || aq.isWifiConnected(ServiceProvider.getContext()) || !warmupVideos.wifiOnly)) {
                    File a2 = a(i, resourceItem);
                    try {
                        com.kwad.sdk.core.d.c.d("WarmUpManager", "save: 文件开始 " + a2);
                        c.a(resourceItem, i);
                        if (com.kwad.sdk.core.download.a.a(str, a2, new a.InterfaceC0785a() { // from class: com.kwad.sdk.resourceCache.b.4
                            @Override // com.kwad.sdk.core.download.a.InterfaceC0785a
                            public final void A(int i3, int i4) {
                                com.kwad.sdk.core.d.c.d("WarmUpManager", "save: 文件下载中 " + i3 + PPSLabelView.Code + i4);
                            }

                            @Override // com.kwad.sdk.core.download.a.InterfaceC0785a
                            public final boolean B(int i3, int i4) {
                                com.kwad.sdk.core.d.c.d("WarmUpManager", "save: 文件开始下载 " + i3 + PPSLabelView.Code + i4);
                                int i5 = i4 / 1048576;
                                if (i5 <= b.bmJ) {
                                    return true;
                                }
                                com.kwad.sdk.core.d.c.d("WarmUpManager", "磁盘空间不足! 需要至少 " + i5 + " MB 当前可用空间: " + b.bmJ + " MB");
                                return false;
                            }

                            @Override // com.kwad.sdk.core.download.a.InterfaceC0785a
                            public final void C(int i3, int i4) {
                                com.kwad.sdk.core.d.c.d("WarmUpManager", "save: 文件下载完成 " + i3 + PPSLabelView.Code + i4);
                                b.fJ(i4 / 1048576);
                            }
                        }, false)) {
                            com.kwad.sdk.core.d.c.d("WarmUpManager", "save: 文件已下载 " + a2);
                            if (!TextUtils.equals(an.getFileMD5Digest(a2), resourceItem.md5)) {
                                com.kwad.sdk.core.d.c.d("WarmUpManager", "save: md5校验失败 " + a2);
                                c.b(resourceItem, i);
                                hy(a2.getAbsolutePath());
                            } else {
                                c.c(resourceItem, i);
                                c(resourceItem);
                            }
                        }
                        TJ();
                    } catch (IOException e) {
                        com.kwad.sdk.core.d.c.d("WarmUpManager", "save: 文件失败 ");
                        c.a(resourceItem, i, 0, e.getMessage());
                        com.kwad.sdk.core.d.c.printStackTrace(e);
                    }
                    i2++;
                }
            }
        }
        if (i == 3) {
            try {
                Iterator<WarmUpResponse.ResourceItem> it = warmupZips.zips.iterator();
                while (it.hasNext()) {
                    WarmUpResponse.ResourceItem next = it.next();
                    hz(next.resourceKey);
                    hy(next.cachePath);
                }
            } catch (IOException e2) {
                com.kwad.sdk.core.d.c.printStackTrace(e2);
            }
        }
        return i2;
    }

    private static String b(WarmUpResponse.ResourceItem resourceItem) {
        if (resourceItem == null || TextUtils.isEmpty(resourceItem.url)) {
            com.kwad.sdk.core.d.c.d("WarmUpManager", "warmupItem or url is null");
            return null;
        }
        String str = resourceItem.url;
        int lastIndexOf = str.lastIndexOf(46);
        if (lastIndexOf != -1 && lastIndexOf < str.length() - 1) {
            return str.substring(lastIndexOf);
        }
        com.kwad.sdk.core.d.c.d("WarmUpManager", "No file extension found in URL: " + str);
        return null;
    }

    private static File a(int i, WarmUpResponse.ResourceItem resourceItem) {
        String str;
        File file = new File(m.XP().getExternalCacheDir(), "/com.ksad.warmup/");
        if (!file.exists()) {
            file.mkdirs();
        }
        if (i == 1) {
            str = "video/";
        } else if (i == 2) {
            str = "image/";
        } else if (i != 3) {
            str = "";
        } else {
            str = "zip/";
        }
        String b = b(resourceItem);
        File file2 = new File(file, str);
        if (!file2.exists()) {
            file2.mkdirs();
        }
        File file3 = new File(file2, resourceItem.resourceKey + b);
        if (!file3.exists()) {
            try {
                File parentFile = file3.getParentFile();
                Objects.requireNonNull(parentFile);
                if (!parentFile.exists()) {
                    file3.getParentFile().mkdirs();
                }
                file3.createNewFile();
            } catch (IOException e) {
                com.kwad.sdk.core.d.c.printStackTrace(e);
            }
        }
        if (i == 3) {
            resourceItem.isZip = true;
            resourceItem.zipDir = file2.getAbsolutePath() + "/" + resourceItem.resourceKey;
        }
        resourceItem.cachePath = file3.getAbsolutePath();
        return file3;
    }

    private static void a(ZipInputStream zipInputStream, String str) {
        StringBuilder sb;
        FileOutputStream fileOutputStream;
        File file = new File(str);
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                fileOutputStream = new FileOutputStream(file);
            } catch (Throwable th) {
                th = th;
            }
        } catch (EOFException e) {
            e = e;
        } catch (IOException e2) {
            e = e2;
        }
        try {
            byte[] bArr = new byte[4096];
            while (true) {
                int read = zipInputStream.read(bArr);
                if (read != -1) {
                    fileOutputStream.write(bArr, 0, read);
                } else {
                    try {
                        fileOutputStream.close();
                        return;
                    } catch (IOException e3) {
                        e = e3;
                        com.kwad.sdk.core.d.c.printStackTrace(e);
                        sb = new StringBuilder("extractFile: FileOutputStream close error: ");
                        sb.append(e.getMessage());
                        com.kwad.sdk.core.d.c.e("WarmUpManager", sb.toString());
                    }
                }
            }
        } catch (EOFException e4) {
            e = e4;
            fileOutputStream2 = fileOutputStream;
            com.kwad.sdk.core.d.c.e("WarmUpManager", "extractFile: EOFException: " + e.getMessage());
            if (file.exists()) {
                file.delete();
            }
            com.kwad.sdk.core.d.c.printStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e5) {
                    e = e5;
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                    sb = new StringBuilder("extractFile: FileOutputStream close error: ");
                    sb.append(e.getMessage());
                    com.kwad.sdk.core.d.c.e("WarmUpManager", sb.toString());
                }
            }
        } catch (IOException e6) {
            e = e6;
            fileOutputStream2 = fileOutputStream;
            com.kwad.sdk.core.d.c.e("WarmUpManager", "extractFile: IOException: " + e.getMessage());
            if (file.exists()) {
                file.delete();
            }
            com.kwad.sdk.core.d.c.printStackTrace(e);
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e7) {
                    e = e7;
                    com.kwad.sdk.core.d.c.printStackTrace(e);
                    sb = new StringBuilder("extractFile: FileOutputStream close error: ");
                    sb.append(e.getMessage());
                    com.kwad.sdk.core.d.c.e("WarmUpManager", sb.toString());
                }
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException e8) {
                    com.kwad.sdk.core.d.c.printStackTrace(e8);
                    com.kwad.sdk.core.d.c.e("WarmUpManager", "extractFile: FileOutputStream close error: " + e8.getMessage());
                }
            }
            throw th;
        }
    }
}
