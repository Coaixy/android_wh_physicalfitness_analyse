package com.zjwh.android_wh_physicalfitness.mvi.dynamic;

import androidx.viewpager2.widget.ViewPager2;
import com.huawei.hms.support.api.entity.common.CommonConstant;
import com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u0016J \u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0005H\u0016¨\u0006\f"}, d2 = {"com/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$initView$1", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onPageScrollStateChanged", "", CommonConstant.ReqAccessTokenParam.STATE_LABEL, "", "onPageScrolled", "position", "positionOffset", "", "positionOffsetPixels", "onPageSelected", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDynamicDetailActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DynamicDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$initView$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,253:1\n1549#2:254\n1620#2,3:255\n*S KotlinDebug\n*F\n+ 1 DynamicDetailActivity.kt\ncom/zjwh/android_wh_physicalfitness/mvi/dynamic/DynamicDetailActivity$initView$1\n*L\n151#1:254\n151#1:255,3\n*E\n"})
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DynamicDetailActivity$initView$1 extends ViewPager2.OnPageChangeCallback {
    final /* synthetic */ DynamicDetailActivity this$0;

    public DynamicDetailActivity$initView$1(DynamicDetailActivity dynamicDetailActivity) {
        this.this$0 = dynamicDetailActivity;
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrollStateChanged(int state) {
        ArrayList arrayList;
        super.onPageScrollStateChanged(state);
        if (state == 1) {
            arrayList = this.this$0.touchList;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((DynamicDetailActivity.OnTouchListener) it.next()).onTouch();
                arrayList2.add(Unit.INSTANCE);
            }
        }
    }

    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {
        super.onPageScrolled(position, positionOffset, positionOffsetPixels);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x004b, code lost:
    
        r6 = r5.this$0.mPresenter;
     */
    @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPageSelected(int r6) {
        /*
            r5 = this;
            super.onPageSelected(r6)
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity r0 = r5.this$0
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract$IPresenter r0 = com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity.access$getMPresenter$p(r0)
            if (r0 == 0) goto L10
            int r0 = r0.getMPosition()
            goto L11
        L10:
            r0 = 0
        L11:
            com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager r1 = com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager.INSTANCE     // Catch: java.lang.Exception -> L3e
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity r2 = r5.this$0     // Catch: java.lang.Exception -> L3e
            java.util.ArrayList r2 = com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity.access$getDynamicListTOItems$p(r2)     // Catch: java.lang.Exception -> L3e
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)     // Catch: java.lang.Exception -> L3e
            java.lang.Object r2 = r2.get(r6)     // Catch: java.lang.Exception -> L3e
            com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO r2 = (com.zjwh.android_wh_physicalfitness.entity.dynamic.DynamicListTO) r2     // Catch: java.lang.Exception -> L3e
            int r2 = r2.getId()     // Catch: java.lang.Exception -> L3e
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3e
            r3.<init>()     // Catch: java.lang.Exception -> L3e
            java.lang.String r4 = "moment_exposure/moment_detail/"
            r3.append(r4)     // Catch: java.lang.Exception -> L3e
            r3.append(r2)     // Catch: java.lang.Exception -> L3e
            java.lang.String r2 = r3.toString()     // Catch: java.lang.Exception -> L3e
            com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager$ExposureModel r3 = com.zjwh.android_wh_physicalfitness.statistics.EventTrackingManager.ExposureModel.NONE     // Catch: java.lang.Exception -> L3e
            r4 = 10005(0x2715, float:1.402E-41)
            r1.statistics(r4, r2, r3)     // Catch: java.lang.Exception -> L3e
        L3e:
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity r1 = r5.this$0
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract$IPresenter r1 = com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity.access$getMPresenter$p(r1)
            if (r1 == 0) goto L49
            r1.setPosition(r6)
        L49:
            if (r0 >= r6) goto L58
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity r6 = r5.this$0
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivityContract$IPresenter r6 = com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity.access$getMPresenter$p(r6)
            if (r6 == 0) goto L58
            com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity r0 = r5.this$0
            r6.loadMoreData(r0)
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.zjwh.android_wh_physicalfitness.mvi.dynamic.DynamicDetailActivity$initView$1.onPageSelected(int):void");
    }
}
