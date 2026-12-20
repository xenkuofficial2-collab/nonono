.class public final synthetic LPoseTrack_VmFU5i;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:I

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:Ljava/lang/Object;

.field public final synthetic QVd7WzeM:Ljava/lang/Object;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/Object;Ljava/lang/Object;II)V
    .locals 0

    .line 17
    iput p4, p0, LPoseTrack_VmFU5i;->ADIKda:I

    iput-object p1, p0, LPoseTrack_VmFU5i;->QVd7WzeM:Ljava/lang/Object;

    iput-object p2, p0, LPoseTrack_VmFU5i;->ETXmI:Ljava/lang/Object;

    iput p3, p0, LPoseTrack_VmFU5i;->AAWjF6fH:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/LinkedHashMap;ILigZqu;)V
    .locals 1

    .line 18
    const/16 v0, 0xc

    iput v0, p0, LPoseTrack_VmFU5i;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPoseTrack_VmFU5i;->QVd7WzeM:Ljava/lang/Object;

    iput p2, p0, LPoseTrack_VmFU5i;->AAWjF6fH:I

    iput-object p3, p0, LPoseTrack_VmFU5i;->ETXmI:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/List;ILxxxBs8;I)V
    .locals 0

    .line 19
    const/16 p4, 0x9

    iput p4, p0, LPoseTrack_VmFU5i;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPoseTrack_VmFU5i;->ETXmI:Ljava/lang/Object;

    iput p2, p0, LPoseTrack_VmFU5i;->AAWjF6fH:I

    iput-object p3, p0, LPoseTrack_VmFU5i;->QVd7WzeM:Ljava/lang/Object;

    return-void
.end method

