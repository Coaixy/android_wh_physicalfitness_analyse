package com.zjwh.android_wh_physicalfitness.view.recycler.expendable;

import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ExpandableList {
    public boolean[] expandedGroupIndexes;
    public List<? extends ExpandableGroup> groups;

    public ExpandableList(List<? extends ExpandableGroup> groups) {
        this.groups = groups;
        this.expandedGroupIndexes = new boolean[groups.size()];
        for (int i = 0; i < groups.size(); i++) {
            this.expandedGroupIndexes[i] = false;
        }
    }

    private int numberOfVisibleItemsInGroup(int group) {
        if (this.expandedGroupIndexes[group]) {
            return this.groups.get(group).getItemCount() + 1;
        }
        return 1;
    }

    public ExpandableGroup getExpandableGroup(ExpandableListPosition listPosition) {
        return this.groups.get(listPosition.groupPos);
    }

    public int getExpandableGroupItemCount(ExpandableListPosition listPosition) {
        return this.groups.get(listPosition.groupPos).getItemCount();
    }

    public int getFlattenedChildIndex(long packedPosition) {
        return getFlattenedChildIndex(ExpandableListPosition.obtainPosition(packedPosition));
    }

    public int getFlattenedFirstChildIndex(int groupIndex) {
        return getFlattenedGroupIndex(groupIndex) + 1;
    }

    public int getFlattenedGroupIndex(ExpandableListPosition listPosition) {
        int i = listPosition.groupPos;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += numberOfVisibleItemsInGroup(i3);
        }
        return i2;
    }

    public ExpandableListPosition getUnflattenedPosition(int flPos) {
        int i = flPos;
        for (int i2 = 0; i2 < this.groups.size(); i2++) {
            int numberOfVisibleItemsInGroup = numberOfVisibleItemsInGroup(i2);
            if (i == 0) {
                return ExpandableListPosition.obtain(2, i2, -1, flPos);
            }
            if (i < numberOfVisibleItemsInGroup) {
                return ExpandableListPosition.obtain(1, i2, i - 1, flPos);
            }
            i -= numberOfVisibleItemsInGroup;
        }
        throw new RuntimeException("Unknown state");
    }

    public int getVisibleItemCount() {
        int i = 0;
        for (int i2 = 0; i2 < this.groups.size(); i2++) {
            i += numberOfVisibleItemsInGroup(i2);
        }
        return i;
    }

    public int getFlattenedFirstChildIndex(ExpandableListPosition listPosition) {
        return getFlattenedGroupIndex(listPosition) + 1;
    }

    public int getFlattenedChildIndex(ExpandableListPosition listPosition) {
        int i = listPosition.groupPos;
        int i2 = listPosition.childPos;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            i3 += numberOfVisibleItemsInGroup(i4);
        }
        return i3 + i2 + 1;
    }

    public int getFlattenedGroupIndex(int groupIndex) {
        int i = 0;
        for (int i2 = 0; i2 < groupIndex; i2++) {
            i += numberOfVisibleItemsInGroup(i2);
        }
        return i;
    }

    public int getFlattenedGroupIndex(ExpandableGroup group) {
        int indexOf = this.groups.indexOf(group);
        int i = 0;
        for (int i2 = 0; i2 < indexOf; i2++) {
            i += numberOfVisibleItemsInGroup(i2);
        }
        return i;
    }

    public int getFlattenedChildIndex(int groupIndex, int childIndex) {
        int i = 0;
        for (int i2 = 0; i2 < groupIndex; i2++) {
            i += numberOfVisibleItemsInGroup(i2);
        }
        return i + childIndex + 1;
    }
}
