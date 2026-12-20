.class public final Lwe0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Loe0;


# instance fields
.field public final AAWjF6fH:Lda0;

.field public final ADIKda:Lba0;

.field public final HFMOOd6dn:Z

.field public final UgSSdblux:Lah;

.field public final ezDzCv6:Lmn0;

.field public final f6rOkeW:Lfv;

.field public final l844Z:LvQk05GH;

.field public final pCMOplmOO:LGraphics_he0;

.field public final ul9uLJUM:Ljava/util/concurrent/Executor;

.field public final whjgU:Lr80;


# direct methods
.method public constructor <init>(Lfv;Ljava/util/concurrent/Executor;Lr80;Lmn0;LvQk05GH;Lah;LGraphics_he0;Lba0;Lda0;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lwe0;->f6rOkeW:Lfv;

    iput-object p2, p0, Lwe0;->ul9uLJUM:Ljava/util/concurrent/Executor;

    iput-object p3, p0, Lwe0;->whjgU:Lr80;

    iput-object p4, p0, Lwe0;->ezDzCv6:Lmn0;

    iput-object p5, p0, Lwe0;->l844Z:LvQk05GH;

    iput-object p6, p0, Lwe0;->UgSSdblux:Lah;

    sget-object p1, LPoseTrack_tc;->tTXWGp4:Lqc;

    sget-object p2, Lg5;->l844Z:Lg5;

    iget-object p2, p2, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {p2, p1}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    iput-boolean p1, p0, Lwe0;->HFMOOd6dn:Z

    iput-object p7, p0, Lwe0;->pCMOplmOO:LGraphics_he0;

    iput-object p8, p0, Lwe0;->ADIKda:Lba0;

    iput-object p9, p0, Lwe0;->AAWjF6fH:Lda0;

    return-void
.end method


# virtual methods
.method public final f6rOkeW(Lin0;Lzm0;)Z
    .locals 0

    iget-object p0, p2, Lzm0;->rj2oTU:Ldn0;

    if-eqz p0, :cond_0

    iget-object p0, p0, Ldn0;->f6rOkeW:Ljava/lang/String;

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method public final whjgU(Lin0;Lzm0;)Lh2YQEP;
    .locals 7

    new-instance v4, LUI_ap;

    const/16 v0, 0x10

    invoke-direct {v4, v0}, LUI_ap;-><init>(I)V

    sget-object v6, Lc81;->AAWjF6fH:Lc81;

    new-instance v0, LUI_xfa2X5Hye;

    const/4 v5, 0x4

    move-object v1, p0

    move-object v3, p1

    move-object v2, p2

    invoke-direct/range {v0 .. v5}, LUI_xfa2X5Hye;-><init>(Loe0;Lzm0;Lin0;LUI_ap;I)V

    iget-object p0, v1, Lwe0;->ul9uLJUM:Ljava/util/concurrent/Executor;

    invoke-static {v6, v0, p0}, LPoseTrack_fr1;->nxY6Wnl(Lh2YQEP;Lo71;Ljava/util/concurrent/Executor;)Lg71;

    move-result-object p1

    new-instance p2, LUI_Xmx261;

    const/16 v0, 0xa

    invoke-direct {p2, v0}, LUI_Xmx261;-><init>(I)V

    invoke-virtual {p1, p2, p0}, Lz61;->l844Z(Ljava/lang/Runnable;Ljava/util/concurrent/Executor;)V

    return-object p1
.end method
