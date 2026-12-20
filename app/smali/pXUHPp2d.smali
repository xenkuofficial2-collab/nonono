.class public final synthetic LpXUHPp2d;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroid/view/accessibility/AccessibilityManager$TouchExplorationStateChangeListener;


# instance fields
.field public final synthetic f6rOkeW:LPoseTrack_iiBFhl6;


# direct methods
.method public synthetic constructor <init>(LPoseTrack_iiBFhl6;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LpXUHPp2d;->f6rOkeW:LPoseTrack_iiBFhl6;

    return-void
.end method


# virtual methods
.method public final onTouchExplorationStateChanged(Z)V
    .locals 1

    iget-object p0, p0, LpXUHPp2d;->f6rOkeW:LPoseTrack_iiBFhl6;

    iget-object p1, p0, LPoseTrack_iiBFhl6;->HFMOOd6dn:Landroid/view/accessibility/AccessibilityManager;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, Landroid/view/accessibility/AccessibilityManager;->getEnabledAccessibilityServiceList(I)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LPoseTrack_iiBFhl6;->QVd7WzeM:Ljava/util/List;

    return-void
.end method
