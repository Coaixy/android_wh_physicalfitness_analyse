package com.zjwh.android_wh_physicalfitness.entity;

import com.google.gson.GsonBuilder;
import com.huawei.hms.ads.jsb.constant.Constant;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewActivity;
import com.zjwh.android_wh_physicalfitness.utils.GZipHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0006\u001a\u00020\u0005J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0005J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u0005J\u000e\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0005R\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/IndoorEncoder;", "", "()V", "map", "", "", "getIndoorJson", "setStepsPerTenSec", "", WebViewActivity.STEPS_PER_TEN_SEC, "setUID", "uid", "setUUID", Constant.MAP_KEY_UUID, "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class IndoorEncoder {

    @NotNull
    public static final IndoorEncoder INSTANCE = new IndoorEncoder();

    @NotNull
    private static final Map<String, String> map = new HashMap();

    private IndoorEncoder() {
    }

    @NotNull
    public final String getIndoorJson() {
        String json = new GsonBuilder().disableHtmlEscaping().create().toJson(map);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final void setStepsPerTenSec(@NotNull String stepsPerTenSec) {
        Intrinsics.checkNotNullParameter(stepsPerTenSec, "stepsPerTenSec");
        Map<String, String> map2 = map;
        GZipHelper gZipHelper = GZipHelper.INSTANCE;
        byte[] bytes = stepsPerTenSec.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        map2.put("step_json", gZipHelper.compress(bytes));
    }

    public final void setUID(@NotNull String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Map<String, String> map2 = map;
        GZipHelper gZipHelper = GZipHelper.INSTANCE;
        byte[] bytes = uid.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        map2.put("uid", gZipHelper.compress(bytes));
    }

    public final void setUUID(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Map<String, String> map2 = map;
        GZipHelper gZipHelper = GZipHelper.INSTANCE;
        byte[] bytes = uuid.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        map2.put(Constant.MAP_KEY_UUID, gZipHelper.compress(bytes));
    }
}
