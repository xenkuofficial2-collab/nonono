.class public final LUI_op;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lpr1;


# instance fields
.field public final ezDzCv6:Ltr1;

.field public final synthetic f6rOkeW:I

.field public final whjgU:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ltr1;I)V
    .locals 0

    iput p3, p0, LUI_op;->f6rOkeW:I

    iput-object p1, p0, LUI_op;->whjgU:Ljava/lang/Object;

    iput-object p2, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public f6rOkeW()LWorkMgr_UtE8I3HR0;
    .locals 3

    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Law;

    iget-object v0, v0, Law;->whjgU:Ltr1;

    check-cast v0, Lpu;

    invoke-virtual {v0}, Lpu;->f6rOkeW()Landroid/content/Context;

    move-result-object v0

    new-instance v1, Lrd0;

    invoke-direct {v1, v0}, Lrd0;-><init>(Landroid/content/Context;)V

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljq;

    new-instance v0, LWorkMgr_UtE8I3HR0;

    const/16 v2, 0x18

    invoke-direct {v0, v1, v2, p0}, LWorkMgr_UtE8I3HR0;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    return-object v0
.end method

.method public final ul9uLJUM()Ljava/lang/Object;
    .locals 9

    iget v0, p0, LUI_op;->f6rOkeW:I

    const/16 v1, 0x14

    const/4 v2, 0x1

    const/4 v3, 0x6

    const/4 v4, 0x0

    packed-switch v0, :pswitch_data_0

    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lz50;

    sget-object v1, Lkq;->f6rOkeW:Ljq;

    invoke-static {v1}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    iget-object v2, v0, Lz50;->whjgU:Lb10;

    invoke-virtual {v2}, Lb10;->f6rOkeW()Lmn0;

    move-result-object v2

    iget-object v0, v0, Lz50;->ezDzCv6:Ltr1;

    invoke-interface {v0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lqn0;

    new-instance v0, Lbi0;

    invoke-direct {v0, v1, v2, v4}, Lbi0;-><init>(Ljq;Lmn0;I)V

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, Lzh0;

    sget-object v2, LPoseTrack_tc;->bvnWFGXfW:Lqc;

    sget-object v3, Lg5;->l844Z:Lg5;

    iget-object v3, v3, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v3, v2}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    int-to-long v2, v2

    invoke-direct {v1, v0, v2, v3, p0}, Lzh0;-><init>(Lrk0;JLjava/util/concurrent/ScheduledExecutorService;)V

    return-object v1

    :pswitch_0
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lor1;

    invoke-virtual {v0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ltd0;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, LUI_op;

    iget-object v1, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v1, LUI_op;

    invoke-virtual {v1}, LUI_op;->f6rOkeW()LWorkMgr_UtE8I3HR0;

    move-result-object v1

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lnu;

    invoke-virtual {p0}, Lnu;->f6rOkeW()Lms1;

    move-result-object p0

    new-instance v2, Lud0;

    invoke-direct {v2, v1, v3, p0}, LDRR6J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    new-instance p0, Li90;

    invoke-direct {p0, v0, v2}, Li90;-><init>(Ltd0;Lud0;)V

    return-object p0

    :pswitch_1
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, LUI_op;

    invoke-virtual {v0}, LUI_op;->f6rOkeW()LWorkMgr_UtE8I3HR0;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lnu;

    invoke-virtual {p0}, Lnu;->f6rOkeW()Lms1;

    move-result-object p0

    new-instance v1, Lud0;

    invoke-direct {v1, v0, v3, p0}, LDRR6J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    return-object v1

    :pswitch_2
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lei6MKI;

    invoke-virtual {v0}, Lei6MKI;->ezDzCv6()Lvd0;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lnu;

    invoke-virtual {p0}, Lnu;->f6rOkeW()Lms1;

    move-result-object p0

    new-instance v1, Lsd0;

    invoke-direct {v1, v0, p0}, Lsd0;-><init>(Lvd0;Lms1;)V

    return-object v1

    :pswitch_3
    invoke-virtual {p0}, LUI_op;->f6rOkeW()LWorkMgr_UtE8I3HR0;

    move-result-object p0

    return-object p0

    :pswitch_4
    sget-object v0, Lkq;->f6rOkeW:Ljq;

    invoke-static {v0}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    iget-object v1, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v1, Law;

    invoke-virtual {v1}, Law;->f6rOkeW()Lwc0;

    move-result-object v1

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Ltw;

    invoke-static {p0}, Lor1;->whjgU(Ltr1;)Ljr1;

    move-result-object p0

    new-instance v2, LUI_SfPYoFu;

    const/16 v3, 0xc

    invoke-direct {v2, v3, v0, v1, p0}, LUI_SfPYoFu;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    :pswitch_5
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lsr1;

    iget-object v0, v0, Lnr1;->f6rOkeW:Ljava/util/Map;

    sget-object v1, Lkq;->f6rOkeW:Ljq;

    invoke-static {v1}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lg10;

    iget-object p0, p0, Lg10;->whjgU:Lur1;

    invoke-virtual {p0}, Lur1;->whjgU()Ljava/util/Set;

    move-result-object p0

    check-cast p0, Ljava/util/Set;

    new-instance v2, Lo20;

    invoke-direct {v2, p0}, LUI_wm1;-><init>(Ljava/util/Set;)V

    new-instance p0, Lzc0;

    invoke-direct {p0, v0, v1, v2}, Lzc0;-><init>(Ljava/util/Map;Ljq;Lo20;)V

    return-object p0

    :pswitch_6
    move v0, v4

    sget-object v4, Lkq;->whjgU:Ljq;

    invoke-static {v4}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    sget-object v5, Lkq;->f6rOkeW:Ljq;

    invoke-static {v5}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    iget-object v1, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v1, Lma0;

    iget-object v1, v1, Lma0;->whjgU:Lor1;

    invoke-virtual {v1}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/content/Context;

    new-instance v6, Lqc0;

    invoke-direct {v6, v1, v5, v0}, Lqc0;-><init>(Landroid/content/Context;Ljq;I)V

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Ltw;

    invoke-static {p0}, Lor1;->whjgU(Ltr1;)Ljr1;

    move-result-object v7

    new-instance v3, LGraphics_hp;

    const/16 v8, 0x10

    invoke-direct/range {v3 .. v8}, LGraphics_hp;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    return-object v3

    :pswitch_7
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lqr1;

    iget-object v0, v0, Lqr1;->f6rOkeW:Ljava/lang/Object;

    check-cast v0, Liv;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lta0;

    iget-object p0, p0, Lta0;->whjgU:Lqr1;

    iget-object p0, p0, Lqr1;->f6rOkeW:Ljava/lang/Object;

    check-cast p0, Lmh;

    new-instance v1, LUI_kt;

    const/4 v2, 0x5

    invoke-direct {v1, v2, p0}, LUI_kt;-><init>(ILjava/lang/Object;)V

    new-instance p0, LPoseTrack_ua0;

    invoke-direct {p0, v0, v1}, LPoseTrack_ua0;-><init>(Liv;LUI_kt;)V

    return-object p0

    :pswitch_8
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lor1;

    invoke-virtual {v0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lja;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lrr1;

    invoke-virtual {p0}, Lrr1;->whjgU()Ljava/util/Map;

    move-result-object p0

    new-instance v1, Li90;

    invoke-direct {v1, v0, p0}, Li90;-><init>(Lja;Ljava/util/Map;)V

    return-object v1

    :pswitch_9
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, LYKige;

    iget-object v0, v0, LYKige;->whjgU:Lpu;

    invoke-virtual {v0}, Lpu;->f6rOkeW()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, LUI_un0;->j8bBm6Bc(Landroid/content/Context;)LUI_un0;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lor1;

    invoke-virtual {p0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, La90;

    new-instance v1, LAds_b90;

    invoke-direct {v1, v0, p0}, LAds_b90;-><init>(LUI_un0;La90;)V

    return-object v1

    :pswitch_a
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lor1;

    invoke-virtual {v0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lv10;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lfz;

    invoke-virtual {p0}, Lfz;->f6rOkeW()Lzm0;

    move-result-object p0

    new-instance v1, Lg80;

    invoke-direct {v1, v0, p0}, Lg80;-><init>(Lv10;Lzm0;)V

    return-object v1

    :pswitch_b
    move v0, v4

    iget-object v1, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v1, Lkj0;

    invoke-virtual {v1}, Lkj0;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LUI_o50;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lv5;

    invoke-virtual {p0}, Lv5;->f6rOkeW()LUI_u50;

    move-result-object v2

    new-instance p0, LUI_p70;

    const-string v3, "com.google.android.gms.ads.internal.instream.client.IInstreamAd"

    invoke-direct {p0, v3}, Ln8;-><init>(Ljava/lang/String;)V

    monitor-enter v2

    :try_start_0
    iget-object v3, v2, LUI_u50;->wZgCypW:Landroid/view/View;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v2

    iput-object v3, p0, LUI_p70;->ADIKda:Landroid/view/View;

    invoke-virtual {v2}, LUI_u50;->qLct9R1Ik()Lx90;

    move-result-object v3

    iput-object v3, p0, LUI_p70;->AAWjF6fH:Lx90;

    iput-object v1, p0, LUI_p70;->QVd7WzeM:LUI_o50;

    iput-boolean v0, p0, LUI_p70;->ETXmI:Z

    iput-boolean v0, p0, LUI_p70;->yzolvGg:Z

    invoke-virtual {v2}, LUI_u50;->pCMOplmOO()LUI_zs;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-virtual {v2}, LUI_u50;->pCMOplmOO()LUI_zs;

    move-result-object v0

    invoke-interface {v0, p0}, LUI_zs;->vMWSEP5G(LUI_p70;)V

    :cond_0
    return-object p0

    :catchall_0
    move-exception v0

    move-object p0, v0

    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0

    :pswitch_c
    sget-object v5, Lkq;->f6rOkeW:Ljq;

    invoke-static {v5}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lr50;

    invoke-virtual {v0}, Lr50;->f6rOkeW()LGraphics_g70;

    move-result-object v6

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lor1;

    invoke-virtual {p0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    move-object v7, p0

    check-cast v7, Lba0;

    new-instance v3, LNet_M1A8Hm7;

    const/16 v4, 0xa

    const/4 v8, 0x0

    invoke-direct/range {v3 .. v8}, LNet_M1A8Hm7;-><init>(ILjava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Z)V

    return-object v3

    :pswitch_d
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lk50;

    iget-object v0, v0, Lk50;->whjgU:Lv5;

    invoke-virtual {v0}, Lv5;->f6rOkeW()LUI_u50;

    move-result-object v0

    new-instance v1, Lf80;

    invoke-direct {v1, v0}, Lf80;-><init>(LUI_u50;)V

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/concurrent/Executor;

    new-instance v0, Ly30;

    invoke-direct {v0, v1, p0}, Ly30;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-object v0

    :pswitch_e
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lfz;

    invoke-virtual {v0}, Lfz;->f6rOkeW()Lzm0;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lh50;

    iget-object p0, p0, Lh50;->whjgU:LPoseTrack_BwRocq;

    iget-object p0, p0, LPoseTrack_BwRocq;->ADIKda:Ljava/lang/Object;

    check-cast p0, Lorg/json/JSONObject;

    invoke-static {p0}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    new-instance v1, Lv50;

    invoke-direct {v1, v0, p0}, Lv50;-><init>(Lzm0;Lorg/json/JSONObject;)V

    return-object v1

    :pswitch_f
    iget-object v0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {v0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/concurrent/Executor;

    iget-object p0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast p0, LWorkMgr_UtE8I3HR0;

    new-instance v1, Ly30;

    new-instance v3, Lay;

    iget-object p0, p0, LWorkMgr_UtE8I3HR0;->QVd7WzeM:Ljava/lang/Object;

    check-cast p0, LUI_zs;

    invoke-direct {v3, v2, p0}, Lay;-><init>(ILjava/lang/Object;)V

    invoke-direct {v1, v3, v0}, Ly30;-><init>(Ljava/lang/Object;Ljava/util/concurrent/Executor;)V

    return-object v1

    :pswitch_10
    iget-object v0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast v0, Lor1;

    invoke-virtual {v0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lo00;

    iget-object p0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast p0, LWorkMgr_UtE8I3HR0;

    invoke-virtual {p0, v0}, LWorkMgr_UtE8I3HR0;->kYyJL6z(Lo00;)Ljava/util/Set;

    move-result-object p0

    invoke-static {p0}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    check-cast p0, Ljava/util/Set;

    return-object p0

    :pswitch_11
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Ltr1;

    invoke-interface {v0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lx80;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lfz;

    iget-object p0, p0, Lfz;->whjgU:LNet_M1A8Hm7;

    invoke-virtual {p0}, LNet_M1A8Hm7;->O6GpiiET()Lbn0;

    move-result-object p0

    new-instance v1, Lk40;

    invoke-direct {v1, v0, p0}, Lk40;-><init>(Lx80;Lbn0;)V

    return-object v1

    :pswitch_12
    iget-object v0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast v0, Lur1;

    invoke-virtual {v0}, Lur1;->whjgU()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    iget-object p0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast p0, Ll30;

    iget-object v1, p0, Ll30;->K9OlLG:Ljava/lang/Object;

    check-cast v1, Li10;

    if-nez v1, :cond_1

    new-instance v1, Li10;

    invoke-direct {v1, v0}, LUI_wm1;-><init>(Ljava/util/Set;)V

    iput-object v1, p0, Ll30;->K9OlLG:Ljava/lang/Object;

    :cond_1
    iget-object p0, p0, Ll30;->K9OlLG:Ljava/lang/Object;

    check-cast p0, Li10;

    invoke-static {p0}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    return-object p0

    :pswitch_13
    iget-object v0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast v0, Lpu;

    invoke-virtual {v0}, Lpu;->f6rOkeW()Landroid/content/Context;

    iget-object p0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast p0, Ly00;

    iget-object p0, p0, Ly00;->f6rOkeW:Landroid/content/Context;

    invoke-static {p0}, LGraphics_ucfY3hUbt;->lfEweIeJ(Ljava/lang/Object;)V

    return-object p0

    :pswitch_14
    iget-object v0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast v0, Lor1;

    invoke-virtual {v0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    iget-object p0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast p0, Ly00;

    iget-object p0, p0, Ly00;->UgSSdblux:Lte0;

    if-eqz p0, :cond_2

    goto :goto_0

    :cond_2
    new-instance p0, Lte0;

    invoke-direct {p0, v0}, Lte0;-><init>(Ljava/lang/String;)V

    :goto_0
    return-object p0

    :pswitch_15
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, LUI_dy;

    iget-object v0, v0, LUI_dy;->whjgU:LUI_ktUO5n5xH;

    iget-object v0, v0, LUI_ktUO5n5xH;->yzolvGg:Ljava/lang/Object;

    check-cast v0, LUI_zs;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/concurrent/Executor;

    new-instance v1, Loy;

    invoke-direct {v1, v0, p0}, Loy;-><init>(LUI_zs;Ljava/util/concurrent/Executor;)V

    return-object v1

    :pswitch_16
    sget-object v0, LPoseTrack_tc;->HIkfds:Lqc;

    sget-object v1, Lg5;->l844Z:Lg5;

    iget-object v1, v1, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v1, v0}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iget-object v1, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v1, LUI_zx;

    invoke-virtual {v1}, LUI_zx;->ezDzCv6()Lyf0;

    move-result-object v1

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lh3;

    invoke-virtual {p0}, Lh3;->whjgU()Log0;

    move-result-object p0

    if-ne v2, v0, :cond_3

    goto :goto_1

    :cond_3
    move-object v1, p0

    :goto_1
    return-object v1

    :pswitch_17
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lfp;

    invoke-virtual {v0}, Lfp;->UgSSdblux()Lxh0;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, Lzh0;

    sget-object v2, LPoseTrack_tc;->wiWiPZB:Lqc;

    sget-object v3, Lg5;->l844Z:Lg5;

    iget-object v3, v3, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v3, v2}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    int-to-long v2, v2

    invoke-direct {v1, v0, v2, v3, p0}, Lzh0;-><init>(Lrk0;JLjava/util/concurrent/ScheduledExecutorService;)V

    return-object v1

    :pswitch_18
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lm80;

    iget-object v0, v0, Lm80;->whjgU:Lb10;

    invoke-virtual {v0}, Lb10;->f6rOkeW()Lmn0;

    move-result-object v0

    new-instance v1, Luh0;

    const/4 v2, 0x2

    invoke-direct {v1, v2, v0}, Luh0;-><init>(ILjava/lang/Object;)V

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v0, Lzh0;

    sget-object v2, LPoseTrack_tc;->u4ojcAg:Lqc;

    sget-object v3, Lg5;->l844Z:Lg5;

    iget-object v3, v3, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v3, v2}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    int-to-long v2, v2

    invoke-direct {v0, v1, v2, v3, p0}, Lzh0;-><init>(Lrk0;JLjava/util/concurrent/ScheduledExecutorService;)V

    return-object v0

    :pswitch_19
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lfp;

    invoke-virtual {v0}, Lfp;->ezDzCv6()Lxh0;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    invoke-interface {p0}, Ltr1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/concurrent/ScheduledExecutorService;

    new-instance v1, Lzh0;

    sget-object v2, LPoseTrack_tc;->rhEsU5:Lqc;

    sget-object v3, Lg5;->l844Z:Lg5;

    iget-object v3, v3, Lg5;->ezDzCv6:LAds_sc;

    invoke-virtual {v3, v2}, LAds_sc;->f6rOkeW(Lqc;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    int-to-long v2, v2

    invoke-direct {v1, v0, v2, v3, p0}, Lzh0;-><init>(Lrk0;JLjava/util/concurrent/ScheduledExecutorService;)V

    return-object v1

    :pswitch_1a
    iget-object v0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast v0, Lur1;

    invoke-virtual {v0}, Lur1;->whjgU()Ljava/util/Set;

    move-result-object v0

    check-cast v0, Ljava/util/Set;

    iget-object p0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast p0, LUI_ktUO5n5xH;

    invoke-virtual {p0, v0}, LUI_ktUO5n5xH;->wZgCypW(Ljava/util/Set;)Lx10;

    move-result-object p0

    return-object p0

    :pswitch_1b
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lrr1;

    invoke-virtual {v0}, Lrr1;->whjgU()Ljava/util/Map;

    move-result-object v0

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lrr1;

    invoke-virtual {p0}, Lrr1;->whjgU()Ljava/util/Map;

    move-result-object p0

    new-instance v2, Lv01;

    invoke-direct {v2, v0, v1, p0}, Lv01;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    return-object v2

    :pswitch_1c
    iget-object v0, p0, LUI_op;->whjgU:Ljava/lang/Object;

    check-cast v0, Lqr1;

    iget-object v0, v0, Lqr1;->f6rOkeW:Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iget-object p0, p0, LUI_op;->ezDzCv6:Ltr1;

    check-cast p0, Lgp;

    iget-object v2, p0, Lgp;->ezDzCv6:Lqr1;

    iget-object v2, v2, Lqr1;->f6rOkeW:Ljava/lang/Object;

    check-cast v2, LW5H5um5N;

    iget-object p0, p0, Lgp;->whjgU:Lor1;

    invoke-virtual {p0}, Lor1;->ul9uLJUM()Ljava/lang/Object;

    move-result-object p0

    new-instance v3, LWorkMgr_kKz4q;

    check-cast p0, Lep;

    invoke-direct {v3, v2, v1, p0}, LWorkMgr_kKz4q;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    new-instance p0, Lnp;

    invoke-direct {p0, v0, v3}, Lnp;-><init>(Landroid/content/Context;LWorkMgr_kKz4q;)V

    return-object p0

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1c
        :pswitch_1b
        :pswitch_1a
        :pswitch_19
        :pswitch_18
        :pswitch_17
        :pswitch_16
        :pswitch_15
        :pswitch_14
        :pswitch_13
        :pswitch_12
        :pswitch_11
        :pswitch_10
        :pswitch_f
        :pswitch_e
        :pswitch_d
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
