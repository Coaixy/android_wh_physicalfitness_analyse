package se.emilsjolander.stickylistheaders;

import android.content.Context;
import android.database.DataSetObserver;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Checkable;
import java.util.LinkedList;
import java.util.List;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
class AdapterWrapper extends BaseAdapter implements StickyListHeadersAdapter {
    private final Context mContext;
    private DataSetObserver mDataSetObserver;
    StickyListHeadersAdapter mDelegate;
    private Drawable mDivider;
    private int mDividerHeight;
    private final List<View> mHeaderCache = new LinkedList();
    private OnHeaderClickListener mOnHeaderClickListener;

    public interface OnHeaderClickListener {
        void onHeaderClick(View header, int itemPosition, long headerId);

        boolean onHeaderLongClick(View header, int itemPosition, long headerId);
    }

    public AdapterWrapper(Context context, StickyListHeadersAdapter delegate) {
        DataSetObserver dataSetObserver = new DataSetObserver() { // from class: se.emilsjolander.stickylistheaders.AdapterWrapper.1
            @Override // android.database.DataSetObserver
            public void onChanged() {
                AdapterWrapper.super.notifyDataSetChanged();
            }

            @Override // android.database.DataSetObserver
            public void onInvalidated() {
                AdapterWrapper.this.mHeaderCache.clear();
                AdapterWrapper.super.notifyDataSetInvalidated();
            }
        };
        this.mDataSetObserver = dataSetObserver;
        this.mContext = context;
        this.mDelegate = delegate;
        delegate.registerDataSetObserver(dataSetObserver);
    }

    private View configureHeader(WrapperView wv, final int position) {
        View view = wv.mHeader;
        if (view == null) {
            view = popHeader();
        }
        View headerView = this.mDelegate.getHeaderView(position, view, wv);
        if (headerView == null) {
            throw new NullPointerException("Header view must not be null.");
        }
        headerView.setClickable(true);
        headerView.setOnClickListener(new View.OnClickListener() { // from class: se.emilsjolander.stickylistheaders.AdapterWrapper.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (AdapterWrapper.this.mOnHeaderClickListener == null || position >= AdapterWrapper.this.getCount()) {
                    return;
                }
                AdapterWrapper.this.mOnHeaderClickListener.onHeaderClick(v, position, AdapterWrapper.this.mDelegate.getHeaderId(position));
            }
        });
        headerView.setOnLongClickListener(new View.OnLongClickListener() { // from class: se.emilsjolander.stickylistheaders.AdapterWrapper.3
            @Override // android.view.View.OnLongClickListener
            public boolean onLongClick(View v) {
                if (AdapterWrapper.this.mOnHeaderClickListener == null || position >= AdapterWrapper.this.getCount()) {
                    return false;
                }
                return AdapterWrapper.this.mOnHeaderClickListener.onHeaderLongClick(v, position, AdapterWrapper.this.mDelegate.getHeaderId(position));
            }
        });
        return headerView;
    }

    private View popHeader() {
        if (this.mHeaderCache.size() > 0) {
            return this.mHeaderCache.remove(0);
        }
        return null;
    }

    private boolean previousPositionHasSameHeader(int position) {
        return position != 0 && this.mDelegate.getHeaderId(position) == this.mDelegate.getHeaderId(position - 1);
    }

    private void recycleHeaderIfExists(WrapperView wv) {
        View view = wv.mHeader;
        if (view != null) {
            view.setVisibility(0);
            this.mHeaderCache.add(view);
        }
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean areAllItemsEnabled() {
        return this.mDelegate.areAllItemsEnabled();
    }

    public boolean equals(Object o) {
        return this.mDelegate.equals(o);
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mDelegate.getCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    public View getDropDownView(int position, View convertView, ViewGroup parent) {
        return ((BaseAdapter) this.mDelegate).getDropDownView(position, convertView, parent);
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersAdapter
    public long getHeaderId(int position) {
        return this.mDelegate.getHeaderId(position);
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersAdapter
    public View getHeaderView(int position, View convertView, ViewGroup parent) {
        return this.mDelegate.getHeaderView(position, convertView, parent);
    }

    @Override // android.widget.Adapter
    public Object getItem(int position) {
        return this.mDelegate.getItem(position);
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return this.mDelegate.getItemId(position);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int position) {
        return this.mDelegate.getItemViewType(position);
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return this.mDelegate.getViewTypeCount();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean hasStableIds() {
        return this.mDelegate.hasStableIds();
    }

    public int hashCode() {
        return this.mDelegate.hashCode();
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public boolean isEmpty() {
        return this.mDelegate.isEmpty();
    }

    @Override // android.widget.BaseAdapter, android.widget.ListAdapter
    public boolean isEnabled(int position) {
        return this.mDelegate.isEnabled(position);
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        ((BaseAdapter) this.mDelegate).notifyDataSetChanged();
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetInvalidated() {
        ((BaseAdapter) this.mDelegate).notifyDataSetInvalidated();
    }

    public void setDivider(Drawable divider, int dividerHeight) {
        this.mDivider = divider;
        this.mDividerHeight = dividerHeight;
        notifyDataSetChanged();
    }

    public void setOnHeaderClickListener(OnHeaderClickListener onHeaderClickListener) {
        this.mOnHeaderClickListener = onHeaderClickListener;
    }

    public String toString() {
        return this.mDelegate.toString();
    }

    @Override // android.widget.Adapter
    public WrapperView getView(int position, View convertView, ViewGroup parent) {
        View configureHeader;
        WrapperView wrapperView = convertView == null ? new WrapperView(this.mContext) : (WrapperView) convertView;
        View view = this.mDelegate.getView(position, wrapperView.mItem, parent);
        if (previousPositionHasSameHeader(position)) {
            recycleHeaderIfExists(wrapperView);
            configureHeader = null;
        } else {
            configureHeader = configureHeader(wrapperView, position);
        }
        boolean z = view instanceof Checkable;
        if (z && !(wrapperView instanceof CheckableWrapperView)) {
            wrapperView = new CheckableWrapperView(this.mContext);
        } else if (!z && (wrapperView instanceof CheckableWrapperView)) {
            wrapperView = new WrapperView(this.mContext);
        }
        wrapperView.update(view, configureHeader, this.mDivider, this.mDividerHeight);
        return wrapperView;
    }
}
