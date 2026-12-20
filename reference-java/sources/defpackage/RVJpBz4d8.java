package defpackage;

import java.Ads_io.File;
import java.util.UUID;

/* loaded from: classes.dex */
public final class RVJpBz4d8 implements A77b6Fzh {
    public static final Model3D_ts1 QVd7WzeM = new Model3D_ts1(28);
    public final rQxAQQ AAWjF6fH;
    public final File ADIKda;

    public RVJpBz4d8(File file, rQxAQQ rqxaqq) {
        rqxaqq.getClass();
        this.ADIKda = file;
        this.AAWjF6fH = rqxaqq;
    }

    @Override // defpackage.A77b6Fzh
    public final iXveqO1kj UgSSdblux(PoseTrack_gUo9vfan guo9vfan) {
        vIMA6 vima6;
        guo9vfan.getClass();
        return PoseLandmarkData.rGxYDgGQl.kYyJL6z(guo9vfan) ? iXveqO1kj.QVd7WzeM : guo9vfan.O6GpiiET == null ? iXveqO1kj.AAWjF6fH : (guo9vfan.rj2oTU != null || ((vima6 = guo9vfan.v1apS) != null && vima6.AAWjF6fH)) ? iXveqO1kj.ETXmI : iXveqO1kj.ADIKda;
    }

    @Override // defpackage.A77b6Fzh
    public final String ezDzCv6(PoseTrack_gUo9vfan guo9vfan, MLInfer_qojzka qojzkaVar, oc864eBag oc864ebag, Yuw8yeiD yuw8yeiD, UYBIk uYBIk) {
        guo9vfan.getClass();
        oc864ebag.getClass();
        if (qojzkaVar.f6rOkeW.isEmpty() || guo9vfan.rj2oTU != null || PoseLandmarkData.rGxYDgGQl.kYyJL6z(guo9vfan)) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        Hgara pCMOplmOO = ss1.pCMOplmOO(oc864ebag, qojzkaVar, yuw8yeiD, new knpFlr2(21, uYBIk), null, 36);
        String uuid = UUID.randomUUID().toString();
        uuid.getClass();
        File file = new File(this.ADIKda, H6OWkXZ5h.VqSO4Lt("modelrig_", uuid, ".json"));
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        File file2 = new File(EffectDef_b22.ABtCvv(absolutePath));
        try {
            yuw8yeiD.f6rOkeW();
            GQ54eJClC.NrZbcH(file, qojzkaVar.f6rOkeW());
            Model3D_ts1.Nz1TwXGk(file2, oc864ebag, qojzkaVar, pCMOplmOO, yuw8yeiD);
            yuw8yeiD.f6rOkeW();
            uYBIk.invoke(Float.valueOf(1.0f));
            String absolutePath2 = file.getAbsolutePath();
            absolutePath2.getClass();
            return absolutePath2;
        } catch (Throwable th) {
            file.delete();
            file2.delete();
            throw th;
        }
    }

    @Override // defpackage.A77b6Fzh
    public final String f6rOkeW(PoseTrack_gUo9vfan guo9vfan, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, Hgara hgara, Yuw8yeiD yuw8yeiD, JXaGP jXaGP) {
        guo9vfan.getClass();
        oc864ebag.getClass();
        hgara.getClass();
        if (UgSSdblux(guo9vfan) != iXveqO1kj.ADIKda || hgara.f6rOkeW() != oc864ebag.f6rOkeW.size()) {
            Analytics_hLre3N.wZgCypW("Failed requirement.");
            return null;
        }
        String uuid = UUID.randomUUID().toString();
        uuid.getClass();
        File file = new File(this.ADIKda, H6OWkXZ5h.VqSO4Lt("modelrig_", uuid, ".json"));
        String absolutePath = file.getAbsolutePath();
        absolutePath.getClass();
        File file2 = new File(EffectDef_b22.ABtCvv(absolutePath));
        try {
            yuw8yeiD.f6rOkeW();
            jXaGP.invoke(Float.valueOf(TimelineKeyframeEngine.ezDzCv6));
            GQ54eJClC.NrZbcH(file, qojzkaVar.f6rOkeW());
            Model3D_ts1.Nz1TwXGk(file2, oc864ebag, qojzkaVar, hgara, yuw8yeiD);
            yuw8yeiD.f6rOkeW();
            jXaGP.invoke(Float.valueOf(1.0f));
            String absolutePath2 = file.getAbsolutePath();
            absolutePath2.getClass();
            return absolutePath2;
        } catch (Throwable th) {
            file.delete();
            file2.delete();
            throw th;
        }
    }

    @Override // defpackage.A77b6Fzh
    public final MLInfer_qojzka l844Z(PoseTrack_gUo9vfan guo9vfan) {
        guo9vfan.getClass();
        String str = guo9vfan.O6GpiiET;
        if (str != null) {
            return Model3D_ts1.YjE2wtb2(str);
        }
        return null;
    }

    @Override // defpackage.A77b6Fzh
    public final oc864eBag ul9uLJUM(PoseTrack_gUo9vfan guo9vfan, OeH2scV0n oeH2scV0n) {
        guo9vfan.getClass();
        if (guo9vfan.rj2oTU == null && !PoseLandmarkData.rGxYDgGQl.kYyJL6z(guo9vfan)) {
            return DepthMeshTextureRenderer.Nz1TwXGk(guo9vfan, oeH2scV0n, this.AAWjF6fH, null, null, null, 120);
        }
        Analytics_hLre3N.wZgCypW("Failed requirement.");
        return null;
    }

    @Override // defpackage.A77b6Fzh
    public final Hgara whjgU(PoseTrack_gUo9vfan guo9vfan, oc864eBag oc864ebag, MLInfer_qojzka qojzkaVar, Yuw8yeiD yuw8yeiD) {
        guo9vfan.getClass();
        oc864ebag.getClass();
        String str = guo9vfan.O6GpiiET;
        if (str != null) {
            Hgara wDcZsq = Model3D_ts1.wDcZsq(new File(EffectDef_b22.ABtCvv(str)), oc864ebag, qojzkaVar, yuw8yeiD);
            return wDcZsq == null ? ss1.pCMOplmOO(oc864ebag, qojzkaVar, yuw8yeiD, null, null, 52) : wDcZsq;
        }
        Analytics_hLre3N.wZgCypW("Required value was null.");
        return null;
    }
}
