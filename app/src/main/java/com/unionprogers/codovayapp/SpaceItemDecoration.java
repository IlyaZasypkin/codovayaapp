package com.unionprogers.codovayapp;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.View;

import androidx.recyclerview.widget.RecyclerView;

public class SpaceItemDecoration extends RecyclerView.ItemDecoration {
    private final int spaceInPixels;

    public SpaceItemDecoration(int spaceInDp, Context context) {
        // конвертируем dp в пиксели
        Resources r = context.getResources();
        this.spaceInPixels = (int) TypedValue.applyDimension(
                TypedValue.COMPLEX_UNIT_DIP,
                spaceInDp,
                r.getDisplayMetrics()
        );
    }

    @Override
    public void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        int position = parent.getChildAdapterPosition(view);
        // отступ только снизу для всех, кроме последнего
        if (position < state.getItemCount() - 1) {
            outRect.bottom = spaceInPixels;
        }
    }
}