package se.emilsjolander.stickylistheaders;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ListAdapter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes9.dex */
public interface StickyListHeadersAdapter extends ListAdapter {
    long getHeaderId(int position);

    View getHeaderView(int position, View convertView, ViewGroup parent);
}
