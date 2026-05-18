package com.byazt.cjq;

import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.content.res.XmlResourceParser;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.pangle.plugin.Plugin;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.HashMap;
import org.xmlpull.v1.XmlPullParserException;

@com.byazt.od.st(st = {0, 1, 694, 1349})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes2.dex */
public class FileProvider extends ContentProvider {
    public static st l;
    public static final String[] st = {"_display_name", "_size"};
    public static final File ix = new File("/");

    @com.byazt.od.st(st = {0, 1, 694, 2120})
    public static class ix implements st {
        public final HashMap<String, File> ix = new HashMap<>();
        public final String st;

        public ix(String str) {
            this.st = str;
        }

        @Override // com.byazt.cjq.FileProvider.st
        public native Uri st(File file);

        @Override // com.byazt.cjq.FileProvider.st
        public native File st(Uri uri);

        public native void st(String str, File file);
    }

    public interface st {
        Uri st(File file);

        File st(Uri uri);
    }

    @Keep
    public static native Uri getUriForFile(@NonNull File file);

    private static native int st(String str);

    public static native void st(Plugin plugin, XmlResourceParser xmlResourceParser);

    private static native void st(String str, Context context, ix ixVar, XmlResourceParser xmlResourceParser) throws IOException, XmlPullParserException;

    @NonNull
    public static native File[] st(@NonNull Context context);

    @NonNull
    public static native File[] st(@NonNull Context context, @Nullable String str);

    private static native Object[] st(Object[] objArr, int i);

    private static native String[] st(String[] strArr, int i);

    @Override // android.content.ContentProvider
    public native void attachInfo(@NonNull Context context, @NonNull ProviderInfo providerInfo);

    @Override // android.content.ContentProvider
    public native int delete(@NonNull Uri uri, @Nullable String str, @Nullable String[] strArr);

    @Override // android.content.ContentProvider
    public native String getType(@NonNull Uri uri);

    @Override // android.content.ContentProvider
    public native Uri insert(@NonNull Uri uri, ContentValues contentValues);

    @Override // android.content.ContentProvider
    public boolean onCreate() {
        return true;
    }

    @Override // android.content.ContentProvider
    public native ParcelFileDescriptor openFile(@NonNull Uri uri, @NonNull String str) throws FileNotFoundException;

    @Override // android.content.ContentProvider
    public native Cursor query(@NonNull Uri uri, @Nullable String[] strArr, @Nullable String str, @Nullable String[] strArr2, @Nullable String str2);

    @Override // android.content.ContentProvider
    public native int update(@NonNull Uri uri, ContentValues contentValues, @Nullable String str, @Nullable String[] strArr);

    private static File st(File file, String... strArr) {
        for (String str : strArr) {
            if (str != null) {
                file = new File(file, str);
            }
        }
        return file;
    }
}
