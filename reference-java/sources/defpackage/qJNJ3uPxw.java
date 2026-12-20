package defpackage;

import java.util.Map;

/* loaded from: classes2.dex */
public final /* synthetic */ class qJNJ3uPxw extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ boolean rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public qJNJ3uPxw(int i, dLG4I dlg4i, boolean Ads_z) {
        super(1, EffectDef_VVuLd.class, "write", "ExpressionPanelHost$write(Lkotlin/jvm/functions/Function1;ZLjava/lang/String;)V", 0);
        this.VqSO4Lt = i;
        switch (i) {
            case 1:
                this.qLct9R1Ik = dlg4i;
                this.rj2oTU = Ads_z;
                super(1, EffectDef_VVuLd.class, "write", "ExpressionPanelHost$write(Lkotlin/jvm/functions/Function1;ZLjava/lang/String;)V", 0);
                break;
            default:
                this.qLct9R1Ik = dlg4i;
                this.rj2oTU = Ads_z;
                break;
        }
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        Object obj2 = this.qLct9R1Ik;
        boolean Ads_z = this.rj2oTU;
        switch (i) {
            case 0:
                String str = (String) obj;
                str.getClass();
                ((dLG4I) obj2).invoke(new z55NQeg(str, Ads_z));
                return rHta768t;
            case 1:
                String str2 = (String) obj;
                str2.getClass();
                ((dLG4I) obj2).invoke(new z55NQeg(str2, Ads_z));
                return rHta768t;
            default:
                return Boolean.valueOf(EffectDef_kpF3wsvz.ADIKda((String) obj, (Map) obj2, Ads_z));
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public qJNJ3uPxw(boolean Ads_z, Map map) {
        super(1, EffectDef_VVuLd.class, "foldsAt", "EditorCanvas_dmKeXIk$foldsAt(ZLjava/util/Map;Ljava/lang/String;)Z", 0);
        this.VqSO4Lt = 2;
        this.rj2oTU = Ads_z;
        this.qLct9R1Ik = map;
    }
}
