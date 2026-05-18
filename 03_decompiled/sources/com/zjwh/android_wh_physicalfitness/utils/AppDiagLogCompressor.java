package com.zjwh.android_wh_physicalfitness.utils;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.io.ByteStreamsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¨\u0006\b"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/AppDiagLogCompressor;", "", "()V", "compressPlainFileToGzip", "", "plainFile", "Ljava/io/File;", "gzipOut", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class AppDiagLogCompressor {

    @NotNull
    public static final AppDiagLogCompressor INSTANCE = new AppDiagLogCompressor();

    private AppDiagLogCompressor() {
    }

    public final boolean compressPlainFileToGzip(@NotNull File plainFile, @NotNull File gzipOut) {
        Intrinsics.checkNotNullParameter(plainFile, "plainFile");
        Intrinsics.checkNotNullParameter(gzipOut, "gzipOut");
        try {
            FileInputStream fileInputStream = new FileInputStream(plainFile);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(gzipOut);
                try {
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(fileOutputStream);
                    try {
                        ByteStreamsKt.copyTo$default(fileInputStream, gZIPOutputStream, 0, 2, null);
                        CloseableKt.closeFinally(gZIPOutputStream, null);
                        CloseableKt.closeFinally(fileOutputStream, null);
                        CloseableKt.closeFinally(fileInputStream, null);
                        return true;
                    } finally {
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
