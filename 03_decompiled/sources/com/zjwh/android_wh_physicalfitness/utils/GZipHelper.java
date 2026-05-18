package com.zjwh.android_wh_physicalfitness.utils;

import android.util.Base64;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.alipay.sdk.util.f;
import com.efs.sdk.base.Constants;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.entity.rundata.RunDataEntity;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\tJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u00042\b\u0010\f\u001a\u0004\u0018\u00010\u0004¨\u0006\r"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/utils/GZipHelper;", "", "()V", "compress", "", "str", "", "runDataToByte", "entity", "Lcom/zjwh/android_wh_physicalfitness/entity/rundata/RunDataEntity;", "runDataToByte2", "uncompress", "compressedStr", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nGZipHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GZipHelper.kt\ncom/zjwh/android_wh_physicalfitness/utils/GZipHelper\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,134:1\n1#2:135\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class GZipHelper {

    @NotNull
    public static final GZipHelper INSTANCE = new GZipHelper();

    private GZipHelper() {
    }

    @NotNull
    public final String compress(@Nullable byte[] str) {
        GZIPOutputStream gZIPOutputStream;
        String str2 = "关闭压缩字符串流异常={}";
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream2 = null;
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e) {
                e = e;
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            Log.e(Constants.CP_GZIP, "关闭压缩字符串流异常={}", e2);
        }
        try {
            gZIPOutputStream.write(str);
            gZIPOutputStream.close();
        } catch (IOException e3) {
            e = e3;
            gZIPOutputStream2 = gZIPOutputStream;
            e.printStackTrace();
            Log.e(Constants.CP_GZIP, "压缩字符串异常={" + e + f.d);
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            str2 = "encodeToString(...)";
            Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(...)");
            return encodeToString;
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                    Log.e(Constants.CP_GZIP, str2, e4);
                }
            }
            throw th;
        }
        String encodeToString2 = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
        str2 = "encodeToString(...)";
        Intrinsics.checkNotNullExpressionValue(encodeToString2, "encodeToString(...)");
        return encodeToString2;
    }

    @NotNull
    public final byte[] runDataToByte(@NotNull RunDataEntity entity) {
        String run_data;
        byte[] bArr;
        byte[] bytes;
        byte[] bytes2;
        Intrinsics.checkNotNullParameter(entity, "entity");
        JSONObject jSONObject = new JSONObject();
        String rrid = entity.getRrid();
        Charset charset = Charsets.UTF_8;
        byte[] bytes3 = rrid.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        jSONObject.put((JSONObject) "rrid", compress(bytes3));
        byte[] bytes4 = entity.getUid().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        jSONObject.put((JSONObject) "uid", compress(bytes4));
        byte[] bytes5 = entity.getUuid().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes5, "getBytes(...)");
        jSONObject.put((JSONObject) Constant.MAP_KEY_UUID, compress(bytes5));
        byte[] bArr2 = null;
        if (entity.getFile() != null) {
            FileUtil fileUtil = FileUtil.INSTANCE;
            String file = entity.getFile();
            Intrinsics.checkNotNull(file);
            run_data = FileUtil.readDataFile$default(fileUtil, file, false, 2, null);
        } else {
            run_data = entity.getRun_data();
        }
        if (run_data != null) {
            bArr = run_data.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bArr, "getBytes(...)");
        } else {
            bArr = null;
        }
        jSONObject.put((JSONObject) "run_data", compress(bArr));
        byte[] bytes6 = entity.getStep_freq_json().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes6, "getBytes(...)");
        jSONObject.put((JSONObject) "step_freq_json", compress(bytes6));
        byte[] bytes7 = entity.getSpeed_json().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes7, "getBytes(...)");
        jSONObject.put((JSONObject) "speed_json", compress(bytes7));
        if (entity.getSegment_json() != null) {
            String segment_json = entity.getSegment_json();
            if (segment_json != null) {
                bytes = segment_json.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            } else {
                bytes = null;
            }
        } else {
            bytes = "".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        }
        jSONObject.put((JSONObject) "segment_json", compress(bytes));
        byte[] bytes8 = entity.getFixed_point_json().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes8, "getBytes(...)");
        jSONObject.put((JSONObject) "fixed_point_json", compress(bytes8));
        if (entity.getRunFaceCheck() != null) {
            String runFaceCheck = entity.getRunFaceCheck();
            if (runFaceCheck != null) {
                bytes2 = runFaceCheck.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            } else {
                bytes2 = null;
            }
        } else {
            bytes2 = "".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        }
        jSONObject.put((JSONObject) "runFaceCheck", compress(bytes2));
        String laps_json = entity.getLaps_json();
        if (laps_json == null || laps_json.length() == 0) {
            bArr2 = "".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bArr2, "getBytes(...)");
        } else {
            String laps_json2 = entity.getLaps_json();
            if (laps_json2 != null) {
                bArr2 = laps_json2.getBytes(charset);
                Intrinsics.checkNotNullExpressionValue(bArr2, "getBytes(...)");
            }
        }
        jSONObject.put((JSONObject) "laps_json", compress(bArr2));
        String jSONString = jSONObject.toJSONString();
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes9 = jSONString.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes9, "getBytes(...)");
        return bytes9;
    }

    @NotNull
    public final byte[] runDataToByte2(@NotNull RunDataEntity entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        JSONObject jSONObject = new JSONObject();
        String uid = entity.getUid();
        Charset charset = Charsets.UTF_8;
        byte[] bytes = uid.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        jSONObject.put((JSONObject) "uid", compress(bytes));
        byte[] bytes2 = entity.getUuid().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        jSONObject.put((JSONObject) Constant.MAP_KEY_UUID, compress(bytes2));
        byte[] bytes3 = entity.getStep_freq_json().getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        jSONObject.put((JSONObject) "step_json", compress(bytes3));
        String jSONString = jSONObject.toJSONString();
        Intrinsics.checkNotNullExpressionValue(jSONString, "toJSONString(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        byte[] bytes4 = jSONString.getBytes(UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        return bytes4;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String uncompress(@org.jetbrains.annotations.Nullable java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.utils.GZipHelper.uncompress(java.lang.String):java.lang.String");
    }
}
