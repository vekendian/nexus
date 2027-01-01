package org.vekendian.nexus.ui.adapter;

import android.widget.SectionIndexer;

/** Adapter base whose fast-scroll index splits the list into 20 equal sections labelled by start position. */
public abstract class SectionedBaseAdapter extends LongClickForwardingAdapter implements SectionIndexer {
    private static final int SECTION_COUNT = 20;

    @Override
    public int getPositionForSection(int sectionIndex) {
        int count = getCount();
        int position = (int) (((double) sectionIndex) * (((double) count) / 20.0d));
        if (position < 0) {
            position = 0;
        }
        return position >= count ? count - 1 : position;
    }

    @Override
    public int getSectionForPosition(int position) {
        int section = (int) (((double) position) / (((double) getCount()) / 20.0d));
        if (section < 0) {
            section = 0;
        }
        return section >= SECTION_COUNT ? SECTION_COUNT - 1 : section;
    }

    @Override
    public Object[] getSections() {
        Object[] sections = new Object[SECTION_COUNT];
        double sectionSize = ((double) getCount()) / 20.0d;
        for (int section = 0; section < SECTION_COUNT; section++) {
            sections[section] = Integer.valueOf((int) (((double) section) * sectionSize));
        }
        return sections;
    }
}
