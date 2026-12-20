package defpackage;

import org.mozilla.javascript.Token;

/* loaded from: classes.dex */
public abstract class CLSlJ9DB {
    public static final wf0ukyY f6rOkeW = new wf0ukyY(EffectDef_kpF3wsvz.f6rOkeW, DepthMeshTextureRenderer.rGxYDgGQl);

    public static final wf0ukyY f6rOkeW(pTHZBN5D pthzbn5d, Rn7KVJ rn7KVJ, PoseTrack_A9wpCYS a9wpCYS, int i) {
        if (pthzbn5d.equals(EffectDef_kpF3wsvz.f6rOkeW) && EffectDef_kpF3wsvz.efpUr(rn7KVJ, DepthMeshTextureRenderer.rGxYDgGQl)) {
            a9wpCYS.rinpGNjq6(-1073795767);
            a9wpCYS.VqSO4Lt(false);
            return f6rOkeW;
        }
        a9wpCYS.rinpGNjq6(-1073744896);
        boolean Ads_z = true;
        boolean z2 = (((i & 14) ^ 6) > 4 && a9wpCYS.HFMOOd6dn(pthzbn5d)) || (i & 6) == 4;
        if ((((i & Token.DOT) ^ 48) <= 32 || !a9wpCYS.HFMOOd6dn(rn7KVJ)) && (i & 48) != 32) {
            Ads_z = false;
        }
        boolean z3 = z2 | Ads_z;
        Object NypfFTf = a9wpCYS.NypfFTf();
        if (z3 || NypfFTf == FIgRr.f6rOkeW) {
            NypfFTf = new wf0ukyY(pthzbn5d, rn7KVJ);
            a9wpCYS.IlzY9q(NypfFTf);
        }
        wf0ukyY wf0ukyy = (wf0ukyY) NypfFTf;
        a9wpCYS.VqSO4Lt(false);
        return wf0ukyy;
    }
}
