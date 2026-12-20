package defpackage;

import android.view.View;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class UI_EPwTgX59 implements View.OnFocusChangeListener {
    public final /* synthetic */ SearchView f6rOkeW;

    public UI_EPwTgX59(SearchView searchView) {
        this.f6rOkeW = searchView;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean Ads_z) {
        SearchView searchView = this.f6rOkeW;
        View.OnFocusChangeListener onFocusChangeListener = searchView.w1oFEcp8;
        if (onFocusChangeListener != null) {
            onFocusChangeListener.onFocusChange(searchView, Ads_z);
        }
    }
}
