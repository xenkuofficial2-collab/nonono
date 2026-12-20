package defpackage;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;

/* loaded from: classes.dex */
public final class UI_k8uVWV89Z extends PoseTrack_NaYVBm {
    public dLG4I BeCsUfuE;
    public dLG4I HyZdy;
    public lo4IEC IexGxNR;
    public final WHiAFgHTk Nz1TwXGk;
    public final View j8bBm6Bc;
    public dLG4I jFnKp;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public UI_k8uVWV89Z(Context context, dLG4I dlg4i, obTvKK6 obtvkk6, DPe15PS dPe15PS, int i, G03L4g g03L4g) {
        super(context, obtvkk6, i, r4, r5, g03L4g);
        View view = (View) dlg4i.invoke(context);
        WHiAFgHTk wHiAFgHTk = new WHiAFgHTk();
        this.j8bBm6Bc = view;
        this.Nz1TwXGk = wHiAFgHTk;
        setClipChildren(false);
        String valueOf = String.valueOf(i);
        Object l844Z = dPe15PS != null ? dPe15PS.l844Z(valueOf) : null;
        SparseArray<Parcelable> sparseArray = l844Z instanceof SparseArray ? (SparseArray) l844Z : null;
        if (sparseArray != null) {
            view.restoreHierarchyState(sparseArray);
        }
        if (dPe15PS != null) {
            setSavableRegistryEntry(dPe15PS.f6rOkeW(new SfkinLMiv(this, 2), valueOf));
        }
        PoseTrack_b2K87u b2k87u = PoseTrack_b2K87u.LjzdkTaiR;
        this.BeCsUfuE = b2k87u;
        this.jFnKp = b2k87u;
        this.HyZdy = b2k87u;
    }

    public static final void LyrUgTu(UI_k8uVWV89Z k8uvwv89z) {
        k8uvwv89z.setSavableRegistryEntry(null);
    }

    private final void setSavableRegistryEntry(lo4IEC lo4iec) {
        lo4IEC lo4iec2 = this.IexGxNR;
        if (lo4iec2 != null) {
            ((UI_un0) lo4iec2).lfEweIeJ();
        }
        this.IexGxNR = lo4iec;
    }

    public final WHiAFgHTk getDispatcher() {
        return this.Nz1TwXGk;
    }

    public final dLG4I getReleaseBlock() {
        return this.HyZdy;
    }

    public final dLG4I getResetBlock() {
        return this.jFnKp;
    }

    public /* bridge */ /* synthetic */ PoseTrack_UqI6Edatb getSubCompositionView() {
        return null;
    }

    public final dLG4I getUpdateBlock() {
        return this.BeCsUfuE;
    }

    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(dLG4I dlg4i) {
        this.HyZdy = dlg4i;
        setRelease(new SfkinLMiv(this, 3));
    }

    public final void setResetBlock(dLG4I dlg4i) {
        this.jFnKp = dlg4i;
        setReset(new SfkinLMiv(this, 4));
    }

    public final void setUpdateBlock(dLG4I dlg4i) {
        this.BeCsUfuE = dlg4i;
        setUpdate(new SfkinLMiv(this, 5));
    }
}
