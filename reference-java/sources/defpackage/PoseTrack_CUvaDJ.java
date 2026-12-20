package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import java.util.List;

/* loaded from: classes.dex */
public final class PoseTrack_CUvaDJ implements PointerInputEventHandler {
    public final /* synthetic */ DataModel_j7erPF UgSSdblux;
    public final /* synthetic */ DataModel_j7erPF ezDzCv6;
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ HZG6iE9 l844Z;
    public final /* synthetic */ List ul9uLJUM;
    public final /* synthetic */ DataModel_rDGEZzxE whjgU;

    public PoseTrack_CUvaDJ(int i, DataModel_rDGEZzxE rdgezzxe, DataModel_j7erPF j7erpf, List list, HZG6iE9 hZG6iE9, DataModel_j7erPF j7erpf2) {
        this.f6rOkeW = i;
        this.whjgU = rdgezzxe;
        this.ezDzCv6 = j7erpf;
        this.ul9uLJUM = list;
        this.l844Z = hZG6iE9;
        this.UgSSdblux = j7erpf2;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        final DataModel_rDGEZzxE rdgezzxe = this.whjgU;
        final DataModel_j7erPF j7erpf = this.ezDzCv6;
        final int i2 = 0;
        final int i3 = 1;
        Object ADIKda = StY3WZPBH.ADIKda(xNqlM46, new wN5Uvs(i, rdgezzxe, j7erpf, 2), new OeH2scV0n() { // from class: EabKttjW
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i4 = i2;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DataModel_j7erPF j7erpf2 = j7erpf;
                DataModel_rDGEZzxE rdgezzxe2 = rdgezzxe;
                switch (i4) {
                    case 0:
                        rdgezzxe2.ADIKda(-1);
                        j7erpf2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                        break;
                    default:
                        rdgezzxe2.ADIKda(-1);
                        j7erpf2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                        break;
                }
                return rHta768t;
            }
        }, new OeH2scV0n() { // from class: EabKttjW
            @Override // defpackage.OeH2scV0n
            public final Object f6rOkeW() {
                int i4 = i3;
                RHta768t rHta768t = RHta768t.f6rOkeW;
                DataModel_j7erPF j7erpf2 = j7erpf;
                DataModel_rDGEZzxE rdgezzxe2 = rdgezzxe;
                switch (i4) {
                    case 0:
                        rdgezzxe2.ADIKda(-1);
                        j7erpf2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                        break;
                    default:
                        rdgezzxe2.ADIKda(-1);
                        j7erpf2.ADIKda(TimelineKeyframeEngine.ezDzCv6);
                        break;
                }
                return rHta768t;
            }
        }, new PoseTrack_o4Evb(this.ul9uLJUM, this.l844Z, j7erpf, this.UgSSdblux, rdgezzxe, 13), skjdi);
        return ADIKda == cHVQD.ADIKda ? ADIKda : RHta768t.f6rOkeW;
    }
}
