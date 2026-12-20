package defpackage;

import com.google.protobuf.V1u4irID;
import java.Ads_io.IOException;

/* loaded from: classes2.dex */
public abstract class G07r1S extends Pya3MTG {
    private final V1u4irID defaultInstance;
    protected V1u4irID instance;

    public G07r1S(V1u4irID v1u4irID) {
        this.defaultInstance = v1u4irID;
        if (v1u4irID.isMutable()) {
            Analytics_hLre3N.wZgCypW("Default instance must be immutable.");
            throw null;
        }
        this.instance = v1u4irID.newMutableInstance();
    }

    @Override // defpackage.iCCvwEy
    public final V1u4irID build() {
        V1u4irID buildPartial = buildPartial();
        if (buildPartial.isInitialized()) {
            return buildPartial;
        }
        throw Pya3MTG.newUninitializedMessageException(buildPartial);
    }

    @Override // defpackage.iCCvwEy
    public V1u4irID buildPartial() {
        boolean isMutable = this.instance.isMutable();
        V1u4irID v1u4irID = this.instance;
        if (!isMutable) {
            return v1u4irID;
        }
        v1u4irID.makeImmutable();
        return this.instance;
    }

    public final G07r1S clear() {
        if (this.defaultInstance.isMutable()) {
            Analytics_hLre3N.wZgCypW("Default instance must be immutable.");
            return null;
        }
        this.instance = this.defaultInstance.newMutableInstance();
        return this;
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public G07r1S mo1clone() {
        G07r1S newBuilderForType = getDefaultInstanceForType().newBuilderForType();
        newBuilderForType.instance = buildPartial();
        return newBuilderForType;
    }

    public final void copyOnWrite() {
        if (this.instance.isMutable()) {
            return;
        }
        copyOnWriteInternal();
    }

    public void copyOnWriteInternal() {
        V1u4irID newMutableInstance = this.defaultInstance.newMutableInstance();
        V1u4irID v1u4irID = this.instance;
        KKRRdgraZ kKRRdgraZ = KKRRdgraZ.ezDzCv6;
        kKRRdgraZ.getClass();
        kKRRdgraZ.f6rOkeW(newMutableInstance.getClass()).f6rOkeW(newMutableInstance, v1u4irID);
        this.instance = newMutableInstance;
    }

    @Override // defpackage.ocRHAsFW
    public final boolean isInitialized() {
        return V1u4irID.isInitialized(this.instance, false);
    }

    @Override // defpackage.iCCvwEy
    public G07r1S mergeFrom(KZyfnzK kZyfnzK, MKhzAcm mKhzAcm) {
        copyOnWrite();
        try {
            KKRRdgraZ kKRRdgraZ = KKRRdgraZ.ezDzCv6;
            V1u4irID v1u4irID = this.instance;
            kKRRdgraZ.getClass();
            W9I6SzU f6rOkeW = kKRRdgraZ.f6rOkeW(v1u4irID.getClass());
            V1u4irID v1u4irID2 = this.instance;
            ZsGXTw2sM zsGXTw2sM = kZyfnzK.whjgU;
            if (zsGXTw2sM == null) {
                zsGXTw2sM = new ZsGXTw2sM(kZyfnzK);
            }
            f6rOkeW.pCMOplmOO(v1u4irID2, zsGXTw2sM, mKhzAcm);
            return this;
        } catch (RuntimeException e) {
            if (e.getCause() instanceof IOException) {
                throw ((IOException) e.getCause());
            }
            throw e;
        }
    }

    @Override // defpackage.ocRHAsFW
    public V1u4irID getDefaultInstanceForType() {
        return this.defaultInstance;
    }

    @Override // defpackage.Pya3MTG
    public G07r1S internalMergeFrom(V1u4irID v1u4irID) {
        return mergeFrom(v1u4irID);
    }

    @Override // defpackage.Pya3MTG
    public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(byte[] bArr, int i, int i2) {
        return mergeFrom(bArr, 0, i2);
    }

    @Override // defpackage.Pya3MTG
    public /* bridge */ /* synthetic */ Pya3MTG mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
        return mergeFrom(bArr, 0, i2, mKhzAcm);
    }

    public G07r1S mergeFrom(V1u4irID v1u4irID) {
        if (getDefaultInstanceForType().equals(v1u4irID)) {
            return this;
        }
        copyOnWrite();
        V1u4irID v1u4irID2 = this.instance;
        KKRRdgraZ kKRRdgraZ = KKRRdgraZ.ezDzCv6;
        kKRRdgraZ.getClass();
        kKRRdgraZ.f6rOkeW(v1u4irID2.getClass()).f6rOkeW(v1u4irID2, v1u4irID);
        return this;
    }

    @Override // defpackage.Pya3MTG
    public G07r1S mergeFrom(byte[] bArr, int i, int i2, MKhzAcm mKhzAcm) {
        copyOnWrite();
        try {
            KKRRdgraZ kKRRdgraZ = KKRRdgraZ.ezDzCv6;
            V1u4irID v1u4irID = this.instance;
            kKRRdgraZ.getClass();
            kKRRdgraZ.f6rOkeW(v1u4irID.getClass()).ADIKda(this.instance, bArr, i, i + i2, new HRz2F9a(mKhzAcm));
            return this;
        } catch (Fjel5 e) {
            throw e;
        } catch (IOException e2) {
            MLInfer_w0AmcI.yzolvGg("Reading from byte array should not throw IOException.", e2);
            return null;
        } catch (IndexOutOfBoundsException unused) {
            throw Fjel5.HFMOOd6dn();
        }
    }

    @Override // defpackage.Pya3MTG
    public G07r1S mergeFrom(byte[] bArr, int i, int i2) {
        return mergeFrom(bArr, i, i2, MKhzAcm.ezDzCv6());
    }
}
