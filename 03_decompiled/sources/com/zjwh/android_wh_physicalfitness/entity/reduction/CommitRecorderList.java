package com.zjwh.android_wh_physicalfitness.entity.reduction;

import java.util.ArrayList;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u0003B\u0005¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderList;", "Ljava/util/ArrayList;", "Lcom/zjwh/android_wh_physicalfitness/entity/reduction/CommitRecorderListItem;", "Lkotlin/collections/ArrayList;", "()V", "sportsword_1_3_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public final class CommitRecorderList extends ArrayList<CommitRecorderListItem> {
    public /* bridge */ boolean contains(CommitRecorderListItem commitRecorderListItem) {
        return super.contains((Object) commitRecorderListItem);
    }

    public /* bridge */ int getSize() {
        return super.size();
    }

    public /* bridge */ int indexOf(CommitRecorderListItem commitRecorderListItem) {
        return super.indexOf((Object) commitRecorderListItem);
    }

    public /* bridge */ int lastIndexOf(CommitRecorderListItem commitRecorderListItem) {
        return super.lastIndexOf((Object) commitRecorderListItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ CommitRecorderListItem remove(int i) {
        return removeAt(i);
    }

    public /* bridge */ CommitRecorderListItem removeAt(int i) {
        return (CommitRecorderListItem) super.remove(i);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ int size() {
        return getSize();
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean contains(Object obj) {
        if (obj instanceof CommitRecorderListItem) {
            return contains((CommitRecorderListItem) obj);
        }
        return false;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int indexOf(Object obj) {
        if (obj instanceof CommitRecorderListItem) {
            return indexOf((CommitRecorderListItem) obj);
        }
        return -1;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final /* bridge */ int lastIndexOf(Object obj) {
        if (obj instanceof CommitRecorderListItem) {
            return lastIndexOf((CommitRecorderListItem) obj);
        }
        return -1;
    }

    public /* bridge */ boolean remove(CommitRecorderListItem commitRecorderListItem) {
        return super.remove((Object) commitRecorderListItem);
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final /* bridge */ boolean remove(Object obj) {
        if (obj instanceof CommitRecorderListItem) {
            return remove((CommitRecorderListItem) obj);
        }
        return false;
    }
}
