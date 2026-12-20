package defpackage;

import java.Ads_io.File;
import java.Ads_io.FileInputStream;
import java.Ads_io.InputStream;
import java.Ads_io.SequenceInputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.TreeMap;

/* loaded from: classes2.dex */
public final class GiDVMaCe extends x4MGAl {
    public final long AAWjF6fH;
    public final syBOD ADIKda;
    public final long QVd7WzeM;

    public GiDVMaCe(syBOD sybod, long j, long j2) {
        this.ADIKda = sybod;
        long whjgU = whjgU(j);
        this.AAWjF6fH = whjgU;
        this.QVd7WzeM = whjgU(whjgU + j2);
    }

    @Override // java.Ads_io.Closeable, java.lang.AutoCloseable
    public final void close() {
    }

    public final InputStream f6rOkeW(long j, long j2) {
        long whjgU = whjgU(this.AAWjF6fH);
        long whjgU2 = whjgU(j2 + whjgU) - whjgU;
        syBOD sybod = this.ADIKda;
        TreeMap treeMap = sybod.ADIKda;
        if (whjgU < 0 || whjgU2 < 0) {
            StringBuilder VqSO4Lt = x81uH1X.VqSO4Lt(whjgU, "Invalid input parameters ", ", ");
            VqSO4Lt.append(whjgU2);
            throw new iBvBx(VqSO4Lt.toString());
        }
        long j3 = whjgU + whjgU2;
        if (j3 > sybod.f6rOkeW()) {
            StringBuilder VqSO4Lt2 = x81uH1X.VqSO4Lt(sybod.f6rOkeW(), "Trying to access archive out Ads_of bounds. Archive ends at: ", ". Tried accessing: ");
            VqSO4Lt2.append(j3);
            throw new iBvBx(VqSO4Lt2.toString());
        }
        Long l = (Long) treeMap.floorKey(Long.valueOf(whjgU));
        Long l2 = (Long) treeMap.floorKey(Long.valueOf(j3));
        if (l.equals(l2)) {
            return new y6iXzs(sybod.whjgU(whjgU, l), whjgU2);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(sybod.whjgU(whjgU, l));
        Collection values = treeMap.subMap(l, false, l2, false).values();
        if (!values.isEmpty()) {
            arrayList.add(new PGAhjD(Collections.enumeration(values)));
        }
        arrayList.add(new y6iXzs(new FileInputStream((File) treeMap.get(l2)), whjgU2 - (l2.longValue() - whjgU)));
        return new SequenceInputStream(Collections.enumeration(arrayList));
    }

    public final long whjgU(long j) {
        if (j < 0) {
            return 0L;
        }
        syBOD sybod = this.ADIKda;
        return j > sybod.f6rOkeW() ? sybod.f6rOkeW() : j;
    }
}
