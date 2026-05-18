package com.zjwh.android_wh_physicalfitness.utils;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Environment;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.pangle.provider.ContentProviderManager;
import com.cdo.oaps.ad.OapsKey;
import com.huawei.openalliance.ad.constant.br;
import com.tencent.bugly.crashreport.CrashReport;
import com.tencent.connect.share.QzonePublish;
import com.zjwh.android_wh_physicalfitness.application.MyApplication;
import com.zjwh.android_wh_physicalfitness.common.BaseActivity;
import com.zjwh.android_wh_physicalfitness.config.MyKey;
import com.zjwh.android_wh_physicalfitness.config.PictureMimeType;
import com.zjwh.android_wh_physicalfitness.entity.response.UploadVideoBean;
import com.zjwh.android_wh_physicalfitness.httpmanager.net.HttpCallback;
import com.zjwh.android_wh_physicalfitness.net.CommonApiManager;
import com.zjwh.android_wh_physicalfitness.net.DiscoveryApiManager;
import com.zjwh.android_wh_physicalfitness.utils.pic.PictureUtils;
import com.zjwh.android_wh_physicalfitness.utils.rundata.EncryptionHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;
import javax.crypto.SecretKey;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.xutils.common.util.MD5;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0007\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000b\u001a\u00020\u0004H\u0007J\u0010\u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eH\u0002J\u0016\u0010\u000f\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u0012\u0010\u0014\u001a\u00020\u000e2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007J \u0010\u0016\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u000eH\u0002J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\t2\b\u0010\u001c\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0004J\u000e\u0010\u001f\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0004J\u0010\u0010 \u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0010\u0010!\u001a\u00020\u00102\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u000eH\u0002J\u0010\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u000eH\u0007J\u0010\u0010%\u001a\u00020\u00102\b\u0010\r\u001a\u0004\u0018\u00010\u000eJ\u0010\u0010%\u001a\u00020\u00102\b\u0010\u0015\u001a\u0004\u0018\u00010\u0004J\u001e\u0010%\u001a\u00020\u00102\u0016\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00040'j\b\u0012\u0004\u0012\u00020\u0004`(J\u000e\u0010)\u001a\u00020\u00042\u0006\u0010*\u001a\u00020+J\u000e\u0010,\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010-\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010.\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010/\u001a\u00020\u001bJ\u000e\u00100\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0016\u00101\u001a\u00020+2\u0006\u0010\b\u001a\u00020\tH\u0086@¢\u0006\u0002\u0010\u0011J\u0010\u00102\u001a\u00020+2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0004J\u0012\u00103\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\tH\u0002J\u001a\u00104\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002J\u0018\u00105\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0018J\u000e\u00106\u001a\u00020+2\u0006\u0010\u0015\u001a\u00020\u0004J\u000e\u00107\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u000eJ\u000e\u00108\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u001a\u00109\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u001c\u001a\u00020\u0018H\u0002J\u000e\u0010:\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010;\u001a\u00020\u001b2\u0006\u0010\b\u001a\u00020\tH\u0002J\u000e\u0010<\u001a\u00020\u001b2\u0006\u0010=\u001a\u00020\u0004J\u0012\u0010>\u001a\u00020\u001b2\b\u0010?\u001a\u0004\u0018\u00010\u0004H\u0007J\u001a\u0010@\u001a\u0004\u0018\u00010\u00042\u0006\u0010=\u001a\u00020\u00042\b\b\u0002\u0010A\u001a\u00020\u001bJ\u000e\u0010B\u001a\u00020\u00102\u0006\u0010\r\u001a\u00020\u000eJ \u0010C\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010=\u001a\u00020\u00042\u0006\u0010D\u001a\u00020\u0004J\u0018\u0010E\u001a\u00020\u00102\b\u0010F\u001a\u0004\u0018\u00010\u00042\u0006\u0010G\u001a\u00020\u0004JF\u0010H\u001a\u00020\u00102\u0006\u0010I\u001a\u00020J2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u000e0K2\u0006\u0010L\u001a\u00020M2\u0006\u0010N\u001a\u00020M2\u0016\u0010O\u001a\u0012\u0012\f\u0012\n\u0012\u0004\u0012\u00020M\u0018\u00010K\u0018\u00010PH\u0007J8\u0010Q\u001a\u00020\u00102\n\u0010R\u001a\u0006\u0012\u0002\b\u00030S2\u0006\u0010T\u001a\u00020\u000e2\u0006\u0010U\u001a\u00020\u00042\u0012\b\u0002\u0010O\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0018\u00010PH\u0007JD\u0010V\u001a\u00020\u00102\u0006\u0010I\u001a\u00020J2\u0006\u0010W\u001a\u00020\u000e2\b\u0010X\u001a\u0004\u0018\u00010\u000e2\u0006\u0010Y\u001a\u00020M2\u0006\u0010L\u001a\u00020M2\u0010\u0010O\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010Z\u0018\u00010PH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/FileUtil;", "", "()V", "EXTERNAL_STORAGE_PERMISSION", "", "JPEG_FILE_PREFIX", "JPEG_FILE_SUFFIX", "cacheMediaFile", "context", "Landroid/content/Context;", "fileUri", "originalFilePath", "calculateHash", "file", "Ljava/io/File;", "cleanCache", "", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "clearDirectory", "dir", "convertFilePathToFile", "filePath", "copy", "srcUri", "Landroid/net/Uri;", "dstFile", "copyFileToDir", "", ContentProviderManager.PROVIDER_URI, "createDir", "dirPath", "createFile", "createTmpFile", "deleteDir", "deleteDirectory", "deleteFD", IjkMediaPlayer.OnNativeInvokeListener.ARG_FD, "deleteFile", "fileList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "formatFileSize", OapsKey.KEY_SIZE, "", "getAiVideoCachePath", "getApplicationSdcardPath", "getCacheDirectory", "preferExternal", "getCachePath", "getCacheSize", "getDirSize", "getExternalCacheDir", "getFileName", "getFilePathByUri", "getFileSize", "getFileSuffixName", "getImageCachePath", "getPathFromContentUri", "getVideoCachePath", "hasExternalStoragePermission", "isImageFile", "fileName", "onCheckFileExists", "path", "readDataFile", "isPost", "recursionDeleteFile", "saveDataFile", "content", "unZipFile", "fromPath", "toPath", "uploadFile", "scope", "Lkotlinx/coroutines/CoroutineScope;", "", "uploadBusinessType", "", "uploadFileType", br.f.s, "Lcom/zjwh/android_wh_physicalfitness/httpmanager/net/HttpCallback;", "uploadImage", "baseActivity", "Lcom/zjwh/android_wh_physicalfitness/common/BaseActivity;", "imgFile", "uploadImageType", "uploadVideoFile", "videoFile", "thumbnailFile", QzonePublish.PUBLISH_TO_QZONE_VIDEO_DURATION, "Lcom/zjwh/android_wh_physicalfitness/entity/response/UploadVideoBean;", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nFileUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileUtil.kt\ncom/zjwh/android_wh_physicalfitness/utils/FileUtil\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 Uri.kt\nandroidx/core/net/UriKt\n*L\n1#1,770:1\n1855#2,2:771\n1#3:773\n29#4:774\n*S KotlinDebug\n*F\n+ 1 FileUtil.kt\ncom/zjwh/android_wh_physicalfitness/utils/FileUtil\n*L\n110#1:771,2\n605#1:774\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class FileUtil {

    @NotNull
    private static final String EXTERNAL_STORAGE_PERMISSION = "android.permission.WRITE_EXTERNAL_STORAGE";

    @NotNull
    public static final FileUtil INSTANCE = new FileUtil();

    @NotNull
    private static final String JPEG_FILE_PREFIX = "IMG_";

    @NotNull
    private static final String JPEG_FILE_SUFFIX = ".jpg";

    private FileUtil() {
    }

    @JvmStatic
    @Nullable
    public static final String cacheMediaFile(@NotNull Context context, @Nullable String fileUri, @NotNull String originalFilePath) {
        String substring;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(originalFilePath, "originalFilePath");
        if (TextUtils.isEmpty(fileUri)) {
            return null;
        }
        int lastIndexOf$default = StringsKt.lastIndexOf$default((CharSequence) originalFilePath, com.alibaba.idst.nui.FileUtil.FILE_EXTENSION_SEPARATOR, 0, false, 6, (Object) null);
        if (lastIndexOf$default == -1) {
            substring = "";
        } else {
            substring = originalFilePath.substring(lastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        }
        String str = MyKey.VIDEO_SAVE_PATH + MD5.md5(fileUri) + substring;
        if (new File(str).exists()) {
            return str;
        }
        INSTANCE.copyFileToDir(context, fileUri, str);
        return str;
    }

    private final String calculateHash(File file) {
        byte[] bytes = FilesKt.readText$default(file, null, 1, null).getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        byte[] digest = MessageDigest.getInstance("SHA-256").digest(bytes);
        Intrinsics.checkNotNull(digest);
        return ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) new Function1<Byte, CharSequence>() { // from class: com.zjwh.android_wh_physicalfitness.utils.FileUtil$calculateHash$1
            @NotNull
            public final CharSequence invoke(byte b) {
                String format = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(b)}, 1));
                Intrinsics.checkNotNullExpressionValue(format, "format(...)");
                return format;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Byte b) {
                return invoke(b.byteValue());
            }
        }, 30, (Object) null);
    }

    private final void clearDirectory(File dir) {
        File[] listFiles = dir.listFiles();
        if (listFiles != null) {
            for (File file : listFiles) {
                if (file.isDirectory()) {
                    Intrinsics.checkNotNull(file);
                    deleteDirectory(file);
                } else {
                    file.delete();
                }
            }
        }
    }

    @JvmStatic
    @NotNull
    public static final File convertFilePathToFile(@Nullable String filePath) {
        Uri parse = filePath != null ? Uri.parse(filePath) : null;
        if (SdkVersionUtil.greaterOrEqualQ()) {
            if (StringsKt.equals("content", parse != null ? parse.getScheme() : null, true)) {
                return new File(PictureUtils.parseImagePathToAndroidQ(MyApplication.INSTANCE.getMInstance(), filePath, System.currentTimeMillis() + ".jpg"));
            }
        }
        return new File(filePath);
    }

    private final void copy(Context context, Uri srcUri, File dstFile) {
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(srcUri);
            if (openInputStream == null) {
                return;
            }
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(dstFile);
                try {
                    ByteStreamsKt.copyTo$default(openInputStream, fileOutputStream, 0, 2, null);
                    CloseableKt.closeFinally(fileOutputStream, null);
                    CloseableKt.closeFinally(openInputStream, null);
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @JvmStatic
    @NotNull
    public static final File createTmpFile(@NotNull Context context) throws IOException {
        File cacheDirectory;
        Intrinsics.checkNotNullParameter(context, "context");
        if (TextUtils.equals(Environment.getExternalStorageState(), "mounted")) {
            cacheDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM);
            Intrinsics.checkNotNullExpressionValue(cacheDirectory, "getExternalStoragePublicDirectory(...)");
            if (!cacheDirectory.exists()) {
                cacheDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM + "/Camera");
                Intrinsics.checkNotNullExpressionValue(cacheDirectory, "getExternalStoragePublicDirectory(...)");
                if (!cacheDirectory.exists()) {
                    cacheDirectory = INSTANCE.getCacheDirectory(context, true);
                }
            }
        } else {
            cacheDirectory = INSTANCE.getCacheDirectory(context, true);
        }
        File createTempFile = File.createTempFile(JPEG_FILE_PREFIX, ".jpg", cacheDirectory);
        Intrinsics.checkNotNullExpressionValue(createTempFile, "createTempFile(...)");
        return createTempFile;
    }

    private final boolean deleteDirectory(File dir) {
        clearDirectory(dir);
        return dir.delete();
    }

    @JvmStatic
    public static final boolean deleteFD(@NotNull File fd) {
        Intrinsics.checkNotNullParameter(fd, "fd");
        if (fd.exists()) {
            return fd.isDirectory() ? INSTANCE.deleteDirectory(fd) : fd.delete();
        }
        return false;
    }

    @JvmStatic
    @Nullable
    public static final File getApplicationSdcardPath(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        return externalFilesDir == null ? context.getFilesDir() : externalFilesDir;
    }

    private final File getExternalCacheDir(Context context) {
        File file = new File(new File(new File(new File(Environment.getExternalStorageDirectory(), "Android"), "data"), context.getPackageName()), "cache");
        if (!file.exists()) {
            if (!file.mkdirs()) {
                return null;
            }
            try {
                new File(file, ".nomedia").createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return file;
    }

    private final String getFileName(Context context, Uri uri) {
        String str;
        Cursor query = context.getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
        if (query != null) {
            Cursor cursor = query;
            try {
                Cursor cursor2 = cursor;
                str = cursor2.moveToFirst() ? cursor2.getString(cursor2.getColumnIndexOrThrow("_display_name")) : null;
                Unit unit = Unit.INSTANCE;
                CloseableKt.closeFinally(cursor, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    CloseableKt.closeFinally(cursor, th);
                    throw th2;
                }
            }
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        String path = uri.getPath();
        return path != null ? new File(path).getName() : null;
    }

    private final String getPathFromContentUri(Context context, Uri uri) {
        String fileName = getFileName(context, uri);
        File externalCacheDir = context.getExternalCacheDir();
        if (fileName == null || externalCacheDir == null) {
            return null;
        }
        File file = new File(externalCacheDir, fileName);
        copy(context, uri, file);
        return file.getAbsolutePath();
    }

    private final boolean hasExternalStoragePermission(Context context) {
        return context.checkCallingOrSelfPermission("android.permission.WRITE_EXTERNAL_STORAGE") == 0;
    }

    @JvmStatic
    public static final boolean onCheckFileExists(@Nullable String path) {
        if (path == null) {
            return false;
        }
        return new File(path).exists();
    }

    public static /* synthetic */ String readDataFile$default(FileUtil fileUtil, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return fileUtil.readDataFile(str, z);
    }

    @JvmStatic
    public static final void uploadFile(@NotNull CoroutineScope scope, @NotNull List<? extends File> fileList, int uploadBusinessType, int uploadFileType, @Nullable HttpCallback<List<Integer>> listener) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        if (uploadBusinessType == 14) {
            FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadFile(fileList, String.valueOf(uploadBusinessType), String.valueOf(uploadFileType), listener), scope);
        } else {
            FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getUploadFile(fileList, String.valueOf(uploadBusinessType), String.valueOf(uploadFileType), listener), scope);
        }
    }

    @JvmStatic
    public static final void uploadImage(@NotNull BaseActivity<?> baseActivity, @NotNull File imgFile, @NotNull String uploadImageType, @Nullable HttpCallback<String> listener) {
        Intrinsics.checkNotNullParameter(baseActivity, "baseActivity");
        Intrinsics.checkNotNullParameter(imgFile, "imgFile");
        Intrinsics.checkNotNullParameter(uploadImageType, "uploadImageType");
        FlowKt.launchIn(CommonApiManager.INSTANCE.getUploadImage(imgFile, uploadImageType, listener), LifecycleOwnerKt.getLifecycleScope(baseActivity));
    }

    public static /* synthetic */ void uploadImage$default(BaseActivity baseActivity, File file, String str, HttpCallback httpCallback, int i, Object obj) {
        if ((i & 8) != 0) {
            httpCallback = null;
        }
        uploadImage(baseActivity, file, str, httpCallback);
    }

    @JvmStatic
    public static final void uploadVideoFile(@NotNull CoroutineScope scope, @NotNull File videoFile, @Nullable File thumbnailFile, int videoDuration, int uploadBusinessType, @Nullable HttpCallback<UploadVideoBean> listener) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(videoFile, "videoFile");
        FlowKt.launchIn(DiscoveryApiManager.INSTANCE.getUploadVideoFile(videoFile, String.valueOf(uploadBusinessType), thumbnailFile, String.valueOf(videoDuration), listener), scope);
    }

    @Nullable
    public final Object cleanCache(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        Object withContext = BuildersKt.withContext(Dispatchers.getDefault(), new FileUtil$cleanCache$2(context, null), continuation);
        return withContext == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? withContext : Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fa A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0119 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0105 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.io.BufferedOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5, types: [java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean copyFileToDir(@org.jetbrains.annotations.NotNull android.content.Context r9, @org.jetbrains.annotations.Nullable java.lang.String r10, @org.jetbrains.annotations.NotNull java.lang.String r11) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.FileUtil.copyFileToDir(android.content.Context, java.lang.String, java.lang.String):boolean");
    }

    @NotNull
    public final File createDir(@NotNull String dirPath) {
        Intrinsics.checkNotNullParameter(dirPath, "dirPath");
        File file = new File(dirPath);
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    @NotNull
    public final File createFile(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        File file = new File(filePath);
        if (file.exists()) {
            file.delete();
        }
        return file;
    }

    public final void deleteDir(@Nullable String dirPath) {
        if (dirPath != null) {
            File file = new File(dirPath);
            if (file.isDirectory()) {
                File[] listFiles = file.listFiles();
                if (listFiles != null) {
                    Intrinsics.checkNotNull(listFiles);
                    if (listFiles.length == 0) {
                        return;
                    }
                }
                for (File file2 : listFiles) {
                    INSTANCE.deleteDir(file2.getPath());
                }
            }
            file.delete();
        }
    }

    public final void deleteFile(@Nullable String filePath) {
        if (filePath != null) {
            INSTANCE.deleteFile(new File(filePath));
        }
    }

    @NotNull
    public final String formatFileSize(long size) {
        double d = size / 1024.0d;
        double d2 = d / 1024.0d;
        if (d2 < 0.1d) {
            return Utils.convertDouble5(d) + "KB";
        }
        return Utils.convertDouble5(d2) + "MB";
    }

    @NotNull
    public final String getAiVideoCachePath(@NotNull Context context) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir != null) {
            str = externalFilesDir.getAbsolutePath() + "/Movies";
        } else {
            str = "";
        }
        if (str.length() != 0) {
            return str;
        }
        return context.getFilesDir().getPath() + "/Movies";
    }

    @NotNull
    public final File getCacheDirectory(@NotNull Context context, boolean preferExternal) {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalCacheDir = (preferExternal && Intrinsics.areEqual("mounted", Environment.getExternalStorageState()) && hasExternalStoragePermission(context)) ? getExternalCacheDir(context) : null;
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        if (externalCacheDir != null) {
            return externalCacheDir;
        }
        return new File(context.getFilesDir().getPath() + context.getPackageName() + "/cache/");
    }

    @NotNull
    public final String getCachePath(@NotNull Context context) {
        String path;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!Intrinsics.areEqual("mounted", Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable()) {
            String path2 = context.getCacheDir().getPath();
            Intrinsics.checkNotNull(path2);
            return path2;
        }
        File externalCacheDir = context.getExternalCacheDir();
        String path3 = (externalCacheDir == null || (path = externalCacheDir.getPath()) == null) ? context.getCacheDir().getPath() : path;
        Intrinsics.checkNotNull(path3);
        return path3;
    }

    @Nullable
    public final Object getCacheSize(@NotNull Context context, @NotNull Continuation<? super Long> continuation) {
        return BuildersKt.withContext(Dispatchers.getDefault(), new FileUtil$getCacheSize$2(context, null), continuation);
    }

    public final long getDirSize(@Nullable String dirPath) {
        long j = 0;
        if (dirPath == null) {
            return 0L;
        }
        File file = new File(dirPath);
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] listFiles = file.listFiles();
        if (listFiles != null) {
            Intrinsics.checkNotNull(listFiles);
            if (listFiles.length == 0) {
                return 0L;
            }
        }
        for (File file2 : listFiles) {
            j += INSTANCE.getDirSize(file2.getPath());
        }
        return j;
    }

    @Nullable
    public final String getFilePathByUri(@NotNull Context context, @NotNull Uri uri) {
        String pathFromContentUri;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String scheme = uri.getScheme();
        if (scheme == null) {
            return uri.getPath();
        }
        int hashCode = scheme.hashCode();
        if (hashCode == 3143036) {
            if (scheme.equals("file")) {
                return uri.getPath();
            }
            return null;
        }
        if (hashCode != 951530617 || !scheme.equals("content")) {
            return null;
        }
        try {
            Cursor query = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
            if (query != null) {
                Cursor cursor = query;
                try {
                    Cursor cursor2 = cursor;
                    if (cursor2.moveToFirst()) {
                        String string = cursor2.getString(cursor2.getColumnIndexOrThrow("_data"));
                        CloseableKt.closeFinally(cursor, null);
                        return string;
                    }
                    Unit unit = Unit.INSTANCE;
                    CloseableKt.closeFinally(cursor, null);
                } finally {
                }
            }
            pathFromContentUri = getPathFromContentUri(context, uri);
        } catch (Exception e) {
            e.printStackTrace();
            pathFromContentUri = getPathFromContentUri(context, uri);
        }
        return pathFromContentUri;
    }

    public final long getFileSize(@NotNull String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return new File(filePath).length();
    }

    @NotNull
    public final String getFileSuffixName(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        String name = file.getName();
        Intrinsics.checkNotNull(name);
        String substring = name.substring(StringsKt.lastIndexOf$default((CharSequence) name, com.alibaba.idst.nui.FileUtil.FILE_EXTENSION_SEPARATOR, 0, false, 6, (Object) null) + 1);
        Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
        return substring;
    }

    @NotNull
    public final String getImageCachePath(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_PICTURES);
        String path = externalFilesDir != null ? externalFilesDir.getPath() : null;
        if (path != null) {
            return path;
        }
        return context.getCacheDir().getPath() + "/image";
    }

    @NotNull
    public final String getVideoCachePath(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File externalFilesDir = context.getExternalFilesDir(Environment.DIRECTORY_MOVIES);
        String path = externalFilesDir != null ? externalFilesDir.getPath() : null;
        if (path != null) {
            return path;
        }
        return context.getCacheDir().getPath() + "/video";
    }

    public final boolean isImageFile(@NotNull String fileName) {
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return StringsKt.endsWith$default(fileName, ".jpg", false, 2, (Object) null) || StringsKt.endsWith$default(fileName, PictureMimeType.PNG, false, 2, (Object) null) || StringsKt.endsWith$default(fileName, ".webp", false, 2, (Object) null);
    }

    @Nullable
    public final String readDataFile(@NotNull String fileName, boolean isPost) {
        String str;
        SecretKey secretKey;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        File file = new File(fileName);
        String parent = file.getParent();
        EncryptionHelper encryptionHelper = EncryptionHelper.INSTANCE;
        String name = file.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        File file2 = new File(parent + "/" + encryptionHelper.calculateHash(name) + ".hash");
        if (!file.exists()) {
            if (!isPost) {
                return "";
            }
            CrashReport.postCatchedException(new Throwable("跑步文件不完整 用户ID：" + UserManager.getInstance().getUId()));
            return "";
        }
        if (!file2.exists()) {
            try {
                str = AESUtils.getInstance().decrypt(FilesKt.readText$default(file, null, 1, null));
            } catch (Exception unused) {
                str = new String(FilesKt.readBytes(file), Charsets.UTF_8);
            }
            return str;
        }
        String name2 = file.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        try {
            secretKey = encryptionHelper.getSecretKey(encryptionHelper.calculateHash(name2));
        } catch (Exception unused2) {
            secretKey = null;
        }
        try {
            byte[] decryptData = secretKey != null ? EncryptionHelper.INSTANCE.decryptData(FilesKt.readBytes(file), secretKey) : EncryptionHelper.INSTANCE.decryptDataWithFixedKey(FilesKt.readBytes(file), "05df15504f394eab8dd3ab8180006a83");
            Charset UTF_8 = StandardCharsets.UTF_8;
            Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
            return new String(decryptData, UTF_8);
        } catch (Exception e) {
            CrashReport.postCatchedException(new Throwable("文件解密失败5.9.1 用户ID：" + UserManager.getInstance().getUId(), e));
            return AESUtils.getInstance().decrypt(FilesKt.readText$default(file, null, 1, null));
        }
    }

    public final void recursionDeleteFile(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        if (file.isFile()) {
            file.delete();
            return;
        }
        if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null || listFiles.length == 0) {
                file.delete();
                return;
            }
            for (File file2 : listFiles) {
                Intrinsics.checkNotNull(file2);
                recursionDeleteFile(file2);
            }
            file.delete();
        }
    }

    @Nullable
    public final File saveDataFile(@NotNull Context context, @NotNull String fileName, @NotNull String content) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(content, "content");
        File file = new File(context.getFilesDir() + "/cacheRun");
        File file2 = new File(file, fileName);
        try {
            if (!file.exists()) {
                file2.mkdirs();
            }
            if (file2.exists()) {
                file2.delete();
            }
            String encrypt = AESUtils.getInstance().encrypt(content);
            Intrinsics.checkNotNull(encrypt);
            FilesKt.writeText$default(file2, encrypt, null, 2, null);
            return file2;
        } catch (IOException e) {
            e.printStackTrace();
            CrashReport.postCatchedException(new Throwable("文件存储失败 用户ID：" + UserManager.getInstance().getUId(), e));
            return null;
        }
    }

    public final void unZipFile(@Nullable String fromPath, @NotNull String toPath) throws Exception {
        Intrinsics.checkNotNullParameter(toPath, "toPath");
        ZipInputStream zipInputStream = new ZipInputStream(new FileInputStream(fromPath));
        while (true) {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            Intrinsics.checkNotNull(nextEntry);
            if (nextEntry == null) {
                zipInputStream.close();
                return;
            }
            String name = nextEntry.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (nextEntry.isDirectory()) {
                String substring = name.substring(0, name.length() - 1);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                new File(toPath + File.separator + substring).mkdirs();
            } else {
                File file = new File(toPath + File.separator + name);
                if (!file.exists()) {
                    File parentFile = file.getParentFile();
                    if (parentFile != null) {
                        parentFile.mkdirs();
                    }
                    file.createNewFile();
                }
                FileOutputStream fileOutputStream = new FileOutputStream(file);
                byte[] bArr = new byte[1024];
                while (true) {
                    int read = zipInputStream.read(bArr);
                    if (read == -1) {
                        break;
                    }
                    fileOutputStream.write(bArr, 0, read);
                    fileOutputStream.flush();
                }
                fileOutputStream.close();
            }
        }
    }

    public final void deleteFile(@Nullable File file) {
        if (file == null || !file.exists()) {
            return;
        }
        file.delete();
    }

    public final void deleteFile(@NotNull ArrayList<String> fileList) {
        Intrinsics.checkNotNullParameter(fileList, "fileList");
        Iterator<T> it = fileList.iterator();
        while (it.hasNext()) {
            INSTANCE.deleteFile((String) it.next());
        }
    }
}