.method public synthetic constructor <init>(LprLbgvk;ILjava/lang/Object;II)V
    .locals 0

    .line 16
    iput p5, p0, LPoseTrack_VmFU5i;->ADIKda:I

    iput-object p1, p0, LPoseTrack_VmFU5i;->QVd7WzeM:Ljava/lang/Object;

    iput p2, p0, LPoseTrack_VmFU5i;->AAWjF6fH:I

    iput-object p3, p0, LPoseTrack_VmFU5i;->ETXmI:Ljava/lang/Object;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(LxwLV3Abo9;LxxxBs8;I)V
    .locals 1

    const/16 v0, 0x13

    iput v0, p0, LPoseTrack_VmFU5i;->ADIKda:I

    sget-object v0, LT42nOQF;->f6rOkeW:LPoseTrack_I5TUgJER;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LPoseTrack_VmFU5i;->QVd7WzeM:Ljava/lang/Object;

    iput-object p2, p0, LPoseTrack_VmFU5i;->ETXmI:Ljava/lang/Object;

    iput p3, p0, LPoseTrack_VmFU5i;->AAWjF6fH:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    iget v0, p0, LPoseTrack_VmFU5i;->ADIKda:I

    const/4 v1, 0x1

    sget-object v2, LRHta768t;->f6rOkeW:LRHta768t;

    iget v3, p0, LPoseTrack_VmFU5i;->AAWjF6fH:I

    iget-object v4, p0, LPoseTrack_VmFU5i;->ETXmI:Ljava/lang/Object;

    iget-object p0, p0, LPoseTrack_VmFU5i;->QVd7WzeM:Ljava/lang/Object;

    packed-switch v0, :pswitch_data_0

    check-cast p0, LDiUbf;

    check-cast v4, LxxxBs8;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_p54LN8d;->wZgCypW(LDiUbf;LxxxBs8;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_0
    check-cast p0, LmakpzB;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-virtual {p0, v4, p1, p2}, LmakpzB;->f6rOkeW(Ljava/lang/Object;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_1
    check-cast p0, LyJVlCeuoc;

    check-cast v4, LPKZt48;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_b7ZaW2Sr;->ezDzCv6(LyJVlCeuoc;LPKZt48;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_2
    check-cast p0, LdwPVNkpZ3;

    check-cast v4, LdLG4I;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_rLzOoo;->QVd7WzeM(LdwPVNkpZ3;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_3
    check-cast p0, Lk9aSAXlAz;

    check-cast v4, LPoseTrack_I5TUgJER;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LPoseTrack_SOH0xex;->f6rOkeW(Lk9aSAXlAz;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_4
    check-cast p0, LclnTCv2M;

    check-cast v4, LOeH2scV0n;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p2, p1, v4, p0}, LPoseTrack_wQ9Vct4zY;->f6rOkeW(ILPoseTrack_A9wpCYS;LOeH2scV0n;LclnTCv2M;)V

    return-object v2

    :pswitch_5
    check-cast p0, LPoseTrack_jmuqr;

    check-cast v4, LOeH2scV0n;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_BglaSBzKQ;->whjgU(LPoseTrack_jmuqr;LOeH2scV0n;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_6
    check-cast p0, LxwLV3Abo9;

    check-cast v4, LxxxBs8;

    sget-object v0, LT42nOQF;->f6rOkeW:LPoseTrack_I5TUgJER;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_L2rF0s4;->UgSSdblux(LxwLV3Abo9;LxxxBs8;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_7
    check-cast p0, LQGSI6eA;

    check-cast v4, LdLG4I;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_sTjtLM2WD;->pCMOplmOO(LQGSI6eA;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_8
    check-cast p0, LbfH7b6;

    check-cast v4, LclnTCv2M;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LPoseTrack_Q0RgxZDQx;->ezDzCv6(LbfH7b6;LclnTCv2M;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_9
    check-cast p0, LOeH2scV0n;

    check-cast v4, LOeH2scV0n;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LTimeline_vOY1MgJ;->HFMOOd6dn(LOeH2scV0n;LOeH2scV0n;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_a
    check-cast p0, LOeH2scV0n;

    check-cast v4, LPoseTrack_I5TUgJER;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_yk;->qLct9R1Ik(LOeH2scV0n;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_b
    check-cast p0, LGkvO8DQb;

    check-cast v4, LyGGlq;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_a21;->HFMOOd6dn(LGkvO8DQb;LyGGlq;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_c
    check-cast p0, LyQaKd;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-virtual {p0, v3, v4, p1, p2}, LyQaKd;->whjgU(ILjava/lang/Object;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_d
    check-cast p0, Ljava/util/LinkedHashMap;

    check-cast v4, LigZqu;

    move-object v10, p1

    check-cast v10, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    move-result p1

    and-int/lit8 p2, p1, 0x3

    const/4 v0, 0x2

    if-eq p2, v0, :cond_0

    move p2, v1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    and-int/2addr p1, v1

    invoke-virtual {v10, p1, p2}, LPoseTrack_A9wpCYS;->EdgpIq(IZ)Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "On"

    invoke-static {v3, p1}, LsLWuc;->ezDzCv6(ILjava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, LP70L5;->EdgpIq(Ljava/lang/Object;Ljava/util/Map;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/Number;

    invoke-virtual {p0}, Ljava/lang/Number;->floatValue()F

    move-result p0

    const/high16 p1, 0x3f000000    # 0.5f

    cmpl-float p0, p0, p1

    if-ltz p0, :cond_1

    invoke-static {}, LEffectDef_b7;->LjzdkTaiR()LPKZt48;

    move-result-object p0

    :goto_1
    move-object v5, p0

    goto :goto_2

    :cond_1
    invoke-static {}, LEffectDef_QiFiuoIc;->l844Z()LPKZt48;

    move-result-object p0

    goto :goto_1

    :goto_2
    check-cast v4, LdLG4I;

    const-string p0, "Visible"

    invoke-interface {v4, p0}, LdLG4I;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    move-object v6, p0

    check-cast v6, Ljava/lang/String;

    sget-wide v8, LXcKdE5p6S;->nxY6Wnl:J

    sget-object p0, LAg92vGOx1;->f6rOkeW:LAg92vGOx1;

    const/high16 p1, 0x41900000    # 18.0f

    invoke-static {p0, p1}, Landroidx/compose/foundation/layout/K1RHrz;->wZgCypW(LxxxBs8;F)LxxxBs8;

    move-result-object v7

    const/16 v11, 0xd80

    const/4 v12, 0x0

    invoke-static/range {v5 .. v12}, LPoseTrack_kDhNd;->f6rOkeW(LPKZt48;Ljava/lang/String;LxxxBs8;JLPoseTrack_A9wpCYS;II)V

    goto :goto_3

    :cond_2
    invoke-virtual {v10}, LPoseTrack_A9wpCYS;->VIhQS3()V

    :goto_3
    return-object v2

    :pswitch_e
    check-cast p0, LqVxVfL;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-virtual {p0, v3, v4, p1, p2}, LqVxVfL;->whjgU(ILjava/lang/Object;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_f
    check-cast p0, LNJIyadCz;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v1}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-virtual {p0, v3, v4, p1, p2}, LNJIyadCz;->whjgU(ILjava/lang/Object;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_10
    check-cast v4, Ljava/util/List;

    check-cast p0, LxxxBs8;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x181

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {v4, v3, p0, p1, p2}, LEffectDef_ahYTF0COw;->yzolvGg(Ljava/util/List;ILxxxBs8;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_11
    check-cast p0, LModel3D_eCfmV;

    check-cast v4, Ljava/util/List;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LTimeline_L4D3H2;->pCMOplmOO(LModel3D_eCfmV;Ljava/util/List;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_12
    check-cast p0, LRm7UYhg;

    check-cast v4, LdLG4I;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LTimeline_L4D3H2;->QVd7WzeM(LRm7UYhg;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_13
    check-cast p0, LJ2DyI;

    check-cast v4, LdLG4I;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LPoseTrack_vkKG5k;->l844Z(LJ2DyI;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_14
    check-cast p0, LZ0ijdx5D;

    check-cast v4, LdLG4I;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_ts0;->efpUr(LZ0ijdx5D;LdLG4I;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_15
    check-cast p0, LFPKWETiy;

    check-cast v4, LOeH2scV0n;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_gcCRFU;->f6rOkeW(LFPKWETiy;LOeH2scV0n;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_16
    check-cast p0, LFfwSpBk;

    check-cast v4, LPoseTrack_I5TUgJER;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_a21;->l844Z(LFfwSpBk;LPoseTrack_I5TUgJER;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_17
    check-cast p0, [LUI_l8wZe;

    check-cast v4, LHZG6iE9;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_gFtJR2g0;->ul9uLJUM([LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_18
    check-cast p0, LUI_l8wZe;

    check-cast v4, LHZG6iE9;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LEffectDef_gFtJR2g0;->ezDzCv6(LUI_l8wZe;LHZG6iE9;LPoseTrack_A9wpCYS;I)V

    return-object v2

    :pswitch_19
    check-cast p0, LZmx3Uz2p;

    check-cast v4, Ljava/util/List;

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p2, v3, 0x1

    invoke-static {p2}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p2

    invoke-static {p0, v4, p1, p2}, LduQ2EQ;->f6rOkeW(LZmx3Uz2p;Ljava/util/List;LPoseTrack_A9wpCYS;I)V

    return-object v2

    nop

    :pswitch_data_0
    .packed-switch 0x0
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
