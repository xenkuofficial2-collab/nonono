package defpackage;

import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class PoseTrack_JFbgS extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ DataModel_ku1nCC8J qLct9R1Ik;
    public final /* synthetic */ String rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public PoseTrack_JFbgS(DataModel_ku1nCC8J ku1ncc8j, String str, int i) {
        super(1, EffectDef_VVuLd.class, "setContent", "EditorScreenContent$lambda$2210$CameraPanelSection$setContent(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Lcom/angkin/keyflow/model/LayerContent$Camera;)V", 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 1:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                super(1, EffectDef_VVuLd.class, "setBase", "EditorScreenContent$lambda$2210$CameraPanelSection$setBase(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;F)V", 0);
                break;
            case 2:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                super(1, EffectDef_VVuLd.class, "setContent", "EditorScreenContent$lambda$2210$LightPanelSection$setContent$1781(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Lcom/angkin/keyflow/model/LayerContent$Light;)V", 0);
                break;
            case 3:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                super(1, EffectDef_VVuLd.class, "setContent", "EditorScreenContent$lambda$2210$LightPanelSection$setContent$1781(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Lcom/angkin/keyflow/model/LayerContent$Light;)V", 0);
                break;
            case 4:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                super(1, EffectDef_VVuLd.class, "setPath", "EditorScreenContent$lambda$2210$PathEditPanelSection$setPath(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Lcom/angkin/keyflow/model/LayerContent$VectorPath;)V", 0);
                break;
            case 5:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                super(1, EffectDef_VVuLd.class, "setSettings", "EditorScreenContent$lambda$2210$SceneLabHost$setSettings(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Lcom/angkin/keyflow/model3d/scene/SceneSettings;)V", 0);
                break;
            case 6:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                super(1, EffectDef_VVuLd.class, "setSettings", "EditorScreenContent$lambda$2210$SceneLabHost$setSettings(Landroidx/compose/runtime/snapshots/SnapshotStateList;Ljava/lang/String;Lcom/angkin/keyflow/model3d/scene/SceneSettings;)V", 0);
                break;
            default:
                this.qLct9R1Ik = ku1ncc8j;
                this.rj2oTU = str;
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        int i2 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        String str = this.rj2oTU;
        DataModel_ku1nCC8J ku1ncc8j = this.qLct9R1Ik;
        switch (i) {
            case 0:
                Qcmk62 qcmk62 = (Qcmk62) obj;
                qcmk62.getClass();
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        i2 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, str)) {
                        i2++;
                    }
                }
                if (i2 != -1) {
                    ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, qcmk62, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                    break;
                }
                break;
            case 1:
                float floatValue = ((Number) obj).floatValue();
                ListIterator listIterator2 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (!l3yuamda62.hasNext()) {
                        i2 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str)) {
                        i2++;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i2);
                BR5hKZl9 bR5hKZl9 = wrzndvw != null ? wrzndvw.ul9uLJUM : null;
                Qcmk62 qcmk622 = bR5hKZl9 instanceof Qcmk62 ? (Qcmk62) bR5hKZl9 : null;
                if (i2 != -1 && qcmk622 != null) {
                    ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, Qcmk62.f6rOkeW(qcmk622, floatValue, null, null, 6), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                    break;
                }
                break;
            case 2:
                p1HJVeMJ1 p1hjvemj1 = (p1HJVeMJ1) obj;
                p1hjvemj1.getClass();
                Timeline_G5BExk.mkerS(ku1ncc8j, str, p1hjvemj1);
                break;
            case 3:
                p1HJVeMJ1 p1hjvemj12 = (p1HJVeMJ1) obj;
                p1hjvemj12.getClass();
                Timeline_G5BExk.mkerS(ku1ncc8j, str, p1hjvemj12);
                break;
            case 4:
                I3SCFW i3scfw = (I3SCFW) obj;
                i3scfw.getClass();
                ListIterator listIterator3 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                    if (!l3yuamda63.hasNext()) {
                        i2 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda63.next()).f6rOkeW, str)) {
                        i2++;
                    }
                }
                if (i2 != -1 && !EffectDef_kpF3wsvz.efpUr(((wrznDVW) ku1ncc8j.get(i2)).ul9uLJUM, i3scfw)) {
                    ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, i3scfw, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                    break;
                }
                break;
            case 5:
                S3jQSesO s3jQSesO = (S3jQSesO) obj;
                s3jQSesO.getClass();
                Timeline_G5BExk.pKfbhz1(ku1ncc8j, str, s3jQSesO);
                break;
            default:
                S3jQSesO s3jQSesO2 = (S3jQSesO) obj;
                s3jQSesO2.getClass();
                Timeline_G5BExk.pKfbhz1(ku1ncc8j, str, s3jQSesO2);
                break;
        }
        return rHta768t;
    }
}
