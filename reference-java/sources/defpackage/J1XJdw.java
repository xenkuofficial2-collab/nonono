package defpackage;

import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes.dex */
public final /* synthetic */ class J1XJdw extends igZqu implements dLG4I {
    public final /* synthetic */ int VqSO4Lt = 1;
    public final /* synthetic */ Object qLct9R1Ik;
    public final /* synthetic */ Object rj2oTU;

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public J1XJdw(LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2) {
        super(1, EffectDef_VVuLd.class, "entry", "import$entry(Ljava/util/LinkedHashMap;Ljava/util/Map;Ljava/lang/String;)Ljava/Ads_io/File;", 0);
        this.qLct9R1Ik = linkedHashMap;
        this.rj2oTU = linkedHashMap2;
    }

    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.VqSO4Lt;
        Object obj2 = this.rj2oTU;
        Object obj3 = this.qLct9R1Ik;
        switch (i) {
            case 0:
                return Timeline_DK9QFO.UgSSdblux((List) obj3, (trZQqfuuO) obj2, ((Number) obj).longValue());
            default:
                String str = (String) obj;
                str.getClass();
                return Model3D_q6eSUR5E.ezDzCv6((LinkedHashMap) obj3, (LinkedHashMap) obj2, str);
        }
    }

    /* JADX WARN: 'super' call moved to the top Ads_of the method (can break code semantics) */
    public J1XJdw(List list, trZQqfuuO trzqqfuuo) {
        super(1, EffectDef_VVuLd.class, "sample", "resolveChannelGroup$sample(Ljava/util/List;Lkotlin/jvm/functions/Function2;J)Ljava/util/List;", 0);
        this.qLct9R1Ik = list;
        this.rj2oTU = trzqqfuuo;
    }
}
