.class public final LyQaKd;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LprLbgvk;


# instance fields
.field public final ezDzCv6:LWorkMgr_w0;

.field public final f6rOkeW:LLZbDahwo4;

.field public final whjgU:LEffectDef_lr;


# direct methods
.method public constructor <init>(LLZbDahwo4;LuKTTbYy;LWorkMgr_w0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LyQaKd;->f6rOkeW:LLZbDahwo4;

    iput-object p2, p0, LyQaKd;->whjgU:LEffectDef_lr;

    iput-object p3, p0, LyQaKd;->ezDzCv6:LWorkMgr_w0;

    return-void
.end method


# virtual methods
.method public final equals(Ljava/lang/Object;)Z
    .locals 1

    if-ne p0, p1, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    instance-of v0, p1, LyQaKd;

    if-nez v0, :cond_1

    const/4 p0, 0x0

    return p0

    :cond_1
    check-cast p1, LyQaKd;

    iget-object p1, p1, LyQaKd;->whjgU:LEffectDef_lr;

    iget-object p0, p0, LyQaKd;->whjgU:LEffectDef_lr;

    invoke-static {p0, p1}, LEffectDef_kpF3wsvz;->efpUr(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p0

    return p0
.end method

.method public final ezDzCv6(I)Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, LyQaKd;->ezDzCv6:LWorkMgr_w0;

    invoke-virtual {v0, p1}, LWorkMgr_w0;->qLct9R1Ik(I)Ljava/lang/Object;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object p0, p0, LyQaKd;->whjgU:LEffectDef_lr;

    invoke-virtual {p0, p1}, LEffectDef_lr;->efpUr(I)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    return-object v0
.end method

.method public final f6rOkeW()I
    .locals 0

    iget-object p0, p0, LyQaKd;->whjgU:LEffectDef_lr;

    invoke-virtual {p0}, LEffectDef_lr;->nccOKIk2y()LWorkMgr_w0;

    move-result-object p0

    iget p0, p0, LWorkMgr_w0;->AAWjF6fH:I

    return p0
.end method

.method public final hashCode()I
    .locals 0

    iget-object p0, p0, LyQaKd;->whjgU:LEffectDef_lr;

    invoke-virtual {p0}, Ljava/lang/Object;->hashCode()I

    move-result p0

    return p0
.end method

.method public final l844Z(Ljava/lang/Object;)I
    .locals 0

    iget-object p0, p0, LyQaKd;->ezDzCv6:LWorkMgr_w0;

    invoke-virtual {p0, p1}, LWorkMgr_w0;->VqSO4Lt(Ljava/lang/Object;)I

    move-result p0

    return p0
.end method

.method public final whjgU(ILjava/lang/Object;LPoseTrack_A9wpCYS;I)V
    .locals 8

    const v0, -0x479b9c4d

    invoke-virtual {p3, v0}, LPoseTrack_A9wpCYS;->tGbU5au(I)LPoseTrack_A9wpCYS;

    invoke-virtual {p3, p1}, LPoseTrack_A9wpCYS;->l844Z(I)Z

    move-result v0

    const/4 v3, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    move v0, v3

    :goto_0
    or-int/2addr v0, p4

    invoke-virtual {p3, p2}, LPoseTrack_A9wpCYS;->ADIKda(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_1

    const/16 v5, 0x20

    goto :goto_1

    :cond_1
    const/16 v5, 0x10

    :goto_1
    or-int/2addr v0, v5

    invoke-virtual {p3, p0}, LPoseTrack_A9wpCYS;->HFMOOd6dn(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0x100

    goto :goto_2

    :cond_2
    const/16 v5, 0x80

    :goto_2
    or-int/2addr v0, v5

    and-int/lit16 v5, v0, 0x93

    const/16 v7, 0x92

    if-eq v5, v7, :cond_3

    const/4 v5, 0x1

    goto :goto_3

    :cond_3
    const/4 v5, 0x0

    :goto_3
    and-int/lit8 v7, v0, 0x1

    invoke-virtual {p3, v7, v5}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result v5

    if-eqz v5, :cond_4

    iget-object v5, p0, LyQaKd;->f6rOkeW:LLZbDahwo4;

    iget-object v5, v5, LFIA8Zj;->efpUr:LYUeN5ejVD;

    new-instance v7, LH8qCgv9Ub;

    invoke-direct {v7, p0, p1, v3}, LH8qCgv9Ub;-><init>(LprLbgvk;II)V

    const v3, 0x441527a7

    invoke-static {v3, v7, p3}, LEffectDef_ahYTF0COw;->ABtCvv(ILEevsR;LPoseTrack_A9wpCYS;)LPoseTrack_I5TUgJER;

    move-result-object v3

    shr-int/lit8 v7, v0, 0x3

    and-int/lit8 v7, v7, 0xe

    or-int/lit16 v7, v7, 0xc00

    shl-int/lit8 v0, v0, 0x3

    and-int/lit8 v0, v0, 0x70

    or-int/2addr v7, v0

    move-object v2, p2

    move-object v6, p3

    move-object v4, v5

    move-object v5, v3

    move v3, p1

    invoke-static/range {v2 .. v7}, LEffectDef_ts0;->ETXmI(Ljava/lang/Object;ILYUeN5ejVD;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    goto :goto_4

    :cond_4
    invoke-virtual {p3}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_4
    invoke-virtual {p3}, LPoseTrack_A9wpCYS;->v1apS()Ld1j8kzvbl;

    move-result-object v6

    if-eqz v6, :cond_5

    new-instance v0, LPoseTrack_VmFU5i;

    const/16 v5, 0xd

    move-object v1, p0

    move v2, p1

    move-object v3, p2

    move v4, p4

    invoke-direct/range {v0 .. v5}, LPoseTrack_VmFU5i;-><init>(LprLbgvk;ILjava/lang/Object;II)V

    iput-object v0, v6, Ld1j8kzvbl;->ul9uLJUM:LHZG6iE9;

    :cond_5
    return-void
.end method
