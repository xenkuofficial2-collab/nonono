package defpackage;

import android.content.pm.ApkChecksum;
import android.content.pm.PackageManager$OnChecksumsReadyListener;
import java.util.List;

/* loaded from: classes2.dex */
public final class m5 implements PackageManager$OnChecksumsReadyListener {
    public final /* synthetic */ int f6rOkeW;
    public final Object whjgU;

    public m5() {
        this.f6rOkeW = 0;
        this.whjgU = new l81();
    }

    public final void onChecksumsReady(List list) {
        int type;
        byte[] value;
        int type2;
        byte[] value2;
        int type3;
        byte[] value3;
        int i = this.f6rOkeW;
        int i2 = 0;
        Object obj = this.whjgU;
        switch (i) {
            case 0:
                if (list == null) {
                    ((l81) obj).ezDzCv6("");
                    break;
                } else {
                    try {
                        int size = list.size();
                        while (i2 < size) {
                            ApkChecksum UgSSdblux = UI_tHwGk9.UgSSdblux(list.get(i2));
                            type = UgSSdblux.getType();
                            if (type == 8) {
                                d61 UgSSdblux2 = d61.UgSSdblux.UgSSdblux();
                                value = UgSSdblux.getValue();
                                ((l81) obj).ezDzCv6(UgSSdblux2.HFMOOd6dn(value.length, value));
                                break;
                            } else {
                                i2++;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                    ((l81) obj).ezDzCv6("");
                    break;
                }
            case 1:
                l81 l81Var = (l81) obj;
                if (list == null) {
                    l81Var.ezDzCv6(null);
                    break;
                } else {
                    try {
                        int size2 = list.size();
                        for (int i3 = 0; i3 < size2; i3++) {
                            ApkChecksum UgSSdblux3 = UI_tHwGk9.UgSSdblux(list.get(i3));
                            type2 = UgSSdblux3.getType();
                            if (type2 == 8) {
                                value2 = UgSSdblux3.getValue();
                                int length = value2.length;
                                char[] cArr = new char[length + length];
                                while (i2 < value2.length) {
                                    byte Ads_b = value2[i2];
                                    char[] cArr2 = Timeline_lEaEuxc.NypfFTf;
                                    int i4 = i2 + i2;
                                    cArr[i4] = cArr2[(Ads_b & 255) >>> 4];
                                    cArr[i4 + 1] = cArr2[Ads_b & 15];
                                    i2++;
                                }
                                l81Var.ezDzCv6(new String(cArr));
                                break;
                            }
                        }
                        l81Var.ezDzCv6(null);
                        break;
                    } catch (Throwable unused2) {
                        l81Var.ezDzCv6(null);
                        return;
                    }
                }
            default:
                zf7veNueC zf7venuec = (zf7veNueC) obj;
                if (list == null) {
                    zf7venuec.f6rOkeW("");
                    break;
                } else {
                    try {
                        int size3 = list.size();
                        while (i2 < size3) {
                            ApkChecksum UgSSdblux4 = UI_tHwGk9.UgSSdblux(list.get(i2));
                            type3 = UgSSdblux4.getType();
                            if (type3 == 8) {
                                d61 UgSSdblux5 = d61.UgSSdblux.UgSSdblux();
                                value3 = UgSSdblux4.getValue();
                                zf7venuec.f6rOkeW(UgSSdblux5.HFMOOd6dn(value3.length, value3));
                                break;
                            } else {
                                i2++;
                            }
                        }
                    } catch (Throwable unused3) {
                    }
                    zf7venuec.f6rOkeW("");
                    break;
                }
        }
    }

    public /* synthetic */ m5(int i, Object obj) {
        this.f6rOkeW = i;
        this.whjgU = obj;
    }
}
