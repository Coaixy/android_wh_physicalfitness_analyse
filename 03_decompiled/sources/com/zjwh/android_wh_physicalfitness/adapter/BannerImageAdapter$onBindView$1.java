package com.zjwh.android_wh_physicalfitness.adapter;

import android.app.Activity;
import android.content.Context;
import com.cdo.oaps.ad.Launcher;
import com.cmic.data.sdk.log.TYRZDataAgent;
import com.lufunds.sdk.asset.LuAssetServer;
import com.zjwh.android_wh_physicalfitness.adapter.BannerImageAdapter;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.PromosEntity;
import com.zjwh.android_wh_physicalfitness.mvi.WebViewGameActivity;
import com.zjwh.android_wh_physicalfitness.othe.JPushCmdUtils;
import com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager;
import com.zjwh.android_wh_physicalfitness.statistics.HomeTab;
import com.zjwh.android_wh_physicalfitness.statistics.MeTab;
import com.zjwh.android_wh_physicalfitness.statistics.UMengHelper;
import com.zjwh.android_wh_physicalfitness.utils.EntryOnePay;
import com.zjwh.android_wh_physicalfitness.utils.Utils;
import java.io.UnsupportedEncodingException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", Launcher.Method.INVOKE_CALLBACK}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class BannerImageAdapter$onBindView$1 extends Lambda implements Function0<Unit> {
    final /* synthetic */ BannerBean $data;
    final /* synthetic */ BannerImageAdapter.ImageHolder $holder;
    final /* synthetic */ BannerImageAdapter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerImageAdapter$onBindView$1(BannerImageAdapter bannerImageAdapter, BannerBean bannerBean, BannerImageAdapter.ImageHolder imageHolder) {
        super(0);
        this.this$0 = bannerImageAdapter;
        this.$data = bannerBean;
        this.$holder = imageHolder;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$2$lambda$0(JSONObject jSONObject) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invoke$lambda$5$lambda$3(JSONObject jSONObject) {
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        int i;
        int i2;
        String str;
        PromosEntity promosEntity;
        String str2;
        int i3;
        int i4;
        PromosEntity promosEntity2;
        i = this.this$0.eventModel;
        if (i == 10001) {
            if (this.$data.getBody().getType() == 16 && (promosEntity = this.$data.getPromosEntity()) != null) {
                BannerImageAdapter.ImageHolder imageHolder = this.$holder;
                TYRZDataAgent.onEvent("banner", promosEntity.toMapClick(), new TYRZDataAgent.OnCallback() { // from class: com.zjwh.android_wh_physicalfitness.adapter.OooO0O0
                    @Override // com.cmic.data.sdk.log.TYRZDataAgent.OnCallback
                    public final void onEventComplete(JSONObject jSONObject) {
                        BannerImageAdapter$onBindView$1.invoke$lambda$5$lambda$3(jSONObject);
                    }
                });
                try {
                    Context context = imageHolder.itemView.getContext();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("advert_id", promosEntity.getActId());
                    jSONObject.put("activity_type", "click");
                    jSONObject.put("advert_place", "Sports_page");
                    Unit unit = Unit.INSTANCE;
                    UMengHelper.uMengEvent(context, UMengHelper.UMengEventId.ADVERT, jSONObject);
                } catch (JSONException unused) {
                }
            }
            EventTrackingManager eventTrackingManager = EventTrackingManager.INSTANCE;
            i2 = this.this$0.eventModel;
            str = this.this$0.eventStatistics;
            EventTrackingManager.statistics$default(eventTrackingManager, i2, str + this.$data.getId(), null, 4, null);
        } else if (i == 10018) {
            EventTrackingManager eventTrackingManager2 = EventTrackingManager.INSTANCE;
            i3 = this.this$0.eventModel;
            EventTrackingManager.statistics$default(eventTrackingManager2, i3, MeTab.ME_BANNER_CLICK.getModelType() + this.$data.getId(), null, 4, null);
        } else if (i == 10022) {
            if (this.$data.getBody().getType() == 16 && (promosEntity2 = this.$data.getPromosEntity()) != null) {
                BannerImageAdapter.ImageHolder imageHolder2 = this.$holder;
                TYRZDataAgent.onEvent("banner", promosEntity2.toMapClick(), new TYRZDataAgent.OnCallback() { // from class: com.zjwh.android_wh_physicalfitness.adapter.OooO00o
                    @Override // com.cmic.data.sdk.log.TYRZDataAgent.OnCallback
                    public final void onEventComplete(JSONObject jSONObject2) {
                        BannerImageAdapter$onBindView$1.invoke$lambda$2$lambda$0(jSONObject2);
                    }
                });
                try {
                    Context context2 = imageHolder2.itemView.getContext();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("advert_id", promosEntity2.getActId());
                    jSONObject2.put("activity_type", "click");
                    jSONObject2.put("advert_place", "Progress_page");
                    Unit unit2 = Unit.INSTANCE;
                    UMengHelper.uMengEvent(context2, UMengHelper.UMengEventId.ADVERT, jSONObject2);
                } catch (JSONException unused2) {
                }
            }
            EventTrackingManager eventTrackingManager3 = EventTrackingManager.INSTANCE;
            i4 = this.this$0.eventModel;
            EventTrackingManager.statistics$default(eventTrackingManager3, i4, HomeTab.HOME_BANNER_CLICK.getModelType() + this.$data.getId(), null, 4, null);
        }
        int type = this.$data.getType();
        if (type == 1) {
            str2 = "zjwh://articleDetail?id=" + this.$data.getBody().getId();
        } else if (type == 2) {
            str2 = "zjwh://topicDetail?id=" + this.$data.getBody().getId();
        } else if (type != 12 && type != 13) {
            switch (type) {
                case 5:
                case 6:
                    try {
                        str2 = this.$data.getBody().getUrl();
                        break;
                    } catch (UnsupportedEncodingException e) {
                        e.printStackTrace();
                        str2 = this.$data.getBody().getUrl();
                        break;
                    }
                case 7:
                case 8:
                case 9:
                    str2 = this.$data.getBody().getUrl();
                    break;
                default:
                    str2 = "";
                    break;
            }
        } else {
            str2 = this.$data.getBody().getUrl();
        }
        if (this.$data.getType() == 12 && !EntryOnePay.luIsAuth) {
            EntryOnePay entryOnePay = EntryOnePay.INSTANCE;
            Context context3 = this.$holder.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
            entryOnePay.showPrivateDialog(context3);
            return;
        }
        if (this.$data.getType() == 13) {
            WebViewGameActivity.Companion companion = WebViewGameActivity.INSTANCE;
            Activity scanForActivity = Utils.scanForActivity(this.$holder.itemView.getContext());
            Intrinsics.checkNotNullExpressionValue(scanForActivity, "scanForActivity(...)");
            companion.start(scanForActivity, str2);
            return;
        }
        if (this.$data.getType() == 12) {
            LuAssetServer.getInstance().goH5Controller(this.$holder.itemView.getContext(), str2);
        } else {
            JPushCmdUtils.jumpAppActivity(Utils.scanForActivity(this.$holder.itemView.getContext()), str2);
        }
    }
}
