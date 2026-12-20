package defpackage;

import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.widget.SearchView;

/* loaded from: classes.dex */
public final class UI_VUHNla implements AdapterView.OnItemClickListener {
    public final /* synthetic */ SearchView ADIKda;

    public UI_VUHNla(SearchView searchView) {
        this.ADIKda = searchView;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.ADIKda.pCMOplmOO(i);
    }
}
