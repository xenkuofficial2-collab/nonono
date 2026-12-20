package defpackage;

import androidx.compose.ui.input.pointer.PointerInputEventHandler;

/* loaded from: classes.dex */
public final class PoseTrack_Yzop3 implements PointerInputEventHandler {
    public final /* synthetic */ int f6rOkeW;
    public final /* synthetic */ BjKJWH whjgU;

    public /* synthetic */ PoseTrack_Yzop3(BjKJWH bjKJWH, int i) {
        this.f6rOkeW = i;
        this.whjgU = bjKJWH;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(XNqlM46 xNqlM46, Skjdi skjdi) {
        int i = this.f6rOkeW;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        cHVQD chvqd = cHVQD.ADIKda;
        BjKJWH bjKJWH = this.whjgU;
        switch (i) {
            case 0:
                PoseTrack_QktTpJUK qktTpJUK = (PoseTrack_QktTpJUK) xNqlM46;
                Object SVzd8 = qktTpJUK.SVzd8(new zdYW1(qktTpJUK.f6rOkeW() * 64.0f, bjKJWH, (Skjdi) null), skjdi);
                return SVzd8 == chvqd ? SVzd8 : rHta768t;
            default:
                PoseTrack_QktTpJUK qktTpJUK2 = (PoseTrack_QktTpJUK) xNqlM46;
                qktTpJUK2.getClass();
                Object SVzd82 = ((PoseTrack_QktTpJUK) xNqlM46).SVzd8(new OjzumHf(EffectDef_ts0.tGbU5au(qktTpJUK2).j8bBm6Bc.UgSSdblux(), bjKJWH, null), skjdi);
                return SVzd82 == chvqd ? SVzd82 : rHta768t;
        }
    }
}
