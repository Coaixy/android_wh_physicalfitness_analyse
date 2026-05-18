package com.zjwh.android_wh_physicalfitness.mvi.tice;

import androidx.lifecycle.ViewModel;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0007\u001a\u00020\u0004J\u0006\u0010\b\u001a\u00020\u0004J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004J\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/mvi/tice/DianaErrorReportViewModel;", "Landroidx/lifecycle/ViewModel;", "()V", "mCurrentPage", "", "mPageSize", "mPhysicalId", "getCurrentPage", "getPageSize", "getPhysicalId", "incrementPage", "", "init", "physicalId", "resetPage", "setCurrentPage", "page", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public final class DianaErrorReportViewModel extends ViewModel {
    private int mCurrentPage = 1;
    private final int mPageSize = 20;
    private int mPhysicalId;

    /* renamed from: getCurrentPage, reason: from getter */
    public final int getMCurrentPage() {
        return this.mCurrentPage;
    }

    /* renamed from: getPageSize, reason: from getter */
    public final int getMPageSize() {
        return this.mPageSize;
    }

    /* renamed from: getPhysicalId, reason: from getter */
    public final int getMPhysicalId() {
        return this.mPhysicalId;
    }

    public final void incrementPage() {
        this.mCurrentPage++;
    }

    public final void init(int physicalId) {
        this.mPhysicalId = physicalId;
        this.mCurrentPage = 1;
    }

    public final void resetPage() {
        this.mCurrentPage = 1;
    }

    public final void setCurrentPage(int page) {
        this.mCurrentPage = page;
    }
}
