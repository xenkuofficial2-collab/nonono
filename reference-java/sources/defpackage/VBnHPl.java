package defpackage;

import java.util.List;
import java.util.ListIterator;

/* loaded from: classes.dex */
public final /* synthetic */ class VBnHPl implements dLG4I {
    public final /* synthetic */ String AAWjF6fH;
    public final /* synthetic */ int ADIKda;
    public final /* synthetic */ DataModel_ku1nCC8J QVd7WzeM;

    public /* synthetic */ VBnHPl(DataModel_ku1nCC8J ku1ncc8j, String str, int i) {
        this.ADIKda = i;
        this.QVd7WzeM = ku1ncc8j;
        this.AAWjF6fH = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dLG4I
    public final Object invoke(Object obj) {
        int i = this.ADIKda;
        int i2 = -1;
        int i3 = 0;
        RHta768t rHta768t = RHta768t.f6rOkeW;
        DataModel_ku1nCC8J ku1ncc8j = this.QVd7WzeM;
        String str = this.AAWjF6fH;
        switch (i) {
            case 0:
                dLG4I dlg4i = (dLG4I) obj;
                dlg4i.getClass();
                ListIterator listIterator = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda6 = (l3YuaMdA6) listIterator;
                    if (!l3yuamda6.hasNext()) {
                        i3 = -1;
                    } else if (!EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda6.next()).f6rOkeW, str)) {
                        i3++;
                    }
                }
                wrznDVW wrzndvw = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i3);
                BR5hKZl9 bR5hKZl9 = wrzndvw != null ? wrzndvw.ul9uLJUM : null;
                Object obj2 = bR5hKZl9 instanceof I3SCFW ? (I3SCFW) bR5hKZl9 : null;
                if (i3 != -1 && obj2 != null) {
                    ku1ncc8j.set(i3, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i3), null, null, null, (BR5hKZl9) dlg4i.invoke(obj2), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                    break;
                }
                break;
            case 1:
                dLG4I dlg4i2 = (dLG4I) obj;
                dlg4i2.getClass();
                Timeline_G5BExk.mEMVIKn1G(ku1ncc8j, str, dlg4i2);
                break;
            case 2:
                boolean booleanValue = ((Boolean) obj).booleanValue();
                ListIterator listIterator2 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda62 = (l3YuaMdA6) listIterator2;
                    if (l3yuamda62.hasNext()) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda62.next()).f6rOkeW, str)) {
                            i2 = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                if (i2 >= 0 && ((wrznDVW) ku1ncc8j.get(i2)).rGxYDgGQl != booleanValue) {
                    ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, null, null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, booleanValue, null, 1572863));
                    break;
                }
                break;
            case 3:
                dLG4I dlg4i3 = (dLG4I) obj;
                dlg4i3.getClass();
                Timeline_G5BExk.MknLd6D(ku1ncc8j, str, dlg4i3);
                break;
            case 4:
                String str2 = (String) obj;
                str2.getClass();
                Timeline_G5BExk.MknLd6D(ku1ncc8j, str, new Graphics_EvuP78JL3(21, Graphics_k91.VIhQS3(str2)));
                break;
            case 5:
                dLG4I dlg4i4 = (dLG4I) obj;
                dlg4i4.getClass();
                Timeline_G5BExk.MknLd6D(ku1ncc8j, str, dlg4i4);
                break;
            case 6:
                dLG4I dlg4i5 = (dLG4I) obj;
                dlg4i5.getClass();
                ListIterator listIterator3 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda63 = (l3YuaMdA6) listIterator3;
                    if (l3yuamda63.hasNext()) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda63.next()).f6rOkeW, str)) {
                            i2 = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                if (i2 >= 0) {
                    ku1ncc8j.set(i2, dlg4i5.invoke(ku1ncc8j.get(i2)));
                    break;
                }
                break;
            case 7:
                dLG4I dlg4i6 = (dLG4I) obj;
                dlg4i6.getClass();
                Timeline_G5BExk.mEMVIKn1G(ku1ncc8j, str, dlg4i6);
                break;
            case 8:
                List list = (List) obj;
                list.getClass();
                Timeline_G5BExk.xiLTFQbO(ku1ncc8j, str, list);
                break;
            case 9:
                pbcfT pbcft = (pbcfT) obj;
                pbcft.getClass();
                ListIterator listIterator4 = ku1ncc8j.listIterator();
                while (true) {
                    l3YuaMdA6 l3yuamda64 = (l3YuaMdA6) listIterator4;
                    if (l3yuamda64.hasNext()) {
                        if (EffectDef_kpF3wsvz.efpUr(((wrznDVW) l3yuamda64.next()).f6rOkeW, str)) {
                            i2 = i3;
                        } else {
                            i3++;
                        }
                    }
                }
                wrznDVW wrzndvw2 = (wrznDVW) BVWVeKmIb.rhcemTaC(ku1ncc8j, i2);
                BR5hKZl9 bR5hKZl92 = wrzndvw2 != null ? wrzndvw2.ul9uLJUM : null;
                FLGIkr fLGIkr = bR5hKZl92 instanceof FLGIkr ? (FLGIkr) bR5hKZl92 : null;
                if (fLGIkr != 0 && fLGIkr.AAWjF6fH != pbcft) {
                    ku1ncc8j.set(i2, wrznDVW.whjgU((wrznDVW) ku1ncc8j.get(i2), null, null, null, FLGIkr.f6rOkeW(fLGIkr, 0L, null, pbcft, 511), null, null, 0L, 0L, null, null, false, false, false, null, null, null, null, null, false, null, 2097143));
                    break;
                }
                break;
            case 10:
                Timeline_G5BExk.VyNX2(ku1ncc8j, str, new APYNkonMU(((Long) obj).longValue(), 7));
                break;
            default:
                dLG4I dlg4i7 = (dLG4I) obj;
                dlg4i7.getClass();
                Timeline_G5BExk.mEMVIKn1G(ku1ncc8j, str, dlg4i7);
                break;
        }
        return rHta768t;
    }

    public /* synthetic */ VBnHPl(String str, DataModel_ku1nCC8J ku1ncc8j, int i) {
        this.ADIKda = i;
        this.AAWjF6fH = str;
        this.QVd7WzeM = ku1ncc8j;
    }
}
