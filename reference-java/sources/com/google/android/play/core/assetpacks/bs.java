package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import defpackage.BGai3;
import defpackage.H6OWkXZ5h;
import defpackage.NmlOR8;
import defpackage.SKWcI1I;
import defpackage.hLre3N;
import defpackage.kkE67MZZm;

/* loaded from: classes2.dex */
public final class bs {
    public final String ADIKda;
    public final int HFMOOd6dn;
    public final int UgSSdblux;
    public final int ezDzCv6;
    public final String f6rOkeW;
    public final long l844Z;
    public final String pCMOplmOO;
    public final long ul9uLJUM;
    public final int whjgU;

    public bs(String str, int i, int i2, long j, long j2, int i3, int i4, String str2, String str3) {
        if (str == null) {
            hLre3N.HFMOOd6dn("Null name");
            throw null;
        }
        this.f6rOkeW = str;
        this.whjgU = i;
        this.ezDzCv6 = i2;
        this.ul9uLJUM = j;
        this.l844Z = j2;
        this.UgSSdblux = i3;
        this.HFMOOd6dn = i4;
        if (str2 == null) {
            hLre3N.HFMOOd6dn("Null availableVersionTag");
            throw null;
        }
        this.pCMOplmOO = str2;
        if (str3 != null) {
            this.ADIKda = str3;
        } else {
            hLre3N.HFMOOd6dn("Null installedVersionTag");
            throw null;
        }
    }

    public static bs f6rOkeW(Bundle bundle, String str, SKWcI1I sKWcI1I, NmlOR8 nmlOR8, BGai3 bGai3) {
        int yzolvGg = bGai3.yzolvGg(bundle.getInt(kkE67MZZm.HFMOOd6dn("status", str)));
        int i = bundle.getInt(kkE67MZZm.HFMOOd6dn("error_code", str));
        long j = bundle.getLong(kkE67MZZm.HFMOOd6dn("bytes_downloaded", str));
        long j2 = bundle.getLong(kkE67MZZm.HFMOOd6dn("total_bytes_to_download", str));
        double f6rOkeW = sKWcI1I.f6rOkeW(str);
        long j3 = bundle.getLong(kkE67MZZm.HFMOOd6dn("pack_version", str));
        long j4 = bundle.getLong(kkE67MZZm.HFMOOd6dn("pack_base_version", str));
        int i2 = 1;
        if (yzolvGg == 4) {
            if (j4 != 0 && j4 != j3) {
                i2 = 2;
            }
            yzolvGg = 4;
        }
        return new bs(str, yzolvGg, i, j, j2, (int) Math.rint(f6rOkeW * 100.0d), i2, bundle.getString(kkE67MZZm.HFMOOd6dn("pack_version_tag", str), String.valueOf(bundle.getInt("app_version_code"))), nmlOR8.f6rOkeW(str));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof bs) {
            bs bsVar = (bs) obj;
            if (this.f6rOkeW.equals(bsVar.f6rOkeW) && this.whjgU == bsVar.whjgU && this.ezDzCv6 == bsVar.ezDzCv6 && this.ul9uLJUM == bsVar.ul9uLJUM && this.l844Z == bsVar.l844Z && this.UgSSdblux == bsVar.UgSSdblux && this.HFMOOd6dn == bsVar.HFMOOd6dn && this.pCMOplmOO.equals(bsVar.pCMOplmOO) && this.ADIKda.equals(bsVar.ADIKda)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f6rOkeW.hashCode() ^ 1000003;
        long j = this.l844Z;
        long j2 = this.ul9uLJUM;
        return this.ADIKda.hashCode() ^ (((((((((((((((hashCode * 1000003) ^ this.whjgU) * 1000003) ^ this.ezDzCv6) * 1000003) ^ ((int) ((j2 >>> 32) ^ j2))) * 1000003) ^ ((int) (j ^ (j >>> 32)))) * 1000003) ^ this.UgSSdblux) * 1000003) ^ this.HFMOOd6dn) * 1000003) ^ this.pCMOplmOO.hashCode()) * 1000003);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AssetPackState{name=");
        sb.append(this.f6rOkeW);
        sb.append(", status=");
        sb.append(this.whjgU);
        sb.append(", errorCode=");
        sb.append(this.ezDzCv6);
        sb.append(", bytesDownloaded=");
        sb.append(this.ul9uLJUM);
        sb.append(", totalBytesToDownload=");
        sb.append(this.l844Z);
        sb.append(", transferProgressPercentage=");
        sb.append(this.UgSSdblux);
        sb.append(", updateAvailability=");
        sb.append(this.HFMOOd6dn);
        sb.append(", availableVersionTag=");
        sb.append(this.pCMOplmOO);
        sb.append(", installedVersionTag=");
        return H6OWkXZ5h.rGxYDgGQl(this.ADIKda, "}", sb);
    }
}
