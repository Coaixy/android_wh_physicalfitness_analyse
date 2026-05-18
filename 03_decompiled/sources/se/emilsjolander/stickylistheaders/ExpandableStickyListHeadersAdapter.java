package se.emilsjolander.stickylistheaders;

import android.database.DataSetObserver;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class ExpandableStickyListHeadersAdapter extends BaseAdapter implements StickyListHeadersAdapter {
    private final StickyListHeadersAdapter mInnerAdapter;
    DualHashMap<View, Long> mViewToItemIdMap = new DualHashMap<>();
    DistinctMultiHashMap<Integer, View> mHeaderIdToViewMap = new DistinctMultiHashMap<>();
    List<Long> mCollapseHeaderIds = new ArrayList();

    public ExpandableStickyListHeadersAdapter(StickyListHeadersAdapter innerAdapter) {
        this.mInnerAdapter = innerAdapter;
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return this.mInnerAdapter.areAllItemsEnabled();
    }

    public void collapse(long headerId) {
        if (isHeaderCollapsed(headerId)) {
            return;
        }
        this.mCollapseHeaderIds.add(Long.valueOf(headerId));
    }

    public void expand(long headerId) {
        if (isHeaderCollapsed(headerId)) {
            this.mCollapseHeaderIds.remove(Long.valueOf(headerId));
        }
    }

    public long findItemIdByView(View view) {
        return this.mViewToItemIdMap.get(view).longValue();
    }

    public View findViewByItemId(long itemId) {
        return this.mViewToItemIdMap.getKey(Long.valueOf(itemId));
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mInnerAdapter.getCount();
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersAdapter
    public long getHeaderId(int position) {
        return this.mInnerAdapter.getHeaderId(position);
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersAdapter
    public View getHeaderView(int position, View convertView, ViewGroup parent) {
        return this.mInnerAdapter.getHeaderView(position, convertView, parent);
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        return this.mInnerAdapter.getItem(i);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return this.mInnerAdapter.getItemId(i);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i) {
        return this.mInnerAdapter.getItemViewType(i);
    }

    public List<View> getItemViewsByHeaderId(long headerId) {
        return this.mHeaderIdToViewMap.get(Integer.valueOf((int) headerId));
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        View view2 = this.mInnerAdapter.getView(i, view, viewGroup);
        this.mViewToItemIdMap.put(view2, Long.valueOf(getItemId(i)));
        this.mHeaderIdToViewMap.add(Integer.valueOf((int) getHeaderId(i)), view2);
        if (this.mCollapseHeaderIds.contains(Long.valueOf(getHeaderId(i)))) {
            view2.setVisibility(8);
        } else {
            view2.setVisibility(0);
        }
        return view2;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.mInnerAdapter.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return this.mInnerAdapter.hasStableIds();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.mInnerAdapter.isEmpty();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int i) {
        return this.mInnerAdapter.isEnabled(i);
    }

    public boolean isHeaderCollapsed(long headerId) {
        return this.mCollapseHeaderIds.contains(Long.valueOf(headerId));
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public void registerDataSetObserver(DataSetObserver dataSetObserver) {
        this.mInnerAdapter.registerDataSetObserver(dataSetObserver);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
        this.mInnerAdapter.unregisterDataSetObserver(dataSetObserver);
    }
}
