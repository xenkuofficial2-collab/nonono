package defpackage;

import android.database.DataSetObserver;

/* loaded from: classes.dex */
public final class fAAli9 extends DataSetObserver {
    public final /* synthetic */ UI_DP4wN3e f6rOkeW;

    public fAAli9(UI_DP4wN3e dP4wN3e) {
        this.f6rOkeW = dP4wN3e;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        UI_DP4wN3e dP4wN3e = this.f6rOkeW;
        dP4wN3e.ADIKda = true;
        dP4wN3e.notifyDataSetChanged();
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        UI_DP4wN3e dP4wN3e = this.f6rOkeW;
        dP4wN3e.ADIKda = false;
        dP4wN3e.notifyDataSetInvalidated();
    }
}
