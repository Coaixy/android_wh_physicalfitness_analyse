package com.flyjingfish.android_aop_annotation.utils;

import com.flyjingfish.android_aop_annotation.aop_anno.AopPointCut;
import com.flyjingfish.android_aop_annotation.base.BasePointCut;
import com.flyjingfish.android_aop_annotation.base.BasePointCutCreator;
import com.flyjingfish.android_aop_annotation.base.MatchClassMethodCreator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.NotNull;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes4.dex */
final class JoinAnnoCutUtils {
    private static final Map<String, BasePointCutCreator> mAnnoCutBeanMap = new ConcurrentHashMap();
    private static final Map<String, MatchClassMethodCreator> mAnnoMatchBeanMap = new ConcurrentHashMap();

    static {
        registerCreators();
        registerMatchCreators();
        registerDebugAndroidAopInfo();
    }

    public static BasePointCutCreator getCutClassCreator(String str) {
        return mAnnoCutBeanMap.get("@" + str);
    }

    public static MatchClassMethodCreator getMatchClassCreator(String str) {
        return mAnnoMatchBeanMap.get(str);
    }

    public static void registerCreator(String str, BasePointCutCreator basePointCutCreator) {
        mAnnoCutBeanMap.put(str, basePointCutCreator);
    }

    private static void registerCreators() {
        registerCreator("@com.zjwh.android_wh_physicalfitness.aop.Permissions", new BasePointCutCreator() { // from class: com.zjwh.android_wh_physicalfitness.aop.Permissions$$AndroidAopClass
            @Override // com.flyjingfish.android_aop_annotation.base.BasePointCutCreator
            @AopPointCut(pointCutClassName = "com.zjwh.android_wh_physicalfitness.aop.PermissionsAop", value = "@com.zjwh.android_wh_physicalfitness.aop.Permissions")
            @NotNull
            public final BasePointCut<?> newInstance() {
                return new PermissionsAop();
            }
        });
    }

    private static void registerDebugAndroidAopInfo() {
        if (mAnnoCutBeanMap.isEmpty() || mAnnoMatchBeanMap.isEmpty()) {
            try {
                Class.forName("com.flyjingfish.android_aop_annotation.utils.DebugAndroidAopInit");
            } catch (ClassNotFoundException unused) {
            }
        }
    }

    public static void registerMatchCreator(String str, MatchClassMethodCreator matchClassMethodCreator) {
        mAnnoMatchBeanMap.put(str, matchClassMethodCreator);
    }

    private static void registerMatchCreators() {
    }
}
