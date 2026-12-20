package defpackage;

import android.content.Context;

/* loaded from: classes.dex */
public final class SNmDGsX implements w6bMYA {
    public final String AAWjF6fH;
    public final Context ADIKda;
    public final boolean ETXmI;
    public final xTCUf4aI LyrUgTu;
    public final WorkMgr_w0 QVd7WzeM;
    public boolean wZgCypW;
    public final boolean yzolvGg;

    public SNmDGsX(Context context, String str, WorkMgr_w0 w0Var, boolean Ads_z, boolean z2) {
        w0Var.getClass();
        this.ADIKda = context;
        this.AAWjF6fH = str;
        this.QVd7WzeM = w0Var;
        this.ETXmI = Ads_z;
        this.yzolvGg = z2;
        this.LyrUgTu = new xTCUf4aI(new UI_XLz1l(5, this));
    }

    @Override // defpackage.w6bMYA
    public final bY81JwVKU K9OlLG() {
        return ((Jdh5L) this.LyrUgTu.getValue()).f6rOkeW(true);
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
        xTCUf4aI xtcuf4ai = this.LyrUgTu;
        if (xtcuf4ai.f6rOkeW()) {
            ((Jdh5L) xtcuf4ai.getValue()).close();
        }
    }

    @Override // defpackage.w6bMYA
    public final void setWriteAheadLoggingEnabled(boolean Ads_z) {
        xTCUf4aI xtcuf4ai = this.LyrUgTu;
        if (xtcuf4ai.f6rOkeW()) {
            Jdh5L jdh5L = (Jdh5L) xtcuf4ai.getValue();
            jdh5L.getClass();
            jdh5L.setWriteAheadLoggingEnabled(Ads_z);
        }
        this.wZgCypW = Ads_z;
    }
}
