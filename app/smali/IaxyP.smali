.class public final synthetic LIaxyP;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LHZG6iE9;


# instance fields
.field public final synthetic AAWjF6fH:Ljava/lang/String;

.field public final synthetic ADIKda:I

.field public final synthetic ETXmI:LOeH2scV0n;

.field public final synthetic QVd7WzeM:Z

.field public final synthetic yzolvGg:I


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;ZLOeH2scV0n;II)V
    .locals 0

    const/4 p4, 0x2

    iput p4, p0, LIaxyP;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LIaxyP;->AAWjF6fH:Ljava/lang/String;

    iput-boolean p2, p0, LIaxyP;->QVd7WzeM:Z

    iput-object p3, p0, LIaxyP;->ETXmI:LOeH2scV0n;

    iput p5, p0, LIaxyP;->yzolvGg:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;ZLOeH2scV0n;IIB)V
    .locals 0

    .line 15
    iput p5, p0, LIaxyP;->ADIKda:I

    iput-object p1, p0, LIaxyP;->AAWjF6fH:Ljava/lang/String;

    iput-boolean p2, p0, LIaxyP;->QVd7WzeM:Z

    iput-object p3, p0, LIaxyP;->ETXmI:LOeH2scV0n;

    iput p4, p0, LIaxyP;->yzolvGg:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/lang/String;LOeH2scV0n;I)V
    .locals 1

    .line 16
    const/4 v0, 0x0

    iput v0, p0, LIaxyP;->ADIKda:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LIaxyP;->QVd7WzeM:Z

    iput-object p2, p0, LIaxyP;->AAWjF6fH:Ljava/lang/String;

    iput-object p3, p0, LIaxyP;->ETXmI:LOeH2scV0n;

    iput p4, p0, LIaxyP;->yzolvGg:I

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    iget v0, p0, LIaxyP;->ADIKda:I

    iget v1, p0, LIaxyP;->yzolvGg:I

    iget-object v2, p0, LIaxyP;->ETXmI:LOeH2scV0n;

    iget-boolean v3, p0, LIaxyP;->QVd7WzeM:Z

    iget-object v4, p0, LIaxyP;->AAWjF6fH:Ljava/lang/String;

    sget-object v5, LRHta768t;->f6rOkeW:LRHta768t;

    packed-switch v0, :pswitch_data_0

    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p0, v1, 0x1

    invoke-static {p0}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p0

    invoke-static {p0, p1, v2, v4, v3}, LPoseTrack_WFQv2VwP;->f6rOkeW(ILPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;Z)V

    return-object v5

    :pswitch_0
    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p0, v1, 0x1

    invoke-static {p0}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p0

    invoke-static {p0, p1, v2, v4, v3}, LPoseTrack_QZskggy;->ezDzCv6(ILPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;Z)V

    return-object v5

    :pswitch_1
    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p0, v1, 0x1

    invoke-static {p0}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p0

    invoke-static {p0, p1, v2, v4, v3}, LEffectDef_dw;->VqSO4Lt(ILPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;Z)V

    return-object v5

    :pswitch_2
    move-object v9, p1

    check-cast v9, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x37

    invoke-static {p1}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result v10

    iget-object v6, p0, LIaxyP;->AAWjF6fH:Ljava/lang/String;

    iget-boolean v7, p0, LIaxyP;->QVd7WzeM:Z

    iget-object v8, p0, LIaxyP;->ETXmI:LOeH2scV0n;

    iget v11, p0, LIaxyP;->yzolvGg:I

    invoke-static/range {v6 .. v11}, LEffectDef_dw;->K9OlLG(Ljava/lang/String;ZLOeH2scV0n;LPoseTrack_A9wpCYS;II)V

    return-object v5

    :pswitch_3
    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    or-int/lit8 p0, v1, 0x1

    invoke-static {p0}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p0

    invoke-static {p0, p1, v2, v4, v3}, LAudioDecodeAAC_Merged;->ul9uLJUM(ILPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;Z)V

    return-object v5

    :pswitch_4
    check-cast p1, LPoseTrack_A9wpCYS;

    check-cast p2, Ljava/lang/Integer;

    invoke-virtual {p2}, Ljava/lang/Integer;->intValue()I

    or-int/lit8 p0, v1, 0x1

    invoke-static {p0}, LPoseTrack_m6rBuRHqC;->YjE2wtb2(I)I

    move-result p0

    invoke-static {p0, p1, v2, v4, v3}, LTimeline_L4D3H2;->LyrUgTu(ILPoseTrack_A9wpCYS;LOeH2scV0n;Ljava/lang/String;Z)V

    return-object v5

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
