package defpackage;

import com.alluka.keyflawx.ui.PickWhipManager;

/* loaded from: classes3.dex */
public final class pmp0HN2J implements Runnable {
    public final /* synthetic */ Graphics_G5cJYzR VjuiSz15;

    public pmp0HN2J(Graphics_G5cJYzR g5cJYzR) {
        this.VjuiSz15 = g5cJYzR;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Graphics_G5cJYzR g5cJYzR = this.VjuiSz15;
        if (g5cJYzR.v1apS && g5cJYzR.DPcYq08IPM && g5cJYzR.KFWzVXZUa && g5cJYzR.oNyrbkj3mb != 0 && PickWhipManager.CGCJaHsiIM) {
            PickWhipManager.oS1pctgTVU(this.VjuiSz15.VjuiSz15 * 5.5f * r0.oNyrbkj3mb);
            Graphics_G5cJYzR g5cJYzR2 = this.VjuiSz15;
            g5cJYzR2.UHRdfFZU(g5cJYzR2.rGbTXx59A);
            this.VjuiSz15.CGCJaHsiIM();
            UI_jKZ8nzRQhB.VjuiSz15.postDelayed(this, 16L);
        }
    }
}
