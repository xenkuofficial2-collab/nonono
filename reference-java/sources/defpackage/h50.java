package defpackage;

import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class h50 implements pr1 {
    public final /* synthetic */ int f6rOkeW;
    public final PoseTrack_BwRocq whjgU;

    public /* synthetic */ h50(PoseTrack_BwRocq bwRocq, int i) {
        this.f6rOkeW = i;
        this.whjgU = bwRocq;
    }

    @Override // defpackage.tr1
    public final Object ul9uLJUM() {
        int i = this.f6rOkeW;
        PoseTrack_BwRocq bwRocq = this.whjgU;
        switch (i) {
            case 0:
                JSONObject jSONObject = (JSONObject) bwRocq.ADIKda;
                Graphics_ucfY3hUbt.lfEweIeJ(jSONObject);
                return jSONObject;
            case 1:
                b80 b80Var = (b80) bwRocq.AAWjF6fH;
                Graphics_ucfY3hUbt.lfEweIeJ(b80Var);
                return b80Var;
            case 2:
                return (y4) bwRocq.QVd7WzeM;
            default:
                return (zo) bwRocq.ETXmI;
        }
    }
}
