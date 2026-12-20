.class public final LAds_q9;
.super Ljava/lang/Object;
.source "SourceFile"


# instance fields
.field public final f6rOkeW:Lt9;

.field public final whjgU:Lr9;


# direct methods
.method public constructor <init>(Lt9;Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lr9;

    const-string v1, "com.google.android.gms.ads.internal.appopen.client.IAppOpenFullScreenContentCallback"

    invoke-direct {v0, v1}, Ln8;-><init>(Ljava/lang/String;)V

    iput-object v0, p0, LAds_q9;->whjgU:Lr9;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object p1, p0, LAds_q9;->f6rOkeW:Lt9;

    new-instance p0, Ljava/util/concurrent/atomic/AtomicReference;

    invoke-direct {p0, p2}, Ljava/util/concurrent/atomic/AtomicReference;-><init>(Ljava/lang/Object;)V

    return-void
.end method

.method public static f6rOkeW(Landroid/content/Context;Ljava/lang/String;LEOjDpU;Lub0;)V
    .locals 7

    const-string v0, "Context cannot be null."

    invoke-static {p0, v0}, LGLRender_Nah0nt;->rGxYDgGQl(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "adUnitId cannot be null."

    invoke-static {p1, v0}, LGLRender_Nah0nt;->rGxYDgGQl(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "#008 Must be called on the main UI thread."

    invoke-static {v0}, LGLRender_Nah0nt;->wZgCypW(Ljava/lang/String;)V

    invoke-static {p0}, LPoseTrack_tc;->f6rOkeW(Landroid/content/Context;)V

    sget-object v0, Lyd;->ul9uLJUM:LWorkMgr_w0;

    invoke-virtual {v0}, LWorkMgr_w0;->udFZ2CUi()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, LPoseTrack_tc;->BIjaL:Lqc;

    sget-object v1, Lg5;->l844Z:Lg5;

    iget-object v1, v1, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v1, v0}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Lo4;->whjgU:Ljava/util/concurrent/ExecutorService;

    new-instance v1, LUI_Ym8an;

    const/4 v6, 0x3

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    invoke-direct/range {v1 .. v6}, LUI_Ym8an;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    :cond_0
    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    new-instance p0, LGraphics_vIPEtc6;

    iget-object p1, v4, LEOjDpU;->f6rOkeW:Lnc0;

    invoke-direct {p0, v2, v3, p1, v5}, LGraphics_vIPEtc6;-><init>(Landroid/content/Context;Ljava/lang/String;Lnc0;Lub0;)V

    invoke-virtual {p0}, LGraphics_vIPEtc6;->kYyJL6z()V

    return-void
.end method
