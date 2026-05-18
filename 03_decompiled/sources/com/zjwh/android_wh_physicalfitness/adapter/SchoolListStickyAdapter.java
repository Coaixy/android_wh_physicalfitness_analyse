package com.zjwh.android_wh_physicalfitness.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.zjwh.android_wh_physicalfitness.R;
import com.zjwh.android_wh_physicalfitness.entity.School;
import java.util.List;
import se.emilsjolander.stickylistheaders.StickyListHeadersAdapter;

/* loaded from: /Users/coaixy/Documents/sport_world/dd3616ec50742b94cfb89a9e990788ed/classes7.dex */
public class SchoolListStickyAdapter extends BaseAdapter implements StickyListHeadersAdapter {
    private LayoutInflater mInflater;
    private List<School> schoolList;

    public class HeaderViewHolder {
        TextView text;

        public HeaderViewHolder() {
        }
    }

    public class ViewHolder {
        TextView text;

        public ViewHolder() {
        }
    }

    public SchoolListStickyAdapter(Context context, List<School> schoolList) {
        this.mInflater = LayoutInflater.from(context);
        this.schoolList = schoolList;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        List<School> list = this.schoolList;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersAdapter
    public long getHeaderId(int position) {
        return this.schoolList.get(position).getFirstLetter().charAt(0);
    }

    @Override // se.emilsjolander.stickylistheaders.StickyListHeadersAdapter
    public View getHeaderView(int position, View convertView, ViewGroup parent) {
        View view;
        HeaderViewHolder headerViewHolder;
        if (convertView == null) {
            headerViewHolder = new HeaderViewHolder();
            view = this.mInflater.inflate(R.layout.item_school_alpha, parent, false);
            headerViewHolder.text = (TextView) view;
            view.setTag(headerViewHolder);
        } else {
            view = convertView;
            headerViewHolder = (HeaderViewHolder) convertView.getTag();
        }
        headerViewHolder.text.setText(this.schoolList.get(position).getFirstLetter());
        return view;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    @Override // android.widget.Adapter
    public View getView(int position, View convertView, ViewGroup parent) {
        View view;
        ViewHolder viewHolder;
        if (convertView == null) {
            viewHolder = new ViewHolder();
            view = this.mInflater.inflate(R.layout.item_school, parent, false);
            viewHolder.text = (TextView) view.findViewById(R.id.school_name);
            view.setTag(viewHolder);
        } else {
            view = convertView;
            viewHolder = (ViewHolder) convertView.getTag();
        }
        viewHolder.text.setText(this.schoolList.get(position).getName());
        return view;
    }

    @Override // android.widget.Adapter
    public School getItem(int position) {
        if (position < this.schoolList.size()) {
            return this.schoolList.get(position);
        }
        return null;
    }
}
