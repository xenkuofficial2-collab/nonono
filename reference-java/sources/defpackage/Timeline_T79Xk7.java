package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class Timeline_T79Xk7 extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt = 0;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rGxYDgGQl;
    public final /* synthetic */ Object rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_T79Xk7(FPKWETiy fPKWETiy, Context context, bcOBOeMNL bcoboemnl) {
        super(1, EffectDef_VVuLd.class, "use", "EasingGraphEditor$use(Lcom/angkin/keyflow/ui/components/grapheditor/GraphEditorModel$Easing;Landroid/content/Context;Landroidx/compose/runtime/MutableState;Lcom/angkin/keyflow/engine/SegmentEase;)V", 0);
        this.rj2oTU = fPKWETiy;
        this.rGxYDgGQl = context;
        this.qLct9R1Ik = bcoboemnl;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        HyAptSK hyAptSK;
        Object obj2;
        String str;
        String NAGe8g;
        int i = this.VqSO4Lt;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj3 = this.qLct9R1Ik;
        Object obj4 = this.rGxYDgGQl;
        Object obj5 = this.rj2oTU;
        switch (i) {
            case 0:
                jpJVk jpjvk = (jpJVk) obj;
                jpjvk.getClass();
                ((FPKWETiy) obj5).whjgU.invoke(jpjvk);
                ((bcOBOeMNL) obj3).setValue(m6o74.ezDzCv6((Context) obj4, jpjvk));
                return rHta768t;
            case 1:
                String str2 = (String) obj;
                DataModel_rDGEZzxE rdgezzxe = (DataModel_rDGEZzxE) obj4;
                ((bcOBOeMNL) obj3).setValue(str2);
                ((bcOBOeMNL) obj5).setValue(str2);
                rdgezzxe.ADIKda(rdgezzxe.HFMOOd6dn() + 1);
                return rHta768t;
            default:
                String str3 = (String) obj;
                str3.getClass();
                clnTCv2M clntcv2m = (clnTCv2M) obj5;
                DataModel_ku1nCC8J ku1ncc8j = (DataModel_ku1nCC8J) obj4;
                LeA3oG leA3oG = (LeA3oG) obj3;
                if (str3.startsWith("sceneLight:")) {
                    return clntcv2m.YHKDZ(clntcv2m.NKNRY());
                }
                if (cyeEwc3.f6rOkeW(str3) != null) {
                    return clntcv2m.YHKDZ(clntcv2m.tghk91g58());
                }
                if (str3.startsWith("pin:")) {
                    return clntcv2m.YHKDZ(clntcv2m.WEXH8());
                }
                if (str3.startsWith("param:") && T2AXuk0.BeCsUfuE(str3, ":value", false)) {
                    return clntcv2m.YHKDZ(clntcv2m.EGcYD());
                }
                if (str3.equals("pathShape")) {
                    return clntcv2m.YHKDZ(clntcv2m.UmR2BZ());
                }
                if (ModelVideoImportPipeline.rinpGNjq6(str3) != null) {
                    return clntcv2m.YHKDZ(clntcv2m.oxMdjwE());
                }
                hdYbi.QVd7WzeM.getClass();
                if (Model3D_ts1.rGxYDgGQl(str3) != null) {
                    return clntcv2m.YHKDZ(clntcv2m.uOJUj());
                }
                Iterator it = hdYbi.wG8XtF.iterator();
                while (true) {
                    hyAptSK = null;
                    if (it.hasNext()) {
                        obj2 = it.next();
                        if (((hdYbi) obj2).ADIKda.equals(str3)) {
                        }
                    } else {
                        obj2 = null;
                    }
                }
                hdYbi hdybi = (hdYbi) obj2;
                if (hdybi != null) {
                    if (hdybi != hdYbi.nccOKIk2y) {
                        return clntcv2m.YHKDZ(clntcv2m.uOJUj());
                    }
                } else {
                    if (aLKkE.f6rOkeW(str3)) {
                        return clntcv2m.YHKDZ(clntcv2m.qO6lvfHF());
                    }
                    ArrayList arrayList = BF09FfRF7.f6rOkeW;
                    if (str3.startsWith("shape:")) {
                        return clntcv2m.YHKDZ(clntcv2m.BoG8w());
                    }
                    int i2 = OHhjxRwm.f6rOkeW;
                    if (str3.startsWith("path:")) {
                        return clntcv2m.YHKDZ(clntcv2m.xud3bMvuI());
                    }
                    if (str3.startsWith("mask:")) {
                        return clntcv2m.YHKDZ(clntcv2m.UIfetz());
                    }
                    ArrayList arrayList2 = m89cWBg3t.f6rOkeW;
                    if (str3.startsWith("grad:")) {
                        return clntcv2m.YHKDZ(clntcv2m.FVqNx());
                    }
                    if (str3.equals("camera:zoom")) {
                        return clntcv2m.YHKDZ(clntcv2m.tGzhJS());
                    }
                    if (S6reUTiS.f6rOkeW.contains(str3)) {
                        return clntcv2m.YHKDZ(clntcv2m.Zy549());
                    }
                    if (str3.equals("audio:volume")) {
                        return clntcv2m.YHKDZ(clntcv2m.Fp8D8HmU());
                    }
                    if (str3.equals("time:remap")) {
                        return clntcv2m.YHKDZ(clntcv2m.kPbAR());
                    }
                    if (str3.startsWith("fx:")) {
                        String IlzY9q = FrFCZD.IlzY9q(str3, "fx:");
                        str = FrFCZD.RB9Whqf(IlzY9q, ':', IlzY9q);
                    } else {
                        str = null;
                    }
                    if (str != null) {
                        ListIterator listIterator = ku1ncc8j.listIterator();
                        while (true) {
                            l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                            if (l3yuamda6.hasNext()) {
                                HyAptSK UgSSdblux = leA3oG.UgSSdblux(((wrznDVW) l3yuamda6.next()).f6rOkeW, str);
                                if (UgSSdblux != null) {
                                    hyAptSK = UgSSdblux;
                                }
                            }
                        }
                        if (hyAptSK == null || (NAGe8g = hyAptSK.ul9uLJUM()) == null) {
                            NAGe8g = clntcv2m.NAGe8g();
                        }
                        return clntcv2m.YHKDZ(NAGe8g);
                    }
                    if (DepthMeshTextureRenderer.DeqBrqJkz(str3) != null) {
                        return clntcv2m.YHKDZ(clntcv2m.getText());
                    }
                }
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_T79Xk7(bcOBOeMNL bcoboemnl, bcOBOeMNL bcoboemnl2, DataModel_rDGEZzxE rdgezzxe) {
        super(1, EffectDef_VVuLd.class, "pickSlot", "Edit3DScreen$pickSlot(Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableState;Landroidx/compose/runtime/MutableIntState;Ljava/lang/String;)V", 0);
        this.qLct9R1Ik = bcoboemnl;
        this.rj2oTU = bcoboemnl2;
        this.rGxYDgGQl = rdgezzxe;
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public Timeline_T79Xk7(clnTCv2M clntcv2m, DataModel_ku1nCC8J ku1ncc8j, LeA3oG leA3oG) {
        super(1, EffectDef_VVuLd.class, "attributeNavLabel", "EditorScreenContent$attributeNavLabel(Lcom/angkin/keyflow/i18n/Strings;Landroidx/compose/runtime/snapshots/SnapshotStateList;Lcom/angkin/keyflow/engine/EffectStore;Ljava/lang/String;)Ljava/lang/String;", 0);
        this.rj2oTU = clntcv2m;
        this.rGxYDgGQl = ku1ncc8j;
        this.qLct9R1Ik = leA3oG;
    }
}
