.class Ldev/palettelab/PaletteLabPanel$9;
.super Ljava/lang/Object;
.source "PaletteLabPanel.java"

# interfaces
.implements Ldev/palettelab/ShapeMapView$Listener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ldev/palettelab/PaletteLabPanel;->buildDetect()Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Ldev/palettelab/PaletteLabPanel;


# direct methods
.method constructor <init>(Ldev/palettelab/PaletteLabPanel;)V
    .registers 2

    .prologue
    .line 354
    iput-object p1, p0, Ldev/palettelab/PaletteLabPanel$9;->this$0:Ldev/palettelab/PaletteLabPanel;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onPick(III)V
    .registers 5

    .prologue
    .line 355
    iget-object v0, p0, Ldev/palettelab/PaletteLabPanel$9;->this$0:Ldev/palettelab/PaletteLabPanel;

    # invokes: Ldev/palettelab/PaletteLabPanel;->pickAt(III)V
    invoke-static {v0, p1, p2, p3}, Ldev/palettelab/PaletteLabPanel;->access$1300(Ldev/palettelab/PaletteLabPanel;III)V

    return-void
.end method
