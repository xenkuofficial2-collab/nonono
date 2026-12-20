package defpackage;

import android.view.DragEvent;
import android.view.View;
import androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1;
import defpackage.WPeoRG;
import defpackage.PoseTrack_nywyC;

/* loaded from: classes.dex */
public final class PoseTrack_nywyC implements View.OnDragListener, E3O5nEzJ {
    public final AndroidDragAndDropManager$modifier$1 ezDzCv6;
    public final wL89hH0Zv f6rOkeW;
    public final iCy4id whjgU;

    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1] */
    public PoseTrack_nywyC() {
        wL89hH0Zv wl89hh0zv = new wL89hH0Zv();
        wl89hh0zv.u7AVZt5 = 0L;
        this.f6rOkeW = wl89hh0zv;
        this.whjgU = new iCy4id(0);
        this.ezDzCv6 = new pGtTvCWjs() { // from class: androidx.compose.ui.draganddrop.AndroidDragAndDropManager$modifier$1
            @Override // defpackage.pGtTvCWjs
            public final /* bridge */ /* synthetic */ void ADIKda(WPeoRG wPeoRG) {
            }

            public final boolean equals(Object obj) {
                return obj == this;
            }

            public final int hashCode() {
                return PoseTrack_nywyC.this.f6rOkeW.hashCode();
            }

            @Override // defpackage.pGtTvCWjs
            public final WPeoRG pCMOplmOO() {
                return PoseTrack_nywyC.this.f6rOkeW;
            }
        };
    }

    @Override // android.view.View.OnDragListener
    public final boolean onDrag(View view, DragEvent dragEvent) {
        g6 g6Var = new g6(7, dragEvent);
        int action = dragEvent.getAction();
        wvdViqo9 wvdviqo9 = wvdViqo9.ADIKda;
        iCy4id icy4id = this.whjgU;
        wL89hH0Zv wl89hh0zv = this.f6rOkeW;
        switch (action) {
            case 1:
                DataModel_TXEfk3 tXEfk3 = new DataModel_TXEfk3();
                wPwDD95za wpwdd95za = new wPwDD95za(g6Var, wl89hh0zv, tXEfk3);
                if (wpwdd95za.invoke(wl89hh0zv) == wvdviqo9) {
                    EffectDef_sTjtLM2WD.j8bBm6Bc(wl89hh0zv, wpwdd95za);
                }
                boolean Ads_z = tXEfk3.ADIKda;
                icy4id.getClass();
                Y6xjphrm y6xjphrm = new Y6xjphrm(icy4id);
                while (y6xjphrm.hasNext()) {
                    ((wL89hH0Zv) y6xjphrm.next()).VyNX2();
                }
                break;
            case 2:
                wl89hh0zv.GzHHoVv(g6Var);
                break;
            case 4:
                PoseTrack_mJxlXbh mjxlxbh = new PoseTrack_mJxlXbh(10, g6Var);
                if (mjxlxbh.invoke(wl89hh0zv) == wvdviqo9) {
                    EffectDef_sTjtLM2WD.j8bBm6Bc(wl89hh0zv, mjxlxbh);
                }
                icy4id.clear();
                break;
            case 5:
                wl89hh0zv.tDwmhV29();
                break;
            case 6:
                wl89hh0zv.MknLd6D();
                break;
        }
        return false;
    }
}
