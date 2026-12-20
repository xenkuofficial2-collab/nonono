.class public final LNJIyadCz;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LprLbgvk;


# instance fields
.field public final ezDzCv6:LWorkMgr_w0;

.field public final f6rOkeW:LPoseTrack_SJR6O0;

.field public final whjgU:LP5zpAoD;


# direct methods
.method public constructor <init>(LPoseTrack_SJR6O0;LP5zpAoD;LWorkMgr_w0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LNJIyadCz;->f6rOkeW:LPoseTrack_SJR6O0;

    iput-object p2, p0, LNJIyadCz;->whjgU:LP5zpAoD;

    iput-object p3, p0, LNJIyadCz;->ezDzCv6:LWorkMgr_w0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    instance-of v0, p1, LNJIyadCz;

    if-nez v0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    check-cast p1, LNJIyadCz;

    iget-object p1, p1, LNJIyadCz;->whjgU:LP5zpAoD;

    iget-object p0, p0, LNJIyadCz;->whjgU:LP5zpAoD;

    invoke-static {p0, p1}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final ezDzCv6(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LNJIyadCz;->ezDzCv6:LWorkMgr_w0;

    invoke-virtual {v0, p1}, LWorkMgr_w0;->qLct9R1Ik(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object p0, p0, LNJIyadCz;->whjgU:LP5zpAoD;

    invoke-virtual {p0, p1}, LEffectDef_lr;->efpUr(I)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0
.end method

.method public final f6rOkeW()I
    .locals 0

    iget-object p0, p0, LNJIyadCz;->whjgU:LP5zpAoD;

    invoke-virtual {p0}, LP5zpAoD;->nccOKIk2y()LWorkMgr_w0;

    move-result-object p0

    iget p0, p0, LWorkMgr_w0;->AAWjF6fH:I

    return p0
.end method

.method public final hashCode()I
    .locals 0

    iget-object p0, p0, LNJIyadCz;->whjgU:LP5zpAoD;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    return p0
.end method

.method public final l844Z(Ljava/lang/Object;)I
    .locals 0

    iget-object p0, p0, LNJIyadCz;->ezDzCv6:LWorkMgr_w0;

    invoke-virtual {p0, p1}, LWorkMgr_w0;->VqSO4Lt(Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public final ul9uLJUM(I)Ljava/lang/Object;
    .locals 0

    iget-object p0, p0, LNJIyadCz;->whjgU:LP5zpAoD;

    invoke-virtual {p0, p1}, LEffectDef_lr;->LjzdkTaiR(I)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method

.method public final whjgU(ILjava/lang/Object;LPoseTrack_A9wpCYS;I)V
    .locals 10

    const v0, 0x5905c824

    invoke-virtual {p3, v0}, LPoseTrack_A9wpCYS;->tGbU5au(I)LPoseTrack_A9wpCYS;

    invoke-virtual {p3, p1}, LPoseTrack_A9wpCYS;->l844Z(I)Z

    move-result v0

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    or-int/2addr v0, p4

    invoke-virtual {p3, p2}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    const/16 v1, 0x20

    goto :goto_1

    :cond_1
    const/16 v1, 0x10

    :goto_1
    or-int/2addr v0, v1

    invoke-virtual {p3, p0}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/16 v1, 0x100

    goto :goto_2

    :cond_2
    const/16 v1, 0x80

    :goto_2
    or-int/2addr v0, v1

    and-int/lit16 v1, v0, 0x93

    const/16 v2, 0x92

    const/4 v3, 0x0

    if-eq v1, v2, :cond_3

    const/4 v1, 0x1

    goto :goto_3

    :cond_3
    move v1, v3

    :goto_3
    and-int/lit8 v2, v0, 0x1

    invoke-virtual {p3, v2, v1}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p0, LNJIyadCz;->f6rOkeW:LPoseTrack_SJR6O0;

    iget-object v6, v1, LPoseTrack_SJR6O0;->VqSO4Lt:LYUeN5ejVD;

    new-instance v1, LH8qCgv9Ub;

    invoke-direct {v1, p0, p1, v3}, LH8qCgv9Ub;-><init>(LprLbgvk;II)V

    const v2, 0x2b48c518

    invoke-static {v2, v1, p3}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v7

    shr-int/lit8 v1, v0, 0x3

    and-int/lit8 v1, v1, 0xe

    or-int/lit16 v1, v1, 0xc00

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int v9, v1, v0

    move v5, p1

    move-object v4, p2

    move-object v8, p3

    invoke-static/range {v4 .. v9}, LEffectDef_ts0;->ETXmI(Ljava/lang/Object;ILYUeN5ejVD;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    move-object v3, v4

    move v2, v5

    goto :goto_4

    :cond_4
    move v2, p1

    move-object v3, p2

    move-object v8, p3

    invoke-virtual {v8}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_4
    invoke-virtual {v8}, LPoseTrack_A9wpCYS;->v1apS()Ld1j8kzvbl;

    move-result-object p1

    if-eqz p1, :cond_5

    new-instance v0, LPoseTrack_VmFU5i;

    const/16 v5, 0xa

    move-object v1, p0

    move v4, p4

    invoke-direct/range {v0 .. v5}, LPoseTrack_VmFU5i;-><init>(LprLbgvk;ILjava/lang/Object;II)V

    iput-object v0, p1, Ld1j8kzvbl;->ul9uLJUM:LHZG6iE9;

    :cond_5
    return-void
.end method
