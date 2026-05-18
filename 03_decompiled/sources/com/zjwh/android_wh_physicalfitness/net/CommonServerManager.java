package com.zjwh.android_wh_physicalfitness.net;

import com.zjwh.android_wh_physicalfitness.BuildConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0012\u001a\u00020\u0006J\u0006\u0010\u0013\u001a\u00020\u0004J\u0006\u0010\u0014\u001a\u00020\u000fJ\u0006\u0010\u0015\u001a\u00020\u0011R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0004\n\u0002\b\u0007R!\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\n0\tj\b\u0012\u0004\u0012\u00020\n`\u000b¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/net/CommonServerManager;", "", "()V", "DISCOVERY_INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/net/DiscoveryServer;", "INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/net/CommonServer;", "INSTANCE$1", "NORMAL_URL", "Ljava/util/ArrayList;", "", "Lkotlin/collections/ArrayList;", "getNORMAL_URL", "()Ljava/util/ArrayList;", "PARTNER_INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/net/PartnerServer;", "SYSTEM_INSTANCE", "Lcom/zjwh/android_wh_physicalfitness/net/SystemServer;", "getCommonServer", "getDiscoveryServer", "getPartnerServer", "getSystemServer", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class CommonServerManager {

    @Nullable
    private static DiscoveryServer DISCOVERY_INSTANCE;

    @NotNull
    public static final CommonServerManager INSTANCE = new CommonServerManager();

    /* renamed from: INSTANCE$1, reason: from kotlin metadata */
    @Nullable
    private static CommonServer INSTANCE;

    @NotNull
    private static final ArrayList<String> NORMAL_URL;

    @Nullable
    private static PartnerServer PARTNER_INSTANCE;

    @Nullable
    private static SystemServer SYSTEM_INSTANCE;

    static {
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add("api/v76/datacollection/verify");
        arrayList.add("api/v70260/datacollection/ad/pv");
        arrayList.add("api/v76/startup/pv");
        arrayList.add("api/v76/datacollection/err_log");
        arrayList.add("api/v76/datacollection/share");
        arrayList.add("api/v76/datacollection/pv");
        arrayList.add("https://aip.baidubce.com/oauth/2.0/token");
        arrayList.add("https://aip.baidubce.com/rest/2.0/face/v3/detect");
        arrayList.add("api/v620/datacollection/geetest/deviceVerify");
        arrayList.add("api/yqb/v650/encryptData");
        arrayList.add("api/baodai/v650/encryptData");
        arrayList.add("policyBase/baseAPI/sportResource");
        arrayList.add("policyBase/baseAPI/sportMyPagePolicy");
        arrayList.add("ec-scene/api/getPidAndTid");
        arrayList.add("api/lujijin/v61200/encryptData");
        arrayList.add("api/bingbird/v1/unionlogin");
        arrayList.add("api/v70100/run/facecheck/save");
        arrayList.add("api/v70240/run/pv");
        NORMAL_URL = arrayList;
    }

    private CommonServerManager() {
    }

    @NotNull
    public final CommonServer getCommonServer() {
        CommonServer commonServer = INSTANCE;
        if (commonServer == null) {
            synchronized (this) {
                commonServer = (CommonServer) new RetrofitClient(false, 1, null).create(CommonServer.class, BuildConfig.BASE_URL);
                INSTANCE = commonServer;
            }
        }
        return commonServer;
    }

    @NotNull
    public final DiscoveryServer getDiscoveryServer() {
        DiscoveryServer discoveryServer = DISCOVERY_INSTANCE;
        if (discoveryServer == null) {
            synchronized (this) {
                discoveryServer = (DiscoveryServer) new RetrofitClient(false, 1, null).create(DiscoveryServer.class, BuildConfig.BASE_DISCOVERY_URL);
                DISCOVERY_INSTANCE = discoveryServer;
            }
        }
        return discoveryServer;
    }

    @NotNull
    public final ArrayList<String> getNORMAL_URL() {
        return NORMAL_URL;
    }

    @NotNull
    public final PartnerServer getPartnerServer() {
        PartnerServer partnerServer = PARTNER_INSTANCE;
        if (partnerServer == null) {
            synchronized (this) {
                partnerServer = (PartnerServer) new RetrofitClient(false, 1, null).create(PartnerServer.class, "https://partner.iydsj.com");
                PARTNER_INSTANCE = partnerServer;
            }
        }
        return partnerServer;
    }

    @NotNull
    public final SystemServer getSystemServer() {
        SystemServer systemServer = SYSTEM_INSTANCE;
        if (systemServer == null) {
            synchronized (this) {
                systemServer = (SystemServer) new RetrofitClient(false, 1, null).create(SystemServer.class, "https://partner.iydsj.com");
                SYSTEM_INSTANCE = systemServer;
            }
        }
        return systemServer;
    }
}
