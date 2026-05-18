package com.zjwh.android_wh_physicalfitness.view.recycler.expendable;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes8.dex */
public class ExpandCollapseController {
    private final ExpandableList expandableList;
    private final ExpandCollapseListener listener;

    public ExpandCollapseController(ExpandableList expandableList, ExpandCollapseListener listener) {
        this.expandableList = expandableList;
        this.listener = listener;
    }

    private void collapseGroup(ExpandableListPosition listPosition) {
        ExpandableList expandableList = this.expandableList;
        expandableList.expandedGroupIndexes[listPosition.groupPos] = false;
        ExpandCollapseListener expandCollapseListener = this.listener;
        if (expandCollapseListener != null) {
            expandCollapseListener.onGroupCollapsed(expandableList.getFlattenedGroupIndex(listPosition) + 1, this.expandableList.groups.get(listPosition.groupPos).getItemCount());
        }
    }

    private void expandGroup(ExpandableListPosition listPosition) {
        ExpandableList expandableList = this.expandableList;
        expandableList.expandedGroupIndexes[listPosition.groupPos] = true;
        ExpandCollapseListener expandCollapseListener = this.listener;
        if (expandCollapseListener != null) {
            expandCollapseListener.onGroupExpanded(expandableList.getFlattenedGroupIndex(listPosition) + 1, this.expandableList.groups.get(listPosition.groupPos).getItemCount());
        }
    }

    public boolean isGroupExpanded(ExpandableGroup group) {
        return this.expandableList.expandedGroupIndexes[this.expandableList.groups.indexOf(group)];
    }

    public boolean toggleGroup(int flatPos) {
        ExpandableListPosition unflattenedPosition = this.expandableList.getUnflattenedPosition(flatPos);
        boolean z = this.expandableList.expandedGroupIndexes[unflattenedPosition.groupPos];
        if (z) {
            collapseGroup(unflattenedPosition);
        } else {
            expandGroup(unflattenedPosition);
        }
        return z;
    }

    public boolean isGroupExpanded(int flatPos) {
        return this.expandableList.expandedGroupIndexes[this.expandableList.getUnflattenedPosition(flatPos).groupPos];
    }

    public boolean toggleGroup(ExpandableGroup group) {
        ExpandableList expandableList = this.expandableList;
        ExpandableListPosition unflattenedPosition = expandableList.getUnflattenedPosition(expandableList.getFlattenedGroupIndex(group));
        boolean isGroupExpanded = isGroupExpanded(unflattenedPosition.groupPos);
        if (isGroupExpanded) {
            collapseGroup(unflattenedPosition);
        } else {
            expandGroup(unflattenedPosition);
        }
        return isGroupExpanded;
    }
}
