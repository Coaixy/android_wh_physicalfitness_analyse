package com.zjwh.android_wh_physicalfitness.entity.homepage;

import com.zjwh.android_wh_physicalfitness.entity.ActivitiesBean;
import com.zjwh.android_wh_physicalfitness.entity.BannerBean;
import com.zjwh.android_wh_physicalfitness.entity.TopicBean;
import com.zjwh.android_wh_physicalfitness.entity.thirdbean.HomeLiveBean;
import com.zjwh.android_wh_physicalfitness.entity.umengpush.MultiAdapterBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 )2\u00020\u0001:\u0001)B;\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020(HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006*"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/homepage/SportHomeItemBean;", "Lcom/zjwh/android_wh_physicalfitness/entity/umengpush/MultiAdapterBean;", "activityBean", "Lcom/zjwh/android_wh_physicalfitness/entity/ActivitiesBean;", "list", "", "Lcom/zjwh/android_wh_physicalfitness/entity/thirdbean/HomeLiveBean;", "topicBean", "Lcom/zjwh/android_wh_physicalfitness/entity/TopicBean;", "bannerBean", "Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "(Lcom/zjwh/android_wh_physicalfitness/entity/ActivitiesBean;Ljava/util/List;Lcom/zjwh/android_wh_physicalfitness/entity/TopicBean;Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;)V", "getActivityBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/ActivitiesBean;", "setActivityBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/ActivitiesBean;)V", "getBannerBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;", "setBannerBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/BannerBean;)V", "getList", "()Ljava/util/List;", "setList", "(Ljava/util/List;)V", "getTopicBean", "()Lcom/zjwh/android_wh_physicalfitness/entity/TopicBean;", "setTopicBean", "(Lcom/zjwh/android_wh_physicalfitness/entity/TopicBean;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "Companion", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final /* data */ class SportHomeItemBean extends MultiAdapterBean {
    public static final int VIEW_TYPE_ACTIVITY = 1;
    public static final int VIEW_TYPE_LIVE = 2;
    public static final int VIEW_TYPE_MORE = 4;
    public static final int VIEW_TYPE_TOPIC = 3;

    @Nullable
    private ActivitiesBean activityBean;

    @Nullable
    private BannerBean bannerBean;

    @Nullable
    private List<HomeLiveBean> list;

    @Nullable
    private TopicBean topicBean;

    public SportHomeItemBean() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SportHomeItemBean copy$default(SportHomeItemBean sportHomeItemBean, ActivitiesBean activitiesBean, List list, TopicBean topicBean, BannerBean bannerBean, int i, Object obj) {
        if ((i & 1) != 0) {
            activitiesBean = sportHomeItemBean.activityBean;
        }
        if ((i & 2) != 0) {
            list = sportHomeItemBean.list;
        }
        if ((i & 4) != 0) {
            topicBean = sportHomeItemBean.topicBean;
        }
        if ((i & 8) != 0) {
            bannerBean = sportHomeItemBean.bannerBean;
        }
        return sportHomeItemBean.copy(activitiesBean, list, topicBean, bannerBean);
    }

    @Nullable
    /* renamed from: component1, reason: from getter */
    public final ActivitiesBean getActivityBean() {
        return this.activityBean;
    }

    @Nullable
    public final List<HomeLiveBean> component2() {
        return this.list;
    }

    @Nullable
    /* renamed from: component3, reason: from getter */
    public final TopicBean getTopicBean() {
        return this.topicBean;
    }

    @Nullable
    /* renamed from: component4, reason: from getter */
    public final BannerBean getBannerBean() {
        return this.bannerBean;
    }

    @NotNull
    public final SportHomeItemBean copy(@Nullable ActivitiesBean activityBean, @Nullable List<HomeLiveBean> list, @Nullable TopicBean topicBean, @Nullable BannerBean bannerBean) {
        return new SportHomeItemBean(activityBean, list, topicBean, bannerBean);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SportHomeItemBean)) {
            return false;
        }
        SportHomeItemBean sportHomeItemBean = (SportHomeItemBean) other;
        return Intrinsics.areEqual(this.activityBean, sportHomeItemBean.activityBean) && Intrinsics.areEqual(this.list, sportHomeItemBean.list) && Intrinsics.areEqual(this.topicBean, sportHomeItemBean.topicBean) && Intrinsics.areEqual(this.bannerBean, sportHomeItemBean.bannerBean);
    }

    @Nullable
    public final ActivitiesBean getActivityBean() {
        return this.activityBean;
    }

    @Nullable
    public final BannerBean getBannerBean() {
        return this.bannerBean;
    }

    @Nullable
    public final List<HomeLiveBean> getList() {
        return this.list;
    }

    @Nullable
    public final TopicBean getTopicBean() {
        return this.topicBean;
    }

    public int hashCode() {
        ActivitiesBean activitiesBean = this.activityBean;
        int hashCode = (activitiesBean == null ? 0 : activitiesBean.hashCode()) * 31;
        List<HomeLiveBean> list = this.list;
        int hashCode2 = (hashCode + (list == null ? 0 : list.hashCode())) * 31;
        TopicBean topicBean = this.topicBean;
        int hashCode3 = (hashCode2 + (topicBean == null ? 0 : topicBean.hashCode())) * 31;
        BannerBean bannerBean = this.bannerBean;
        return hashCode3 + (bannerBean != null ? bannerBean.hashCode() : 0);
    }

    public final void setActivityBean(@Nullable ActivitiesBean activitiesBean) {
        this.activityBean = activitiesBean;
    }

    public final void setBannerBean(@Nullable BannerBean bannerBean) {
        this.bannerBean = bannerBean;
    }

    public final void setList(@Nullable List<HomeLiveBean> list) {
        this.list = list;
    }

    public final void setTopicBean(@Nullable TopicBean topicBean) {
        this.topicBean = topicBean;
    }

    @NotNull
    public String toString() {
        return "SportHomeItemBean(activityBean=" + this.activityBean + ", list=" + this.list + ", topicBean=" + this.topicBean + ", bannerBean=" + this.bannerBean + ")";
    }

    public /* synthetic */ SportHomeItemBean(ActivitiesBean activitiesBean, List list, TopicBean topicBean, BannerBean bannerBean, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? null : activitiesBean, (i & 2) != 0 ? null : list, (i & 4) != 0 ? null : topicBean, (i & 8) != 0 ? null : bannerBean);
    }

    public SportHomeItemBean(@Nullable ActivitiesBean activitiesBean, @Nullable List<HomeLiveBean> list, @Nullable TopicBean topicBean, @Nullable BannerBean bannerBean) {
        this.activityBean = activitiesBean;
        this.list = list;
        this.topicBean = topicBean;
        this.bannerBean = bannerBean;
    }
}
